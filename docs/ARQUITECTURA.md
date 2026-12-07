# Arquitectura de TaskFlow

TaskFlow es una API REST construida con Spring Boot. La aplicación arranca en
`src/main/java/com/taskflow/TaskflowApiApplication.java` y organiza el código por
responsabilidad: el controlador recibe HTTP, el servicio coordina los casos de uso, el
repositorio persiste entidades y el modelo concentra el comportamiento del dominio.

## Capas y paquetes

| Paquete | Responsabilidad |
| --- | --- |
| `com.taskflow.controller` | Define las rutas HTTP, valida las entradas con `@Valid`, delega y convierte las respuestas a DTOs. Por ejemplo, `TaskController` y `ProjectController`. |
| `com.taskflow.service` | Coordina los casos de uso y el acceso a repositorios. `TaskService` trabaja con tareas; `ProjectService` trabaja con proyectos y sus tareas; `AuthService` gestiona registro y login. |
| `com.taskflow.repository` | Contratos Spring Data JPA para consultar y guardar entidades. `TaskRepository`, `ProjectRepository` y `UserRepository` extienden `JpaRepository`. |
| `com.taskflow.model` | Entidades y conceptos del dominio. `Task`, `Project` y `User` representan datos persistidos; `TaskStatus`, `Priority` y `Role` son enums del dominio. |
| `com.taskflow.dto` y `com.taskflow.dto.auth` | Contratos de entrada y salida de la API. Incluyen `TaskRequest`, `TaskResponse`, `ProjectRequest`, `ProjectResponse` y los DTOs de autenticación. |
| `com.taskflow.mapper` | Conversión manual entre entidades y DTOs. `TaskMapper` y `ProjectMapper` mantienen las entidades fuera de las respuestas HTTP. |
| `com.taskflow.security` y `com.taskflow.config` | Autenticación/autorización JWT y configuración de Spring Security. `JwtAuthenticationFilter`, `JwtService`, `ProjectSecurity` y `SecurityConfig` son piezas principales. |
| `com.taskflow.advice` y `com.taskflow.exception` | Traducción centralizada de errores HTTP y excepciones de aplicación/dominio. `GlobalExceptionHandler` genera respuestas uniformes. |

El diseño separa la forma de la petición de las reglas del dominio: los DTOs validan
la entrada en el límite HTTP; las entidades aplican invariantes que también deben
respetarse fuera de HTTP. Los servicios orquestan, pero no duplican esas reglas.

## Recorrido de `POST /projects/{projectId}/tasks`

La ruta crea una tarea dentro de un proyecto existente. El cliente envía un cuerpo
`TaskRequest`; `projectId` viene de la ruta, no del cuerpo.

1. **Autenticación antes del controlador.** Spring Security aplica el filtro de
   `SecurityConfig`. `JwtAuthenticationFilter` busca `Authorization: Bearer <token>`;
   si existe, `JwtService` valida el token y `JpaUserDetailsService` carga el usuario y
   sus roles. Un token válido deja la autenticación en el contexto de Spring Security.
   Si falta o no es válido, una ruta protegida responde 401 y no llega a
   `TaskController`.
2. **Validación de la petición.** `TaskController.createTask` recibe `projectId` y
   `@Valid @RequestBody TaskRequest`. La validación del DTO exige título no vacío de
   entre 3 y 120 caracteres y prioridad. Si falla, `GlobalExceptionHandler` responde
   400.
3. **Comprobación del proyecto.** `TaskController.createTask` comprueba que el proyecto
   existe mediante `ProjectService.buscarPorId(projectId)`. Si no existe, lanza
   `ProjectNotFoundException`, que `GlobalExceptionHandler` convierte en 404.
4. **Creación del dominio.** Si el proyecto existe, `TaskController.createTask` llama a
   `TaskService.crear(request, projectId)`. El servicio convierte la petición con
   `TaskMapper.aEntidadNueva`, que invoca `Task.crear(...)` usando el ID de la ruta.
   La fábrica inicializa la tarea en `TODO` y sin ID, y aplica las reglas de creación:
   título válido, proyecto obligatorio y fecha límite no pasada. Una violación de
   `TaskValidationException` se traduce a 400.
