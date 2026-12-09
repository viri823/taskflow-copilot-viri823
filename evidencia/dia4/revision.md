# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `3ec79e35-18ff-46fb-88cf-4363c3f98abb`  
> - **Started:** 12/9/2026, 8:10:31 AM  
> - **Duration:** 27s  
> - **Exported:** 12/9/2026, 8:10:59 AM  

---

<sub>3s</sub>

### User

Revisa evidencia/dia4/summary.diff contra la especificación specs/summary.md.

---

<sub>5s</sub>

### `skill`

**verificar-taskflow**

<details>
<summary>Arguments</summary>

```json
{
  "skill": "verificar-taskflow"
}
```

</details>

```
Skill "verificar-taskflow" loaded successfully. Follow the instructions in the skill context.

[cost: 0% used · $0.30 left]
```


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\evidencia\\dia4\\summary.diff.**

`C:\Users\virid\taskflow-copilot-viri823\evidencia\dia4\summary.diff`

<details>
<summary>264 lines</summary>

```diff
diff --git a/src/main/java/com/taskflow/controller/ProjectController.java b/src/main/java/com/taskflow/controller/ProjectController.java
index bef609e..a7c53a8 100644
--- a/src/main/java/com/taskflow/controller/ProjectController.java
+++ b/src/main/java/com/taskflow/controller/ProjectController.java
@@ -2,6 +2,7 @@ package com.taskflow.controller;
 
 import com.taskflow.dto.ProjectRequest;
 import com.taskflow.dto.ProjectResponse;
+import com.taskflow.dto.ProjectSummaryResponse;
 import com.taskflow.dto.TaskResponse;
 import com.taskflow.exception.ProjectNotFoundException;
 import com.taskflow.mapper.ProjectMapper;
@@ -86,6 +87,16 @@ public class ProjectController {
         return tareas.stream().map(TaskMapper::aResponse).toList();
     }
 
+    /** GET /projects/{id}/summary — resumen de tareas; 404 uniforme si el proyecto no existe. */
+    @Operation(summary = "Obtiene el resumen de tareas de un proyecto",
+            description = "Devuelve el total, el conteo por estado y las tareas vencidas; 404 si el proyecto no existe.")
+    @GetMapping("/projects/{id}/summary")
+    public ProjectSummaryResponse getResumen(@PathVariable("id") Long id) {
+        Project proyecto = projectService.buscarPorId(id)
+                .orElseThrow(() -> new ProjectNotFoundException(id));
+        return projectService.resumen(proyecto);
+    }
+
     /**
      * POST /projects — 201 + Location a /projects/{id}. @Valid dispara Bean Validation (400 si falla).
      * El owner sale del JWT — el Authentication (inyectado por Spring Security) trae el username
diff --git a/src/main/java/com/taskflow/dto/ProjectSummaryResponse.java b/src/main/java/com/taskflow/dto/ProjectSummaryResponse.java
new file mode 100644
index 0000000..38c95ac
--- /dev/null
+++ b/src/main/java/com/taskflow/dto/ProjectSummaryResponse.java
@@ -0,0 +1,14 @@
+package com.taskflow.dto;
+
+import com.taskflow.model.TaskStatus;
+
+import java.util.Map;
+
+public record ProjectSummaryResponse(
+        Long projectId,
+        String projectName,
+        long totalTasks,
+        Map<TaskStatus, Long> byStatus,
+        long overdue
+) {
+}
diff --git a/src/main/java/com/taskflow/mapper/ProjectMapper.java b/src/main/java/com/taskflow/mapper/ProjectMapper.java
index 38f44a0..2704777 100644
--- a/src/main/java/com/taskflow/mapper/ProjectMapper.java
+++ b/src/main/java/com/taskflow/mapper/ProjectMapper.java
@@ -1,7 +1,11 @@
 package com.taskflow.mapper;
 
+import com.taskflow.dto.ProjectSummaryResponse;
 import com.taskflow.dto.ProjectResponse;
 import com.taskflow.model.Project;
+import com.taskflow.model.TaskStatus;
+
+import java.util.Map;
 
 /**
  * ProjectMapper — puente DTO &lt;-&gt; dominio del lado Project. Estático, a mano, sin MapStruct.
@@ -21,4 +25,11 @@ public final class ProjectMapper {
         return new ProjectResponse(p.getId(), p.getName(), p.getDescription(),
                 p.getOwnerId(), p.getCreatedAt());
     }
+
+    /** Proyecto y conteos calculados -> DTO de salida del resumen. */
+    public static ProjectSummaryResponse aResumen(Project proyecto, long totalTasks,
+                                                  Map<TaskStatus, Long> byStatus, long overdue) {
+        return new ProjectSummaryResponse(proyecto.getId(), proyecto.getName(),
+                totalTasks, byStatus, overdue);
+    }
 }
diff --git a/src/main/java/com/taskflow/service/ProjectService.java b/src/main/java/com/taskflow/service/ProjectService.java
index b3e9d0f..2876daf 100644
--- a/src/main/java/com/taskflow/service/ProjectService.java
+++ b/src/main/java/com/taskflow/service/ProjectService.java
@@ -1,9 +1,12 @@
 package com.taskflow.service;
 
+import com.taskflow.dto.ProjectSummaryResponse;
 import com.taskflow.dto.ProjectRequest;
 import com.taskflow.exception.ProjectNotFoundException;
+import com.taskflow.mapper.ProjectMapper;
 import com.taskflow.model.Project;
 import com.taskflow.model.Task;
+import com.taskflow.model.TaskStatus;
 import com.taskflow.model.User;
 import com.taskflow.repository.ProjectRepository;
 import com.taskflow.repository.TaskRepository;
@@ -12,7 +15,9 @@ import org.springframework.security.core.userdetails.UsernameNotFoundException;
 import org.springframework.stereotype.Service;
 
 import java.time.LocalDate;
+import java.util.EnumMap;
 import java.util.List;
+import java.util.Map;
 import java.util.Optional;
 
 /**
@@ -60,6 +65,20 @@ public class ProjectService {
         return taskRepository.findByProjectId(projectId);
     }
 
+    /** Resume las tareas por estado y cuenta las que el dominio considera vencidas. */
+    public ProjectSummaryResponse resumen(Project proyecto) {
+        List<Task> tareas = taskRepository.findByProjectId(proyecto.getId());
+        Map<TaskStatus, Long> byStatus = new EnumMap<>(TaskStatus.class);
+        for (TaskStatus estado : TaskStatus.values()) {
+            byStatus.put(estado, 0L);
+        }
+        for (Task tarea : tareas) {
+            byStatus.merge(tarea.getStatus(), 1L, Long::sum);
+        }
+        long overdue = tareas.stream().filter(Task::estaVencida).count();
+        return ProjectMapper.aResumen(proyecto, tareas.size(), byStatus, overdue);
+    }
+
     /**
      * Crea un proyecto (POST): el request trae name y description; el ownerId NO es una constante
      * — se resuelve del USERNAME AUTENTICADO (el que puso el JWT en el
diff --git a/src/test/java/com/taskflow/slice/ProjectSummaryControllerTest.java b/src/test/java/com/taskflow/slice/ProjectSummaryControllerTest.java
new file mode 100644
index 0000000..cc0a752
--- /dev/null
+++ b/src/test/java/com/taskflow/slice/ProjectSummaryControllerTest.java
@@ -0,0 +1,65 @@
+package com.taskflow.slice;
+
+import com.taskflow.controller.ProjectController;
+import com.taskflow.dto.ProjectSummaryResponse;
+import com.taskflow.model.Project;
+import com.taskflow.model.TaskStatus;
+import com.taskflow.security.JwtAuthenticationFilter;
+import com.taskflow.service.ProjectService;
+import org.junit.jupiter.api.Test;
+import org.springframework.beans.factory.annotation.Autowired;
+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
+import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
+import org.springframework.test.context.bean.override.mockito.MockitoBean;
+import org.springframework.test.web.servlet.MockMvc;
+
+import java.util.Map;
+import java.util.Optional;
+
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.Mockito.when;
+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
+
+@WebMvcTest(ProjectController.class)
+@AutoConfigureMockMvc(addFilters = false)
+class ProjectSummaryControllerTest {
+
+    @Autowired
+    private MockMvc mockMvc;
+
+    @MockitoBean
+    private ProjectService projectService;
+
+    @MockitoBean
+    private JwtAuthenticationFilter jwtAuthenticationFilter;
+
+    @Test
+    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
+        when(projectService.buscarPorId(2L))
+                .thenReturn(Optional.of(new Project(2L, "App Móvil", "d", 1L, null)));
+        when(projectService.resumen(any(Project.class))).thenReturn(new ProjectSummaryResponse(
+                2L, "App Móvil", 4,
+                Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1));
+
+        mockMvc.perform(get("/projects/2/summary"))
+                .andExpect(status().isOk())
+                .andExpect(jsonPath("$.projectId").value(2))
+                .andExpect(jsonPath("$.projectName").value("App Móvil"))
+                .andExpect(jsonPath("$.totalTasks").value(4))
+                .andExpect(jsonPath("$.byStatus.TODO").value(1))
+                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(2))
+                .andExpect(jsonPath("$.byStatus.DONE").value(1))
+                .andExpect(jsonPath("$.overdue").value(1));
+    }
+
+    @Test
+    void getResumen_proyectoInexistente_devuelve404() throws Exception {
+        when(projectService.buscarPorId(99L)).thenReturn(Optional.empty());
+
+        mockMvc.perform(get("/projects/99/summary"))
+                .andExpect(status().isNotFound())
+                .andExpect(jsonPath("$.status").value(404));
+    }
+}
diff --git a/src/test/java/com/taskflow/unit/ProjectSummaryServiceTest.java b/src/test/java/com/taskflow/unit/ProjectSummaryServiceTest.java
new file mode 100644
index 0000000..fa4f054
--- /dev/null
+++ b/src/test/java/com/taskflow/unit/ProjectSummaryServiceTest.java
@@ -0,0 +1,69 @@
+package com.taskflow.unit;
+
+import com.taskflow.dto.ProjectSummaryResponse;
+import com.taskflow.exception.TaskValidationException;
+import com.taskflow.model.Priority;
+import com.taskflow.model.Project;
+import com.taskflow.model.Task;
+import com.taskflow.model.TaskStatus;
+import com.taskflow.repository.ProjectRepository;
+import com.taskflow.repository.TaskRepository;
+import com.taskflow.repository.UserRepository;
+import com.taskflow.service.ProjectService;
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+
+import java.time.LocalDate;
+import java.util.List;
+import java.util.Map;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.mockito.Mockito.when;
+
+@ExtendWith(MockitoExtension.class)
+class ProjectSummaryServiceTest {
+
+    @Mock
+    private ProjectRepository projectRepository;
+
+    @Mock
+    private TaskRepository taskRepository;
+
+    @Mock
+    private UserRepository userRepository;
+
+    @InjectMocks
+    private ProjectService service;
+
+    private final Project proyecto = new Project(2L, "App Móvil", "d", 1L, null);
+
+    @Test
+    void resumen_cuentaEstadosYVencidas() throws TaskValidationException {
+        when(taskRepository.findByProjectId(2L)).thenReturn(List.of(
+                tarea(1L, TaskStatus.TODO, LocalDate.now().minusDays(1)),
+                tarea(2L, TaskStatus.TODO, null),
+                tarea(3L, TaskStatus.IN_PROGRESS, null),
+                tarea(4L, TaskStatus.IN_PROGRESS, null),
+                tarea(5L, TaskStatus.DONE, LocalDate.now().minusDays(1))));
+
+        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 5,
+                Map.of(TaskStatus.TODO, 2L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1),
+                service.resumen(proyecto));
+    }
+
+    @Test
+    void resumen_sinTareas_devuelveCerosEnCadaEstado() {
+        when(taskRepository.findByProjectId(2L)).thenReturn(List.of());
+
+        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 0,
+                Map.of(TaskStatus.TODO, 0L, TaskStatus.IN_PROGRESS, 0L, TaskStatus.DONE, 0L), 0),
+                service.resumen(proyecto));
+    }
+
+    private Task tarea(Long id, TaskStatus status, LocalDate dueDate) throws TaskValidationException {
+        return new Task(id, "Tarea " + id, "d", status, Priority.MED, 2L, 1L, dueDate);
+    }
+}


[cost: 0% used · $0.30 left]
```

