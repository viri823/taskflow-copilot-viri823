# Proyecto final · Semana 3 · GitHub Copilot

**Alumno:** `Viridiana Meza Escobedo` · **Usuario de GitHub:** `viri823`

## 1. Qué construí

| | Feature | Especificación |
|---|---|---|
| [x] | `PATCH /tasks/{id}/assignee` — cambiar el responsable | [`specs/assignee.md`](../specs/assignee.md) |

## 2. El pull request 

- **URL del PR (mergeado):** `https://github.com/viri823/taskflow-copilot-viri823/pull/5`
- **Commit del merge en `main`:** `64185d9 (HEAD -> main, origin/main, origin/HEAD) Merge pull request #5 from viri823/feature/assignee`
- **Comentarios de Copilot code review:** `1`

## 3. Cómo lo hice

| Paso | Qué hice | Evidencia |
|---|---|---|
| Rama y spec | `git switch -c feature/assignee y copié la spec a `specs/` | `git log --oneline main..feature/assignee` (antes del merge) |
| Implementación | `copilot -p "/crear-endpoint-taskflow …"` con `gpt-6-luna` | `semana3/sesion-implementacion.md` (tiene la línea `Skill "crear-endpoint-taskflow" loaded successfully`) |
| Revisión | agente `revisor` sobre `semana3/proyecto-final.diff` | `semana3/revision.md` (termina con `Veredicto:`) |
| Tests | `mvn test` en verde | `[INFO] Tests run: 87, Failures: 0, Errors: 0, Skipped: 0` |
| Comprobación REST | `verificar.ps1` con `casos-assignee.ps1` | sección 5 de este documento |
| Code review | Copilot en el PR | la pestaña *Files changed* del PR |

## 4. Qué hizo el agente y qué corregí yo

| # | Qué hizo mal el agente (archivo) | Quién lo detectó | Cómo quedó corregido |
|---|---|---|---|
| 1 | El test de flujo no comprobaba de verdad que `assignee_id` se guardara: la clase tiene `@Transactional`, así que el GET posterior releía la misma entidad en memoria y la aserción `$.assigneeId == 2` pasaría aunque la columna no se actualizara. No había `flush()` ni `clear()` entre el PATCH y el GET. Archivo: `ReasignarTareaFlowTest.java` (líneas 49-51) | Copilot code review (severidad Medium). Antes de aplicarlo comprobé que era cierto: `@Transactional` en la línea 23, sin `EntityManager`, `flush` ni `clear` en el archivo, y `TaskRepositoryTest.java:130-132` documenta la misma regla | Se lo pedí al agente con un prompt (`copilot -p "Lee semana3/code-review.md y aplica esos comentarios de code review. Puedes cambiar los tests que agregaste en esta rama (git diff main); no modifiques los tests que ya estaban en main. Al terminar corre mvn -q test." --allow-tool=write --allow-tool='shell(mvn:*)' --max-ai-credits 30 --disable-mcp-server taskflow --disable-mcp-server playwright`) y él agregó `EntityManager` con `flush()` y `clear()` antes del GET. `mvn test` en BUILD SUCCESS.` |
| 2 | En el primer intento, el código dejó `SecurityRulesTest` (test existente) con 2 errores (`deleteProject_comoAnaOwner_devuelve204` y `deleteProject_comoLuisNoOwner_devuelve403`, `The given id must not be null`), mientras `main` pasaba 78/78  | `mvn test` (verificación del PF-2); confirmé que `main` pasaba limpio | Descarté el intento (`git restore`/`git clean` en `src`) y repetí el prompt una vez; el segundo intento dio BUILD SUCCESS. Créditos de ambos intentos en `creditos.txt` |  

**Lo que el agente hizo bien a la primera:** creó exactamente las dos clases de test que pedía la spec (`ReasignarTareaControllerTest` y `ReasignarTareaServiceTest`) sin modificar ni borrar ningún test existente, y limitó el código de producción a `TaskController`, `TaskService` y el DTO nuevo `TaskAssigneeUpdateRequest`.

## 5. Comprobaciones REST

```Repositorio: C:\Users\virid\taskflow-copilot-viri823
URL de la app: http://127.0.0.1:8080
Empaquetando con Maven (mvn -q package -DskipTests), tarda unos segundos...
App arrancando (PID 17548). Esperando a que /info responda...
App lista en 9 s.
[OK]    GET /tasks/overdue devuelve solo la tarea 7
[OK]    GET /tasks/unassigned devuelve las tareas 4 y 6
[OK]    GET /projects/1/summary
[OK]    GET /projects/2/summary
[OK]    GET /projects/3/summary
[OK]    GET /projects/99/summary responde 404
[OK]    GET /projects/1/summary sin token responde 401
[OK]    PATCH /tasks/4/assignee asigna a luis
[OK]    GET /tasks/4 conserva el responsable nuevo
[OK]    PATCH /tasks/4/status a DONE ahora responde 200
[OK]    PATCH /tasks/2/assignee (DONE) responde 422
[OK]    PATCH /tasks/99/assignee responde 404
[OK]    PATCH /tasks/6/assignee con {} responde 400 y nombra assigneeId
[OK]    PATCH /tasks/6/assignee con 0 responde 400
[OK]    PATCH /tasks/6/assignee sin token responde 401
App detenida (PID 17548).
[OK]    App apagada: el puerto 8080 ya no responde
RESULTADO: 16/16 OK
```

## 6. Créditos de la semana

| Qué | AI credits |
|---|---|
| Usados en diciembre según github.com (incluye semanas anteriores si usaste Copilot antes) | `456.05 credits` |
| Implementación con la skill (`AI Credits` del PF-2) | `PF-2: 0.86; PF-2 (intento 2): 1.1; Total: 1.96` |
| Revisión del `revisor` (`AI Credits` del PF-3) | `PF-3: 0.41` |
| Correcciones del PF-4 y del PF-6, si hubo (`AI Credits`) | `PF-4: 0.92; PF-6: 0.53; PF-6 (intento 2, no había guardado el archivo y copilot no lo encontraba): 0.3; Total: 1.75` |