5. **Persistencia.** Dentro de `TaskService.crear`, la entidad creada se guarda mediante
   `TaskRepository.save`. Spring Data JPA persiste `Task` mediante Hibernate en la tabla
   `tasks`; el ID lo asigna la base de datos con estrategia `IDENTITY`. La entidad guarda
   `projectId` en `project_id`.
6. **Respuesta.** Al recibir la entidad creada, `TaskController.createTask` responde
   201 Created con `TaskMapper.aResponse(creada)`. La cabecera `Location` apunta a
   `/tasks/{id}`, la ruta donde se consulta la tarea creada.

Para este endpoint se requiere un usuario autenticado, pero
`TaskController.createTask` no impone una comprobación de propiedad del proyecto. La
regla de propietario/administrador está aplicada al borrado de proyectos, no a esta
ruta.

## Dónde viven las reglas de negocio

Las invariantes propias de una tarea viven en `Task`, junto a sus datos. La fábrica
`Task.crear(...)` define el estado inicial `TODO`, requiere título válido y proyecto,
y rechaza una fecha límite pasada al crear. `Task.setStatus(...)` impide pasar a
`DONE` si no hay responsable; `Task.estaVencida()` determina si una tarea está vencida.
El constructor de rehidratación valida invariantes permanentes, pero permite fechas
pasadas para poder cargar tareas ya existentes.

`TaskService` orquesta el caso de uso y la persistencia. Para cambiar el estado,
convierte `TaskValidationException` en `TaskStateException`; el advice asigna 422 a
esa transición inválida. Los errores de creación/edición por reglas del modelo se
responden como 400. La validación de forma de `TaskRequest` ocurre antes, en la
frontera HTTP. Así, la regla vive en el modelo aunque el servicio adapte su error al
contrato HTTP.

## Seguridad con JWT

`POST /auth/register` y `POST /auth/login` son públicos. En el registro,
`AuthService` guarda el password con BCrypt; en el login, `AuthenticationManager`
valida las credenciales usando `JpaUserDetailsService` y el encoder configurado en
`SecurityConfig`. Tras autenticar, `JwtService` firma un token con el username,
fechas de emisión/expiración y un claim de rol informativo.

En cada petición posterior, el cliente envía el token en la cabecera
`Authorization: Bearer <token>`. `JwtAuthenticationFilter` valida firma y vigencia,
carga el usuario desde la base de datos y coloca sus authorities actuales en el
contexto. La autorización usa esas authorities; el claim de rol del token no sustituye
el rol cargado del usuario. La API es stateless: el servidor no conserva una sesión
HTTP entre peticiones.

`SecurityConfig` permite sin autenticación `/auth/**`, `/info`, Swagger, la consola H2
y los recursos estáticos de la interfaz; el resto de rutas exige autenticación. Un
token ausente o inválido produce 401. Un usuario autenticado sin permiso produce 403.
Para borrar un proyecto, `ProjectController.deleteProject` usa `@PreAuthorize` con
`ProjectSecurity`: permite a `ADMIN` o al propietario del proyecto.

## Organización de los tests

Los tests están separados por alcance bajo `src/test/java/com/taskflow/`:

- **Unitarios**, en `unit`: prueban lógica sin levantar el contexto completo de Spring.
  `TaskServiceTest` y `ReportServiceTest` cubren servicios; `TaskValidationTest` se
  centra en reglas de validación.
- **De slice**, en `slice`: prueban una parte de Spring. `TaskControllerTest` prueba
  el controlador con `@WebMvcTest`; `TaskRepositoryTest` usa `@DataJpaTest` para el
  mapeo y las consultas del repositorio.
- **De integración**, en `integration`: comprueban componentes conectados y flujos
  completos, por ejemplo `SecurityRulesTest`, `AuthControllerTest` y
  `FlujoCompletoE2ETest`.
- **Con PostgreSQL y Testcontainers**: `TaskRepositoryPostgresIT` verifica el
  repositorio contra PostgreSQL real. El patrón `*IT.java` no forma parte de la
  ejecución habitual; requiere Docker y activarlo explícitamente con
  `mvn test -Ddocker.tests=true`.

La suite habitual se ejecuta con `mvn -q test`.