</details>


---

<sub>7s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\specs\\summary.md.**

`C:\Users\virid\taskflow-copilot-viri823\specs\summary.md`

<details>
<summary>53 lines</summary>

````
## Qué se pide

Un endpoint nuevo, `GET /projects/{id}/summary`, que resume un proyecto: **cuántas tareas tiene en
cada estado y cuántas están vencidas**. Sirve para pintar un tablero sin descargar todas las tareas del
proyecto. Pide el token de `POST /auth/login`, como todo lo que no es público.

## Respuesta 200

```json
{
  "projectId": 2,
  "projectName": "App Móvil",
  "totalTasks": 4,
  "byStatus": { "TODO": 1, "IN_PROGRESS": 2, "DONE": 1 },
  "overdue": 1
}
```

| Campo | Tipo | Qué es |
|---|---|---|
| `projectId` | número | el `id` del proyecto pedido |
| `projectName` | texto | el `name` del proyecto |
| `totalTasks` | número | cuántas tareas tiene el proyecto |
| `byStatus` | objeto | una clave por cada valor de `TaskStatus` (`TODO`, `IN_PROGRESS`, `DONE`), **siempre las tres**, aunque valgan 0 |
| `overdue` | número | cuántas tareas del proyecto cumplen `Task.estaVencida()` |

## Reglas

1. **Vencida** es exactamente lo que ya dice `Task.estaVencida()`: tiene fecha límite, la fecha ya pasó y
   el estado no es `DONE`. Se reutiliza ese método; no se reescribe la regla en el servicio.
2. Un proyecto **sin tareas** responde 200 con `totalTasks` 0, las tres claves de `byStatus` en 0 y `overdue` 0.
3. Un proyecto **que no existe** responde **404** con el `ErrorResponse` uniforme de siempre
   (`ProjectNotFoundException`, igual que `GET /projects/{id}`).
4. **Sin token** responde **401**, como todo lo que no es público.
5. Cualquier usuario autenticado puede pedir el resumen de cualquier proyecto (igual que `GET /projects/{id}/tasks`).

## Resultado esperado con la semilla del perfil `h2`

| Petición | `totalTasks` | `byStatus` | `overdue` |
|---|---|---|---|
| `GET /projects/1/summary` | 5 | `TODO` 3 · `IN_PROGRESS` 1 · `DONE` 1 | 0 (la tarea 2 tiene fecha pasada, pero está `DONE`) |
| `GET /projects/2/summary` | 4 | `TODO` 1 · `IN_PROGRESS` 2 · `DONE` 1 | 1 (la tarea 7) |
| `GET /projects/3/summary` | 0 | `TODO` 0 · `IN_PROGRESS` 0 · `DONE` 0 | 0 |
| `GET /projects/99/summary` | — | — | 404 |

Si antes de probar creaste tareas en un proyecto (por la UI o con el servidor MCP), `totalTasks` y
`TODO` de ese proyecto suben en la misma cantidad. Al reiniciar la app con el perfil `h2` vuelven a
ser los de la tabla.

## Cómo se construye (convenciones de TaskFlow)

- DTO de salida: un `record` en `com.taskflow.dto`, `ProjectSummaryResponse`.
- La lógica de conteo va en el servicio (`ProjectService`), no en el controller.
- El controller solo traduce HTTP: busca el proyecto (404 si no existe) y delega.
- Tests:
  - **unit** del servicio con Mockito: un proyecto con tareas en los tres estados y una vencida; un proyecto sin tareas.
  - **slice** `@WebMvcTest` del controller: 200 con el JSON de arriba y 404 con un proyecto inexistente.
- `mvn -q test` en verde al terminar, sin modificar tests existentes.

## Criterios de aceptación

- [ ] `GET /projects/2/summary` con el token de `ana` devuelve el JSON del ejemplo.
- [ ] `GET /projects/3/summary` devuelve ceros en los cinco números.
- [ ] `GET /projects/99/summary` devuelve 404.
- [ ] `mvn -q test` en verde: los tests de antes más los nuevos.


[cost: 0% used · $0.30 left]
````

</details>


---

<sub>7s</sub>

### `glob`

**\*\*/\***

`"**/*"`

<details>
<summary>311 matches</summary>

```
[glob: 297 path(s) under C:/Users/virid/taskflow-copilot-viri823; grouped by directory]

C:/Users/virid/taskflow-copilot-viri823/target/ (129 path(s))
  classes/application-docker.yml
  classes/application-h2.yml
  classes/application-test.yml
  classes/application.yml
  classes/com/taskflow/TaskflowApiApplication.class
  classes/com/taskflow/advice/GlobalExceptionHandler.class
  classes/com/taskflow/config/DataSeeder.class
  classes/com/taskflow/config/OpenApiConfig.class
  classes/com/taskflow/config/SecurityConfig.class
  classes/com/taskflow/controller/AuthController.class
  classes/com/taskflow/controller/InfoController.class
  classes/com/taskflow/controller/ProjectController.class
  classes/com/taskflow/controller/TaskController.class
  classes/com/taskflow/dto/ErrorResponse.class
  classes/com/taskflow/dto/ProjectRequest.class
  classes/com/taskflow/dto/ProjectResponse.class
  classes/com/taskflow/dto/ProjectSummaryResponse.class
  classes/com/taskflow/dto/TaskRequest.class
  classes/com/taskflow/dto/TaskResponse.class
  classes/com/taskflow/dto/TaskStatusUpdateRequest.class
  classes/com/taskflow/dto/auth/AuthResponse.class
  classes/com/taskflow/dto/auth/LoginRequest.class
  classes/com/taskflow/dto/auth/RegisterRequest.class
  classes/com/taskflow/dto/auth/UserResponse.class
  classes/com/taskflow/exception/ProjectNotFoundException.class
  classes/com/taskflow/exception/TaskNotFoundException.class
  classes/com/taskflow/exception/TaskStateException.class
  classes/com/taskflow/exception/TaskValidationException.class
  classes/com/taskflow/exception/UsernameAlreadyExistsException.class
  classes/com/taskflow/mapper/ProjectMapper.class
  classes/com/taskflow/mapper/TaskMapper.class
  classes/com/taskflow/model/Priority.class
  classes/com/taskflow/model/Project.class
  classes/com/taskflow/model/Role.class
  classes/com/taskflow/model/Task.class
  classes/com/taskflow/model/TaskStatus.class
  classes/com/taskflow/model/User.class
  classes/com/taskflow/repository/ProjectRepository.class
  classes/com/taskflow/repository/TaskRepository.class
  classes/com/taskflow/repository/UserRepository.class
  classes/com/taskflow/security/JwtAuthenticationFilter.class
  classes/com/taskflow/security/JwtService.class
  classes/com/taskflow/security/ProjectSecurity.class
  classes/com/taskflow/service/AuthService.class
  classes/com/taskflow/service/JpaUserDetailsService.class
  classes/com/taskflow/service/ProjectService.class
  classes/com/taskflow/service/ReportService.class
  classes/com/taskflow/service/TaskOrders.class
  classes/com/taskflow/service/TaskService.class
  classes/static/css/styles.css
  classes/static/help.html
  classes/static/index.html
  classes/static/js/api.js
  classes/static/js/config.js
  classes/static/js/login.js
  classes/static/js/project.js
  classes/static/js/projects.js
  classes/static/js/register.js
  classes/static/js/ui.js
  classes/static/project.html
  classes/static/projects.html
  classes/static/register.html
  jacoco.exec
  maven-archiver/pom.properties
  maven-status/maven-compiler-plugin/compile/default-compile/createdFiles.lst
  maven-status/maven-compiler-plugin/compile/default-compile/inputFiles.lst
  maven-status/maven-compiler-plugin/testCompile/default-testCompile/createdFiles.lst
  maven-status/maven-compiler-plugin/testCompile/default-testCompile/inputFiles.lst
  surefire-reports/TEST-com.taskflow.integration.AuthControllerTest.xml
  surefire-reports/TEST-com.taskflow.integration.FlujoCompletoE2ETest.xml
  surefire-reports/TEST-com.taskflow.integration.InfoControllerTest.xml
  surefire-reports/TEST-com.taskflow.integration.SecurityRulesTest.xml
  surefire-reports/TEST-com.taskflow.integration.TaskflowApiApplicationTests.xml
  surefire-reports/TEST-com.taskflow.slice.ProjectControllerTest.xml
  surefire-reports/TEST-com.taskflow.slice.ProjectSummaryControllerTest.xml
  surefire-reports/TEST-com.taskflow.slice.TaskControllerTest.xml
  surefire-reports/TEST-com.taskflow.slice.TaskRepositoryTest.xml
  surefire-reports/TEST-com.taskflow.unit.ProjectSummaryServiceTest.xml
  surefire-reports/TEST-com.taskflow.unit.ReportServiceTest.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest$CambiarStatus.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest$Crear.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest$Eliminar.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest$SinResponsable.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest$Vencidas.xml
  surefire-reports/TEST-com.taskflow.unit.TaskServiceTest.xml
  surefire-reports/TEST-com.taskflow.unit.TaskValidationTest.xml
  surefire-reports/com.taskflow.integration.AuthControllerTest.txt
  surefire-reports/com.taskflow.integration.FlujoCompletoE2ETest.txt
  surefire-reports/com.taskflow.integration.InfoControllerTest.txt
  surefire-reports/com.taskflow.integration.SecurityRulesTest.txt
  surefire-reports/com.taskflow.integration.TaskflowApiApplicationTests.txt
  surefire-reports/com.taskflow.slice.ProjectControllerTest.txt
  surefire-reports/com.taskflow.slice.ProjectSummaryControllerTest.txt
  surefire-reports/com.taskflow.slice.TaskControllerTest.txt
  surefire-reports/com.taskflow.slice.TaskRepositoryTest.txt
  surefire-reports/com.taskflow.unit.ProjectSummaryServiceTest.txt
  surefire-reports/com.taskflow.unit.ReportServiceTest.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest$CambiarStatus.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest$Crear.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest$Eliminar.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest$SinResponsable.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest$Vencidas.txt
  surefire-reports/com.taskflow.unit.TaskServiceTest.txt
  surefire-reports/com.taskflow.unit.TaskValidationTest.txt
  taskflow-api-3.0.0.jar
  taskflow-api-3.0.0.jar.original
  test-classes/com/taskflow/integration/AuthControllerTest.class
  test-classes/com/taskflow/integration/FlujoCompletoE2ETest.class
  test-classes/com/taskflow/integration/InfoControllerTest.class
  test-classes/com/taskflow/integration/SecurityRulesTest.class
  test-classes/com/taskflow/integration/TaskRepositoryPostgresIT.class
  test-classes/com/taskflow/integration/TaskflowApiApplicationTests.class
  test-classes/com/taskflow/slice/ProjectControllerTest.class
  test-classes/com/taskflow/slice/ProjectSummaryControllerTest.class
  test-classes/com/taskflow/slice/TaskControllerTest.class
  test-classes/com/taskflow/slice/TaskRepositoryTest.class
  test-classes/com/taskflow/unit/ProjectSummaryServiceTest.class
  test-classes/com/taskflow/unit/ReportServiceTest.class
  test-classes/com/taskflow/unit/TaskServiceTest$CambiarStatus.class
  test-classes/com/taskflow/unit/TaskServiceTest$Crear.class
  test-classes/com/taskflow/unit/TaskServiceTest$Eliminar.class
  test-classes/com/taskflow/unit/TaskServiceTest$SinResponsable.class
  test-classes/com/taskflow/unit/TaskServiceTest$Vencidas.class
  test-classes/com/taskflow/unit/TaskServiceTest.class
  test-classes/com/taskflow/unit/TaskValidationTest.class
  test-classes/sql/escenario-tareas.sql
  verificar-8080-app-err.log
  verificar-8080-app.log
  verificar-8080-build.log

C:/Users/virid/taskflow-copilot-viri823/src/ (77 path(s))
  main/java/com/taskflow/TaskflowApiApplication.java
  main/java/com/taskflow/advice/GlobalExceptionHandler.java
  main/java/com/taskflow/config/DataSeeder.java
  main/java/com/taskflow/config/OpenApiConfig.java
  main/java/com/taskflow/config/SecurityConfig.java
  main/java/com/taskflow/controller/AuthController.java
  main/java/com/taskflow/controller/InfoController.java
  main/java/com/taskflow/controller/ProjectController.java
  main/java/com/taskflow/controller/TaskController.java
  main/java/com/taskflow/dto/ErrorResponse.java
  main/java/com/taskflow/dto/ProjectRequest.java
  main/java/com/taskflow/dto/ProjectResponse.java
  main/java/com/taskflow/dto/ProjectSummaryResponse.java
  main/java/com/taskflow/dto/TaskRequest.java
  main/java/com/taskflow/dto/TaskResponse.java
  main/java/com/taskflow/dto/TaskStatusUpdateRequest.java
  main/java/com/taskflow/dto/auth/AuthResponse.java
  main/java/com/taskflow/dto/auth/LoginRequest.java
  main/java/com/taskflow/dto/auth/RegisterRequest.java
  main/java/com/taskflow/dto/auth/UserResponse.java
  main/java/com/taskflow/exception/ProjectNotFoundException.java
  main/java/com/taskflow/exception/TaskNotFoundException.java
  main/java/com/taskflow/exception/TaskStateException.java
  main/java/com/taskflow/exception/TaskValidationException.java
  main/java/com/taskflow/exception/UsernameAlreadyExistsException.java
  main/java/com/taskflow/mapper/ProjectMapper.java
  main/java/com/taskflow/mapper/TaskMapper.java
  main/java/com/taskflow/model/Priority.java
  main/java/com/taskflow/model/Project.java
  main/java/com/taskflow/model/Role.java
  main/java/com/taskflow/model/Task.java
  main/java/com/taskflow/model/TaskStatus.java
  main/java/com/taskflow/model/User.java
  main/java/com/taskflow/repository/ProjectRepository.java
  main/java/com/taskflow/repository/TaskRepository.java
  main/java/com/taskflow/repository/UserRepository.java
  main/java/com/taskflow/security/JwtAuthenticationFilter.java
  main/java/com/taskflow/security/JwtService.java
  main/java/com/taskflow/security/ProjectSecurity.java
  main/java/com/taskflow/service/AuthService.java
  main/java/com/taskflow/service/JpaUserDetailsService.java
  main/java/com/taskflow/service/ProjectService.java
  main/java/com/taskflow/service/ReportService.java
  main/java/com/taskflow/service/TaskOrders.java
  main/java/com/taskflow/service/TaskService.java
  main/resources/application-docker.yml
  main/resources/application-h2.yml
  main/resources/application-test.yml
  main/resources/application.yml
  main/resources/static/css/styles.css
  main/resources/static/help.html
  main/resources/static/index.html
  main/resources/static/js/api.js
  main/resources/static/js/config.js
  main/resources/static/js/login.js
  main/resources/static/js/project.js
  main/resources/static/js/projects.js
  main/resources/static/js/register.js
  main/resources/static/js/ui.js
  main/resources/static/project.html
  main/resources/static/projects.html
  main/resources/static/register.html
  test/java/com/taskflow/integration/AuthControllerTest.java
  test/java/com/taskflow/integration/FlujoCompletoE2ETest.java
  test/java/com/taskflow/integration/InfoControllerTest.java
  test/java/com/taskflow/integration/SecurityRulesTest.java
  test/java/com/taskflow/integration/TaskRepositoryPostgresIT.java
  test/java/com/taskflow/integration/TaskflowApiApplicationTests.java
  test/java/com/taskflow/slice/ProjectControllerTest.java
  test/java/com/taskflow/slice/ProjectSummaryControllerTest.java
  test/java/com/taskflow/slice/TaskControllerTest.java
  test/java/com/taskflow/slice/TaskRepositoryTest.java
  test/java/com/taskflow/unit/ProjectSummaryServiceTest.java
  test/java/com/taskflow/unit/ReportServiceTest.java
  test/java/com/taskflow/unit/TaskServiceTest.java
  test/java/com/taskflow/unit/TaskValidationTest.java
  test/resources/sql/escenario-tareas.sql

C:/Users/virid/taskflow-copilot-viri823/taskflow-mcp/ (45 path(s))
  pom.xml
  src/main/java/com/taskflow/mcp/NuevaTarea.java
  src/main/java/com/taskflow/mcp/Prioridad.java
  src/main/java/com/taskflow/mcp/Proyecto.java
  src/main/java/com/taskflow/mcp/Tarea.java
  src/main/java/com/taskflow/mcp/TaskflowClient.java
  src/main/java/com/taskflow/mcp/TaskflowException.java
  src/main/java/com/taskflow/mcp/TaskflowMcpApplication.java
  src/main/java/com/taskflow/mcp/TaskflowTools.java
  src/main/java/com/taskflow/mcp/Vencidas.java
  src/main/resources/application.properties
  src/test/java/com/taskflow/mcp/TaskflowClientTest.java
  src/test/java/com/taskflow/mcp/TaskflowToolsTest.java
  src/test/java/com/taskflow/mcp/VencidasTest.java
  target/classes/application.properties
  target/classes/com/taskflow/mcp/NuevaTarea.class
  target/classes/com/taskflow/mcp/Prioridad.class
  target/classes/com/taskflow/mcp/Proyecto.class
  target/classes/com/taskflow/mcp/Tarea.class
  target/classes/com/taskflow/mcp/TaskflowClient$1.class
  target/classes/com/taskflow/mcp/TaskflowClient$2.class
  target/classes/com/taskflow/mcp/TaskflowClient$AuthResponse.class
  target/classes/com/taskflow/mcp/TaskflowClient$LoginRequest.class
  target/classes/com/taskflow/mcp/TaskflowClient.class
  target/classes/com/taskflow/mcp/TaskflowException.class
  target/classes/com/taskflow/mcp/TaskflowMcpApplication.class
  target/classes/com/taskflow/mcp/TaskflowTools.class
  target/classes/com/taskflow/mcp/Vencidas.class
  target/maven-archiver/pom.properties
  target/maven-status/maven-compiler-plugin/compile/default-compile/createdFiles.lst
  target/maven-status/maven-compiler-plugin/compile/default-compile/inputFiles.lst
  target/maven-status/maven-compiler-plugin/testCompile/default-testCompile/createdFiles.lst
  target/maven-status/maven-compiler-plugin/testCompile/default-testCompile/inputFiles.lst
  target/surefire-reports/TEST-com.taskflow.mcp.TaskflowClientTest.xml
  target/surefire-reports/TEST-com.taskflow.mcp.TaskflowToolsTest.xml
  target/surefire-reports/TEST-com.taskflow.mcp.VencidasTest.xml
  target/surefire-reports/com.taskflow.mcp.TaskflowClientTest.txt
  target/surefire-reports/com.taskflow.mcp.TaskflowToolsTest.txt
  target/surefire-reports/com.taskflow.mcp.VencidasTest.txt
  target/taskflow-mcp.jar
  target/taskflow-mcp.jar.original
  target/test-classes/com/taskflow/mcp/TaskflowClientTest.class
  target/test-classes/com/taskflow/mcp/TaskflowToolsTest$ClienteFalso.class
  target/test-classes/com/taskflow/mcp/TaskflowToolsTest.class
  target/test-classes/com/taskflow/mcp/VencidasTest.class

C:/Users/virid/taskflow-copilot-viri823/evidencia/ (20 path(s))
  dia1/copilot-version.txt
  dia1/usage.txt
  dia1/uso-integrador.json
  dia1/verificador.txt
  dia2/checklist-overdue.txt
  dia2/comprobacion.txt
  dia2/pr.txt
  dia2/suite-main.txt
  dia2/usage.txt
  dia3/conteos.txt
  dia3/integrador.md
  dia3/issue-summary.txt
  dia3/mcp-list-inicio.txt
  dia3/mcp-list.txt
  dia3/playwright-tarea.txt
  dia3/playwright.md
  dia4/summary-sesion.md
  dia4/summary.diff
  dia4/verificar-sesion.md
  dia4/verificar.txt

C:/Users/virid/taskflow-copilot-viri823/ (10 path(s))
  .classpath
  .dockerignore
  .env.example
  .gitattributes
  .gitignore
  .project
  Dockerfile
  README.md
  docker-compose.yml
  pom.xml

C:/Users/virid/taskflow-copilot-viri823/.github/ (7 path(s))
  agents/revisor.agent.md
  agents/tester.agent.md
  copilot-instructions.md
  skills/crear-endpoint-taskflow/SKILL.md
  skills/crear-endpoint-taskflow/plantillas.md
  skills/verificar-taskflow/SKILL.md
  skills/verificar-taskflow/verificar.ps1

C:/Users/virid/taskflow-copilot-viri823/.settings/ (3 path(s))
  org.eclipse.core.resources.prefs
  org.eclipse.jdt.core.prefs
  org.eclipse.m2e.core.prefs

C:/Users/virid/taskflow-copilot-viri823/specs/ (3 path(s))
  overdue.md
  summary.md
  unassigned.md

C:/Users/virid/taskflow-copilot-viri823/docs/ (1 path(s))
  ARQUITECTURA.md

C:/Users/virid/taskflow-copilot-viri823/issues/ (1 path(s))
  summary.md

C:/Users/virid/taskflow-copilot-viri823/postman/ (1 path(s))
  taskflow-api-v2.postman_collection.json

[extensions: .class=81, .java=71, .txt=35, .xml=23, .md=16, .js=14, .html=10, .yml=9]

[cost: 0% used · $0.30 left]
```

</details>


---

<sub>11s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\controller\\ProjectController.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\controller\ProjectController.java`

<details>
<summary>134 lines</summary>

```
package com.taskflow.controller;

import com.taskflow.dto.ProjectRequest;
import com.taskflow.dto.ProjectResponse;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.dto.TaskResponse;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.mapper.ProjectMapper;
import com.taskflow.mapper.TaskMapper;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.service.ProjectService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

/**
 * ProjectController — la puerta HTTP de los proyectos: CRUD completo, en DTOs
 * (ProjectRequest / ProjectResponse); las tareas de un proyecto salen como TaskResponse.
 *
 * Repetición deliberada del patrón de TaskController: mismos gestos (201 + Location, @Valid, 404 vía
 * orElseThrow -> advice). Con el lado Project queda completa la tabla de endpoints de la API (menos /auth/*).
 */
@RestController
@Tag(name = "Projects", description = "CRUD de proyectos y sus tareas. Borrar un proyecto arrastra sus tareas (cascada).")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    /** GET /projects — todos los proyectos como ProjectResponse. */
    @Operation(summary = "Lista todos los proyectos",
            description = "Devuelve todos los proyectos como ProjectResponse (lista vacía si no hay ninguno).")
    @GetMapping("/projects")
    public List<ProjectResponse> getProjects() {
        return projectService.listar().stream()
                .map(ProjectMapper::aResponse)
                .toList();
    }

    /** GET /projects/{id} — 200 con ProjectResponse; 404 uniforme si no existe. */
    @Operation(summary = "Obtiene un proyecto por id",
            description = "200 con el ProjectResponse; 404 uniforme si el id no existe.")
    @GetMapping("/projects/{id}")
    public ProjectResponse getProject(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return ProjectMapper.aResponse(proyecto);
    }

    /**
     * GET /projects/{id}/tasks — las tareas de un proyecto como TaskResponse. Distinción clave:
     * proyecto inexistente -> 404 (orElseThrow); proyecto sin tareas -> 200 con []. El filtro
     * ?status= es opcional (mismo enum que /tasks). Delega en ProjectService.tareasDe.
     */
    @Operation(summary = "Lista las tareas de un proyecto",
            description = "Tareas del proyecto como TaskResponse; 404 si el proyecto no existe, 200 con [] si no tiene tareas. Filtro opcional ?status=.")
    @GetMapping("/projects/{id}/tasks")
    public List<TaskResponse> getTareasDeProyecto(
            @PathVariable("id") Long id,
            @RequestParam(name = "status", required = false) TaskStatus status) {   // status: opcional
        projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        List<Task> tareas = projectService.tareasDe(id);
        if (status != null) {                          // filtro opcional por estado
            tareas = tareas.stream().filter(t -> t.getStatus() == status).toList();
        }
        return tareas.stream().map(TaskMapper::aResponse).toList();
    }

    /** GET /projects/{id}/summary — resumen de tareas; 404 uniforme si el proyecto no existe. */
    @Operation(summary = "Obtiene el resumen de tareas de un proyecto",
            description = "Devuelve el total, el conteo por estado y las tareas vencidas; 404 si el proyecto no existe.")
    @GetMapping("/projects/{id}/summary")
    public ProjectSummaryResponse getResumen(@PathVariable("id") Long id) {
        Project proyecto = projectService.buscarPorId(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        return projectService.resumen(proyecto);
    }

    /**
     * POST /projects — 201 + Location a /projects/{id}. @Valid dispara Bean Validation (400 si falla).
     * El owner sale del JWT — el Authentication (inyectado por Spring Security) trae el username
     * del token; el service lo resuelve a ownerId. El dueño es QUIEN crea, no una constante.
     */
    @Operation(summary = "Crea un proyecto",
            description = "El owner se toma del usuario autenticado (el username del JWT).")
    @PostMapping("/projects")
    public ResponseEntity<ProjectResponse> createProject(@Valid @RequestBody ProjectRequest request,
                                                         Authentication authentication) {
        Project creado = projectService.crear(request, authentication.getName());
        URI location = ServletUriComponentsBuilder.fromCurrentContextPath()
                .path("/projects/{id}")
                .buildAndExpand(creado.getId())
                .toUri();
        return ResponseEntity.created(location).body(ProjectMapper.aResponse(creado));
    }

    /** PUT /projects/{id} — reemplazo COMPLETO. 200 con ProjectResponse; 404 si no existe. */
    @Operation(summary = "Reemplaza un proyecto",
            description = "Conserva id, owner y createdAt; name y description vienen del cuerpo.")
    @PutMapping("/projects/{id}")
    public ProjectResponse updateProject(@PathVariable("id") Long id,
                                         @Valid @RequestBody ProjectRequest request) {
        Project actualizado = projectService.reemplazar(id, request);
        return ProjectMapper.aResponse(actualizado);
    }

    /**
     * DELETE /projects/{id} — 204 No Content; 404 si no existe. Borra en cascada las tareas del
     * proyecto (regla "no Task sin Project").
     *
     * La regla de negocio, aplicada: @PreAuthorize se evalúa ANTES del método: pasa si el
     * usuario es ADMIN o es el owner del proyecto (bean @projectSecurity, data-driven). Un USER que no
     * es owner -> 403 (la API SÍ sabe quién es, por eso 403 y no 401). Proyecto inexistente ->
     * esOwner devuelve true a propósito para que hable el 404 del servicio.
     */
    @Operation(summary = "Borra un proyecto y sus tareas",
            description = "Solo ADMIN o el owner. Un USER no-owner recibe 403.")
    @PreAuthorize("hasRole('ADMIN') or @projectSecurity.esOwner(#id, authentication.name)")
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable("id") Long id) {
        projectService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>11s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\dto\\ProjectSummaryResponse.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\dto\ProjectSummaryResponse.java`

<details>
<summary>12 lines</summary>

```
package com.taskflow.dto;

import com.taskflow.model.TaskStatus;

import java.util.Map;

public record ProjectSummaryResponse(
        Long projectId,
        String projectName,
        long totalTasks,
        Map<TaskStatus, Long> byStatus,
        long overdue
) {
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>11s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\mapper\\ProjectMapper.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\mapper\ProjectMapper.java`

<details>
<summary>30 lines</summary>

```
package com.taskflow.mapper;

import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.dto.ProjectResponse;
import com.taskflow.model.Project;
import com.taskflow.model.TaskStatus;

import java.util.Map;

/**
 * ProjectMapper — puente DTO &lt;-&gt; dominio del lado Project. Estático, a mano, sin MapStruct.
 *
 * Mapeo trivial: la entidad guarda 'ownerId' directo (no un objeto User), así que aResponse no
 * deriva el id desde un objeto — lee p.getOwnerId() tal cual. Cuando el
 * dominio coincide con el contrato de salida (ProjectResponse con ownerId Long), el mapeo es una línea.
 */
public final class ProjectMapper {

    private ProjectMapper() {
        // no instanciable
    }

    /** Entidad -> DTO de salida. ownerId sale directo del campo (sin puente por objeto). */
    public static ProjectResponse aResponse(Project p) {
        return new ProjectResponse(p.getId(), p.getName(), p.getDescription(),
                p.getOwnerId(), p.getCreatedAt());
    }

    /** Proyecto y conteos calculados -> DTO de salida del resumen. */
    public static ProjectSummaryResponse aResumen(Project proyecto, long totalTasks,
                                                  Map<TaskStatus, Long> byStatus, long overdue) {
        return new ProjectSummaryResponse(proyecto.getId(), proyecto.getName(),
                totalTasks, byStatus, overdue);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>11s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\service\\ProjectService.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\service\ProjectService.java`

<details>
<summary>110 lines</summary>

```
package com.taskflow.service;

import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.dto.ProjectRequest;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.mapper.ProjectMapper;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.model.User;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * ProjectService — la capa de negocio del lado Project. Cero HTTP aquí (el "no existe" se traduce con
 * orElseThrow -> ProjectNotFoundException; el advice le pone el 404).
 *
 * Dos decisiones que se ven aquí:
 *   - Project guarda un ownerId (Long), no un objeto User, así que 'crear' y 'reemplazar' manejan
 *     ese Long. 'crear' construye con id null y la BD asigna el id (IDENTITY).
 *   - 'tareasDe' usa la derived query taskRepository.findByProjectId(id) en vez de filtrar findAll()
 *     con un stream: el filtro lo hace la BD.
 */
@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;   // para resolver el owner desde el username del JWT

    public ProjectService(ProjectRepository projectRepository, TaskRepository taskRepository,
                          UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    /** Todos los proyectos. */
    public List<Project> listar() {
        return projectRepository.findAll();
    }

    /** Un proyecto por id (el Optional sube tal cual: el controller decide 404 vs 200). */
    public Optional<Project> buscarPorId(Long id) {
        return projectRepository.findById(id);
    }

    /**
     * Las tareas de un proyecto, con la derived query taskRepository.findByProjectId(projectId):
     * el WHERE project_id = ? lo hace
     * la BD (viajan solo las filas del proyecto). "no existe el proyecto" (404) lo decide el
     * controller con buscarPorId; ESTE método, si el proyecto existe pero no tiene tareas, devuelve
     * [] (-> 200 con []). No son lo mismo.
     */
    public List<Task> tareasDe(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    /** Resume las tareas por estado y cuenta las que el dominio considera vencidas. */
    public ProjectSummaryResponse resumen(Project proyecto) {
        List<Task> tareas = taskRepository.findByProjectId(proyecto.getId());
        Map<TaskStatus, Long> byStatus = new EnumMap<>(TaskStatus.class);
        for (TaskStatus estado : TaskStatus.values()) {
            byStatus.put(estado, 0L);
        }
        for (Task tarea : tareas) {
            byStatus.merge(tarea.getStatus(), 1L, Long::sum);
        }
        long overdue = tareas.stream().filter(Task::estaVencida).count();
        return ProjectMapper.aResumen(proyecto, tareas.size(), byStatus, overdue);
    }

    /**
     * Crea un proyecto (POST): el request trae name y description; el ownerId NO es una constante
     * — se resuelve del USERNAME AUTENTICADO (el que puso el JWT en el
     * Authentication). El dueño no lo decide el cliente ni una semilla: es QUIEN llama. createdAt = hoy;
     * id == null -> la BD lo asigna (IDENTITY).
     */
    public Project crear(ProjectRequest request, String ownerUsername) {
        User owner = userRepository.findByUsername(ownerUsername)
                .orElseThrow(() -> new UsernameNotFoundException(ownerUsername));
        Project nuevo = new Project(null, request.name(), request.description(),
                owner.getId(), LocalDate.now());
        return projectRepository.save(nuevo);
    }

    /**
     * Reemplazo COMPLETO (PUT): existe -> reconstruye con el MISMO id, conservando ownerId y createdAt
     * (el cliente no los toca); name y description vienen del request. save con id presente = update.
     * No existe -> 404.
     */
    public Project reemplazar(Long id, ProjectRequest request) {
        Project actual = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        Project reemplazo = new Project(actual.getId(), request.name(), request.description(),
                actual.getOwnerId(), actual.getCreatedAt());
        return projectRepository.save(reemplazo);
    }

    /**
     * Elimina un proyecto (DELETE) con CASCADA MANUAL: borra primero sus tareas (regla "no Task sin
     * Project" — y además la FK task.project_id lo EXIGE: borrar el proyecto con tareas colgando daría
     * una violación de integridad) y luego el proyecto. No existe -> 404. La regla owner/ADMIN no
     * vive aquí: la aplica el @PreAuthorize del controller antes de llegar a este método.
     */
    public void eliminar(Long id) {
        projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(id));
        tareasDe(id).forEach(t -> taskRepository.deleteById(t.getId()));   // cascada manual (la FK obliga el orden)
        projectRepository.deleteById(id);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\slice\\ProjectSummaryControllerTest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java`

<details>
<summary>55 lines</summary>

```
package com.taskflow.slice;

import com.taskflow.controller.ProjectController;
import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.model.Project;
import com.taskflow.model.TaskStatus;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Map;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProjectController.class)
@AutoConfigureMockMvc(addFilters = false)
class ProjectSummaryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
        when(projectService.buscarPorId(2L))
                .thenReturn(Optional.of(new Project(2L, "App Móvil", "d", 1L, null)));
        when(projectService.resumen(any(Project.class))).thenReturn(new ProjectSummaryResponse(
                2L, "App Móvil", 4,
                Map.of(TaskStatus.TODO, 1L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1));

        mockMvc.perform(get("/projects/2/summary"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.projectId").value(2))
                .andExpect(jsonPath("$.projectName").value("App Móvil"))
                .andExpect(jsonPath("$.totalTasks").value(4))
                .andExpect(jsonPath("$.byStatus.TODO").value(1))
                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(2))
                .andExpect(jsonPath("$.byStatus.DONE").value(1))
                .andExpect(jsonPath("$.overdue").value(1));
    }

    @Test
    void getResumen_proyectoInexistente_devuelve404() throws Exception {
        when(projectService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/projects/99/summary"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\unit\\ProjectSummaryServiceTest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java`

<details>
<summary>56 lines</summary>

```
package com.taskflow.unit;

import com.taskflow.dto.ProjectSummaryResponse;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.ProjectService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjectSummaryServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ProjectService service;

    private final Project proyecto = new Project(2L, "App Móvil", "d", 1L, null);

    @Test
    void resumen_cuentaEstadosYVencidas() throws TaskValidationException {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of(
                tarea(1L, TaskStatus.TODO, LocalDate.now().minusDays(1)),
                tarea(2L, TaskStatus.TODO, null),
                tarea(3L, TaskStatus.IN_PROGRESS, null),
                tarea(4L, TaskStatus.IN_PROGRESS, null),
                tarea(5L, TaskStatus.DONE, LocalDate.now().minusDays(1))));

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 5,
                Map.of(TaskStatus.TODO, 2L, TaskStatus.IN_PROGRESS, 2L, TaskStatus.DONE, 1L), 1),
                service.resumen(proyecto));
    }

    @Test
    void resumen_sinTareas_devuelveCerosEnCadaEstado() {
        when(taskRepository.findByProjectId(2L)).thenReturn(List.of());

        assertEquals(new ProjectSummaryResponse(2L, "App Móvil", 0,
                Map.of(TaskStatus.TODO, 0L, TaskStatus.IN_PROGRESS, 0L, TaskStatus.DONE, 0L), 0),
                service.resumen(proyecto));
    }

    private Task tarea(Long id, TaskStatus status, LocalDate dueDate) throws TaskValidationException {
        return new Task(id, "Tarea " + id, "d", status, Priority.MED, 2L, 1L, dueDate);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\model\\Task.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\model\Task.java`

<details>
<summary>226 lines</summary>

```
package com.taskflow.model;

import com.taskflow.exception.TaskValidationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Task — entidad central del dominio TaskFlow (persistida con JPA).
 *
 * Es una clase de dominio normal (8 campos, validaciones, comportamiento): NO hay un "modelo de
 * BD" aparte. Lo que la hace entidad, todo por anotación:
 *   - @Entity + @Table(name = "tasks"): esta clase mapea a la tabla TASKS.
 *   - @Id + @GeneratedValue(IDENTITY): el id lo asigna la BD (columna autoincremental). Nada de
 *     secuencia manual en Java: el id lo pone la BD y nadie más.
 *   - @Enumerated(STRING) en status y priority: se guardan como TEXTO ('TODO'), NUNCA como ORDINAL
 *     (0,1,2): reordenar o insertar un enum corrompería datos históricos. El orden LOW,MED,HIGH
 *     es contrato del SORT (compareTo), no del almacenamiento.
 *   - relación @ManyToOne Task->Project (patrón "asociación de solo lectura"): la COLUMNA la
 *     manda el escalar 'projectId' (por eso Task.crear, TaskService, mappers y DTOs hablan de projectId);
 *     el objeto 'project' solo NAVEGA. Frase ancla: "la columna manda; el objeto navega".
 *
 * Tensión JPA vs validaciones: JPA rehidrata
 * por reflexión con un constructor sin args protegido, SIN pasar por las validaciones. Está bien:
 * Task.crear(...) sigue siendo el ÚNICO camino de CREACIÓN de negocio; JPA solo REHIDRATA datos que
 * ya existían (la distinción crear/rehidratar).
 *
 * OJO: las columnas persistentes NO pueden ser 'final' (JPA las escribe por reflexión tras el no-arg);
 * por eso title/description/projectId/dueDate no son 'final'. La inmutabilidad
 * de negocio la sigue garantizando la ausencia de setters públicos para esos campos.
 */
@Entity
@Table(name = "tasks")
public class Task implements Comparable<Task> {

    // Reglas de longitud del título (regla de negocio).
    private static final int TITULO_MIN = 3;
    private static final int TITULO_MAX = 120;

    // id nace null; lo asigna la BD (IDENTITY). Ver setId (uso interno de JPA/repo).
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String title;

    private String description;                 // por convención -> columna DESCRIPTION

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;                  // texto 'TODO'/'IN_PROGRESS'/'DONE' (nunca 0/1/2)

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;                  // texto 'LOW'/'MED'/'HIGH'

    // La COLUMNA project_id la posee este escalar (insertable/updatable por default). Sigue siendo
    // el dueño: Task.crear, el mapper y el servicio hablan con projectId, no con el objeto.
    @Column(name = "project_id", nullable = false)
    private Long projectId;

    // assigneeId se queda Long a secas (juicio explícito): es nullable, NUNCA navegamos al User
    // completo al leer tareas, y las derived queries operan igual. No toda FK necesita ser objeto:
    // mapea objeto cuando NAVEGAS, deja el id cuando solo REFERENCIAS.
    @Column(name = "assignee_id")
    private Long assigneeId;

    private LocalDate dueDate;                  // por convención -> columna DUE_DATE (camelCase->snake_case)

    /**
     * Asociación de SOLO LECTURA hacia el proyecto. Comparte la MISMA columna project_id con
     * el escalar de arriba, pero marcada insertable=false/updatable=false: no escribe la columna (el
     * escalar lo hace), solo permite NAVEGAR (task.getProject().getName()). LAZY: no se carga hasta
     * que se toca — y fuera de una sesión abierta, tocarla lanza LazyInitializationException (por eso
     * la API responde con DTOs, nunca con la entidad).
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id", insertable = false, updatable = false)
    private Project project;

    /**
     * Constructor NO-ARG protegido: EXCLUSIVO de JPA (rehidratación por reflexión). Nunca es un camino
     * de creación de negocio. Su existencia es obligatoria para cualquier @Entity: sin él, al arrancar
     * Hibernate lanza "No default constructor for entity: com.taskflow.model.Task".
     */
    protected Task() {
        // solo para JPA: rehidratación, nunca creación de negocio
    }

    /**
     * Constructor de REHIDRATACIÓN: reconstruye una tarea que YA existía (semilla del DataSeeder,
     * datos releídos). Valida las INVARIANTES que siempre deben cumplirse (título y proyecto), pero
     * NO la regla temporal de dueDate: una tarea vencida es un dato válido que hay que poder releer.
     */
    public Task(Long id, String title, String description, TaskStatus status,
                Priority priority, Long projectId, Long assigneeId, LocalDate dueDate)
            throws TaskValidationException {
        // Invariante 1: título obligatorio, 3-120 chars.
        if (title == null || title.isBlank()) {
            throw new TaskValidationException("El título es obligatorio (no puede ir vacío).");
        }
        if (title.length() < TITULO_MIN || title.length() > TITULO_MAX) {
            throw new TaskValidationException(
                    "El título debe tener entre " + TITULO_MIN + " y " + TITULO_MAX
                            + " caracteres; recibí " + title.length() + ": \"" + title + "\".");
        }
        // Invariante 2: una tarea no puede existir sin proyecto (regla de negocio).
        if (projectId == null) {
            throw new TaskValidationException(
                    "Una tarea no puede existir sin proyecto (projectId == null).");
        }
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.projectId = projectId;
        this.assigneeId = assigneeId;
        this.dueDate = dueDate;
    }

    /**
     * Factory de CREACIÓN de negocio: añade la regla temporal (dueDate no en el pasado) y delega en
     * el constructor. id nace null, status nace TODO. La usan el mapper y el servicio tal cual: que
     * Task sea @Entity no cambia esta firma.
     */
    public static Task crear(String title, String description, Priority priority,
                             LocalDate dueDate, Long projectId, Long assigneeId)
            throws TaskValidationException {
        if (dueDate != null && dueDate.isBefore(LocalDate.now())) {
            throw new TaskValidationException(
                    "La fecha límite no puede estar en el pasado: " + dueDate + ".");
        }
        return new Task(null, title, description, TaskStatus.TODO, priority, projectId, assigneeId, dueDate);
    }

    // ---- Comportamiento: vive CON los datos ----

    /** true si tiene fecha, ya pasó, y la tarea aún no está terminada. */
    public boolean estaVencida() {
        return dueDate != null && dueDate.isBefore(LocalDate.now()) && status != TaskStatus.DONE;
    }

    // ---- Getters ----

    public Long getId() {
        return id;
    }

    /** Uso interno (JPA/repo) para el id autoincremental. Nadie más lo llama a mano. */
    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public Priority getPriority() {
        return priority;
    }

    public Long getProjectId() {
        return projectId;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    /**
     * Navega al proyecto asociado (asociación de solo lectura). Fuera de una sesión JPA abierta puede
     * lanzar LazyInitializationException (por eso la API expone DTOs, no la entidad). En el runtime
     * nadie del camino principal lo usa; existe para NAVEGAR cuando haga falta.
     */
    public Project getProject() {
        return project;
    }

    // ---- Setters SOLO donde el dominio muta ----

    /**
     * Cambia el estado aplicando la regla de negocio: no se puede pasar a DONE una tarea sin
     * responsable (assigneeId). La regla vive AQUÍ, no en el servicio ni en el controller.
     */
    public void setStatus(TaskStatus status) throws TaskValidationException {
        if (status == TaskStatus.DONE && assigneeId == null) {
            throw new TaskValidationException(
                    "No se puede marcar como " + TaskStatus.DONE
                            + " una tarea sin responsable: \"" + title + "\".");
        }
        this.status = status;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    // ---- Identidad de ENTIDAD por id (literalmente lo que hace JPA) ----

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Task otra = (Task) o;
        return Objects.equals(id, otra.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // ---- Orden natural por prioridad (Comparable) ----

    @Override
    public int compareTo(Task otra) {
        return this.priority.compareTo(otra.priority);
    }

    @Override
    public String toString() {
        return "Task{id=" + id
                + ", title='" + title + '\''
                + ", status=" + status
                + ", priority=" + priority
                + ", assigneeId=" + (assigneeId == null ? "sin asignar" : assigneeId)
                + ", dueDate=" + (dueDate == null ? "sin fecha" : dueDate)
                + (estaVencida() ? " *VENCIDA*" : "")
                + '}';
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\config\\SecurityConfig.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\config\SecurityConfig.java`

<details>
<summary>165 lines</summary>

```
package com.taskflow.config;

import com.taskflow.security.JwtAuthenticationFilter;
import jakarta.servlet.DispatcherType;
import java.util.List;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

/**
 * SecurityConfig — la configuración de seguridad de la API. Reemplaza CADA default de
 * spring-boot-starter-security:
 *   - la SecurityFilterChain por defecto -> nuestra chain con lambda DSL (moderna: el
 *     WebSecurityConfigurerAdapter MURIÓ en Spring Security 6, los tutoriales viejos no compilan);
 *   - el usuario en memoria -> la tabla users (vía JpaUserDetailsService);
 *   - Basic Auth -> JWT stateless (nuestro JwtAuthenticationFilter).
 *
 * @EnableMethodSecurity habilita @PreAuthorize (la regla de owner en el DELETE de proyectos).
 * Decisión de diseño: reglas por URL para lo GRUESO (aquí) + UN @PreAuthorize para lo DATA-DRIVEN.
 */
@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
    }

    /**
     * La SecurityFilterChain. ORDEN de los matchers: de lo específico a lo general, y
     * anyRequest().authenticated() SIEMPRE al final (declararlo antes de un permitAll ->
     * IllegalStateException y la app NI ARRANCA).
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // CSRF deshabilitado: protege apps con SESIÓN/cookies (un atacante forja requests que
                // viajan con tu cookie). Con token en header no hay cookie que forjar. En una app
                // server-side con sesión NO se deshabilita.
                .csrf(csrf -> csrf.disable())
                // CORS ANTES que todo lo demas: sin esto, un frontend servido en otro origen
                // (localhost:5173, :3000, :4200...) ni siquiera llega. El navegador manda primero
                // un OPTIONS de preflight, ese OPTIONS no lleva token, cae en
                // anyRequest().authenticated() -> 401, y el navegador cancela la peticion real.
                // El sintoma que ve quien programa el front es un error de CORS que no menciona
                // autenticacion por ningun lado. Con .cors(), Spring Security atiende el preflight
                // ANTES de la cadena de autenticacion.
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .authorizeHttpRequests(auth -> auth
                        // ERROR primero, y no es un detalle: cuando Spring no encuentra un handler
                        // responde 404 y REENVIA a /error. Ese reenvio vuelve a pasar por esta cadena,
                        // /error no estaba permitido, y el resultado era un 401 "No autenticado" para
                        // CUALQUIER ruta mal escrita. Quien se equivocaba en una letra de la URL se
                        // ponia a arreglar su login, que no era el problema. Permitiendo el dispatch
                        // de ERROR, el codigo real (404) llega intacto al cliente.
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        // La UI estática (index.html, register.html,
                        // projects.html, project.html, help.html y sus css/js), que vive
                        // en src/main/resources/static/. Sin esta línea, anyRequest()
                        // .authenticated() devuelve 401 hasta para "/" y el navegador no
                        // llega ni a pintar el login: la UI no se puede servir desde aquí.
                        // Solo GET, y solo la raíz o rutas con extensión — el API no usa
                        // extensiones, así que no hay forma de que choquen.
                        .requestMatchers(HttpMethod.GET,
                                "/", "/*.html", "/css/**", "/js/**", "/favicon.ico").permitAll()
                        // Público: login/registro y las herramientas de doc/consola.
                        .requestMatchers("/auth/**").permitAll()
                        // /info: metadatos del servicio (nombre + versión) — PÚBLICO para el smoke
                        // test de un despliegue (curl http://<host>:8080/info). Sin esta línea
                        // heredaría anyRequest().authenticated() -> 401 sin token, y el smoke test
                        // no podría distinguir "no desplegado" de "desplegado y pidiendo login".
                        .requestMatchers("/info").permitAll()
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
                        .requestMatchers("/h2-console/**").permitAll()
                        // Todo lo demás exige autenticación (sin token -> 401).
                        .anyRequest().authenticated())
                // Stateless: el servidor no guarda sesión; cada request se autoexplica con su token.
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Sin este entry point, el anónimo recibiría 403; lo forzamos a 401 JSON (la
                // distinción 401 vs 403 depende de esto).
                .exceptionHandling(eh -> eh
                        .authenticationEntryPoint(restAuthenticationEntryPoint())
                        .accessDeniedHandler(restAccessDeniedHandler()))
                // La consola H2 se pinta en un <frame>: permitir same-origin para que no salga en blanco.
                .headers(h -> h.frameOptions(f -> f.sameOrigin()))
                // Nuestro filtro JWT ANTES del de user/password: si hay Bearer válido, ya deja autenticado.
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /**
     * CORS para frontends servidos en otro origen. Origen abierto A PROPOSITO: cada frontend corre en
     * su propio puerto (Vite 5173, CRA 3000, Angular 4200...) y mantener una lista de orígenes
     * sería pelearse con ella a cada cambio.
     *
     * allowCredentials queda en FALSE, y por eso "*" es admisible: el token viaja en la cabecera
     * Authorization, no en una cookie. Si algun dia se pasara a cookies, "*" dejaria de estar
     * permitido por la propia especificacion y habria que enumerar los origenes.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration cfg = new CorsConfiguration();
        cfg.setAllowedOriginPatterns(List.of("*"));
        cfg.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        cfg.setAllowedHeaders(List.of("*"));
        cfg.setAllowCredentials(false);
        cfg.setMaxAge(3600L);   // el navegador cachea el preflight una hora
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cfg);
        return source;
    }

    /** BCrypt: salt automático + factor de costo. El mismo password da hashes DISTINTOS -> matches(). */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * AuthenticationManager: Spring lo arma a partir de los
     * beans presentes (nuestro UserDetailsService + PasswordEncoder) en un DaoAuthenticationProvider.
     * Lo usa AuthService.login para verificar credenciales.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    /**
     * Entry point: responde 401 JSON cuando un request SIN autenticación toca un endpoint
     * protegido. "No sé quién eres" -> 401 (autenticación), distinto del 403 (autorización).
     */
    @Bean
    public AuthenticationEntryPoint restAuthenticationEntryPoint() {
        return (request, response, authException) -> {
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"status\":401,\"message\":\"No autenticado: falta un token válido.\"}");
        };
    }

    /**
     * Access denied handler: 403 JSON cuando un usuario AUTENTICADO no tiene permiso
     * (la regla @PreAuthorize del owner al borrar un proyecto ajeno). Distinto del 401.
     */
    @Bean
    public AccessDeniedHandler restAccessDeniedHandler() {
        return (request, response, ex) -> {
            response.setStatus(HttpStatus.FORBIDDEN.value());
            response.setContentType(MediaType.APPLICATION_JSON_VALUE);
            response.getWriter().write("{\"status\":403,\"message\":\"Sin permiso para esta operación.\"}");
        };
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\advice\\GlobalExceptionHandler.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\advice\GlobalExceptionHandler.java`

<details>
<summary>117 lines</summary>

```
package com.taskflow.advice;

import com.taskflow.dto.ErrorResponse;
import com.taskflow.exception.ProjectNotFoundException;
import com.taskflow.exception.TaskNotFoundException;
import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.exception.UsernameAlreadyExistsException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;
import java.util.List;

/**
 * GlobalExceptionHandler — el INTERCEPTOR GLOBAL de excepciones de la API. Centraliza en un solo
 * lugar lo que sin él queda disperso: el 404 a mano en cada controller, el 400 default feo de Boot,
 * y la TaskValidationException dando 500.
 *
 * @RestControllerAdvice = @ControllerAdvice + @ResponseBody: cada método devuelve el cuerpo JSON
 * directo. Cada @ExceptionHandler ataja UN tipo (o una lista de tipos) y lo traduce al ErrorResponse
 * uniforme con su status. Spring elige el handler MÁS ESPECÍFICO declarado.
 *
 * Mapa de decisión de status:
 *   400 = el request está mal construido/formato   (Bean Validation, JSON malformado, tipo ilegible)
 *   404 = el recurso no existe
 *   422 = el request es impecable, pero el ESTADO del negocio dice "no" (regla de estado)
 *
 * Lección "el advice tragón": NO declaramos un handler de Exception.class
 * "por si acaso" — se tragaría los 400/404 que Spring ya lanza (HttpMessageNotReadableException,
 * NoResourceFoundException) y los volvería 500. Regla: maneja lo que CONOCES; deja que Spring
 * responda su default para lo que no. Si algún día declaras el genérico, declara TAMBIÉN explícitas
 * las de Spring que te importan (como estas de abajo) y re-prueba los casos de error.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /** 404 — recurso inexistente. Un solo handler para las dos excepciones de "no encontrado". */
    @ExceptionHandler({TaskNotFoundException.class, ProjectNotFoundException.class})
    public ResponseEntity<ErrorResponse> handleNotFound(RuntimeException ex) {
        return construir(HttpStatus.NOT_FOUND, ex.getMessage(), List.of());
    }

    /**
     * 400 — reglas de dominio violadas al CREAR/EDITAR (título fuera de rango, projectId nulo,
     * dueDate en el pasado al crear). Es la checked TaskValidationException subiendo desde
     * Task.crear/constructor: aquí es donde "la fecha pasada da 400".
     */
    @ExceptionHandler(TaskValidationException.class)
    public ResponseEntity<ErrorResponse> handleTaskValidation(TaskValidationException ex) {
        return construir(HttpStatus.BAD_REQUEST, ex.getMessage(), List.of());
    }

    /**
     * 400 con DETALLE POR CAMPO — falló @Valid en un @RequestBody (Bean Validation en la frontera).
     * getFieldErrors() + stream map a "campo: mensaje": el cuerpo default de Boot,
     * feo y sin detalle, se vuelve una lista accionable de qué campo falló y por qué.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleBeanValidation(MethodArgumentNotValidException ex) {
        List<String> errores = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .toList();
        return construir(HttpStatus.BAD_REQUEST, "La validación de la petición falló.", errores);
    }

    /**
     * 400 — JSON malformado o valor ilegible (una coma de más, un enum que no matchea como
     * {"status":"FINISHED"}). Ocurre en la DESERIALIZACIÓN, ANTES de @Valid: por eso el parseo NUNCA
     * dispara la validación (parseo != validación). Handler EXPLÍCITO de esta excepción DE Spring.
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleUnreadable(HttpMessageNotReadableException ex) {
        return construir(HttpStatus.BAD_REQUEST, "JSON malformado o valor ilegible.", List.of());
    }

    /**
     * 422 — el request es sintácticamente impecable, pero el ESTADO del dominio no permite la
     * operación ("no DONE sin assignee"). TaskService.cambiarStatus tradujo la TaskValidationException
     * de setStatus a esta TaskStateException. Es la distinción de diseño frente al 400.
     */
    @ExceptionHandler(TaskStateException.class)
    public ResponseEntity<ErrorResponse> handleState(TaskStateException ex) {
        return construir(HttpStatus.UNPROCESSABLE_ENTITY, ex.getMessage(), List.of());
    }

    /**
     * 409 — username duplicado al registrar. El request es válido, pero choca con el estado
     * actual del recurso (username único). AuthService.register lanza UsernameAlreadyExistsException.
     */
    @ExceptionHandler(UsernameAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleUsernameExists(UsernameAlreadyExistsException ex) {
        return construir(HttpStatus.CONFLICT, ex.getMessage(), List.of());
    }

    /**
     * 401 — credenciales inválidas en el login. El AuthenticationManager lanza
     * BadCredentialsException DENTRO del controller /auth/login (endpoint público), así que SÍ llega
     * al advice (contraste con las excepciones del filtro JWT, que corren antes del DispatcherServlet
     * y este advice NO ve). No se filtra si falló el usuario o el password: mensaje genérico a propósito.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentials(BadCredentialsException ex) {
        return construir(HttpStatus.UNAUTHORIZED, "Credenciales inválidas.", List.of());
    }

    /**
     * 400 para un path variable de tipo ilegible: GET /tasks/abc (id no numérico) sin este handler da
     * un 400 default sin cuerpo uniforme; aquí lo unificamos al ErrorResponse.
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        return construir(HttpStatus.BAD_REQUEST,
                "El parámetro '" + ex.getName() + "' tiene un valor ilegible.", List.of());
    }

    /** Fábrica del cuerpo uniforme: mismo formato para todos los status. */
    private ResponseEntity<ErrorResponse> construir(HttpStatus status, String message, List<String> errors) {
        ErrorResponse cuerpo = new ErrorResponse(Instant.now(), status.value(), message, errors);
        return ResponseEntity.status(status).body(cuerpo);
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>19s</sub>

### `rg`

**getResumen|resumen\\(|projectInexistente|proyectoExistente|addFilters**

`"getResumen|resumen\(|projectInexistente|proyectoExistente|addFilters" (src\main\java\com\taskflow\controller\ProjectController.java)`

```
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\controller\ProjectController.java:94:    public ProjectSummaryResponse getResumen(@PathVariable("id") Long id) {
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\controller\ProjectController.java:97:        return projectService.resumen(proyecto);

[cost: 2% used · $0.30 left]
```


---

<sub>19s</sub>

### `rg`

**getResumen\_proyecto|byStatus|status\\(\\)\\.value**

`"getResumen_proyecto|byStatus|status\(\)\.value" (src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java)`

<details>
<summary>6 matches</summary>

```
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:39:    void getResumen_proyectoExistente_devuelve200ConCadaCampo() throws Exception {
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:51:                .andExpect(jsonPath("$.byStatus.TODO").value(1))
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:52:                .andExpect(jsonPath("$.byStatus.IN_PROGRESS").value(2))
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:53:                .andExpect(jsonPath("$.byStatus.DONE").value(1))
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ProjectSummaryControllerTest.java:58:    void getResumen_proyectoInexistente_devuelve404() throws Exception {

[cost: 2% used · $0.30 left]
```

</details>


---

<sub>19s</sub>

### `rg`

**resumen\_cuenta|resumen\_sinTareas|estaVencida|EnumMap**

`"resumen_cuenta|resumen_sinTareas|estaVencida|EnumMap" (src\main\java\com\taskflow\service\ProjectService.java, src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java)`

<details>
<summary>6 matches</summary>

```
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:44:    void resumen_cuentaEstadosYVencidas() throws TaskValidationException {
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\unit\ProjectSummaryServiceTest.java:58:    void resumen_sinTareas_devuelveCerosEnCadaEstado() {
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\service\ProjectService.java:18:import java.util.EnumMap;
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\service\ProjectService.java:71:        Map<TaskStatus, Long> byStatus = new EnumMap<>(TaskStatus.class);
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\service\ProjectService.java:78:        long overdue = tareas.stream().filter(Task::estaVencida).count();

[cost: 2% used · $0.30 left]
```

</details>


---

<sub>27s</sub>

### Copilot

| # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
|---|---|---|---|---|---|
| 1 | Sugerencia | `src/test/java/com/taskflow/slice/ProjectSummaryControllerTest.java:26` | Tests que prueban algo | `addFilters = false` omite la seguridad; no hay prueba de que una petición sin token reciba 401 ni de que cualquier usuario autenticado pueda consultar el resumen. | Añadir pruebas de seguridad para esos casos, sin desactivar los filtros en ellas. |

**Casos sin test:** petición sin token → 401; usuario autenticado que consulta un proyecto ajeno. El resto de los casos funcionales está cubierto: conteos por estado, vencidas, proyecto sin tareas y proyecto inexistente. El diff no modifica tests existentes; el endpoint, el DTO y los conteos respetan la especificación y reutilizan `Task.estaVencida()`.

Veredicto: APROBADO

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>
