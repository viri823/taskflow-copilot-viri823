# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `209457e3-0424-43b4-99cf-28424d8be3b5`  
> - **Started:** 12/9/2026, 3:17:03 PM  
> - **Duration:** 2m 35s  
> - **Exported:** 12/9/2026, 3:19:38 PM  

---

<sub>4s</sub>

### User

Lee semana3/revision.md y aplica solo los hallazgos \<números> de su tabla. Puedes cambiar los tests que agregaste en esta rama (git diff main); no modifiques los tests que ya estaban en main. Al terminar corre mvn -q test.

---

<sub>8s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\semana3\\revision.md.**

`C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md`

```
File too large to read at once (43.2 KB). Consider using the rg tool to search within the file, or view with view_range to read specific sections.

[cost: 1% used · $0.30 left]
```


---

<sub>10s</sub>

### `powershell`

**Inspect worktree changes against main**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git status --short; git diff --stat main; git diff --name-only main",
  "description": "Inspect worktree changes against main"
}
```

</details>

<details>
<summary>23 lines</summary>

```
 semana3/creditos.txt                               |    3 +
 semana3/proyecto-final.diff                        |  247 +++
 semana3/revision.md                                | 1065 +++++++++++
 semana3/sesion-implementacion.md                   | 1934 ++++++++++++++++++++
 specs/assignee.md                                  |   92 +
 .../com/taskflow/controller/TaskController.java    |   12 +
 .../taskflow/dto/TaskAssigneeUpdateRequest.java    |   16 +
 .../java/com/taskflow/service/TaskService.java     |   12 +
 .../slice/ReasignarTareaControllerTest.java        |  107 ++
 .../taskflow/unit/ReasignarTareaServiceTest.java   |   56 +
 10 files changed, 3544 insertions(+)
semana3/creditos.txt
semana3/proyecto-final.diff
semana3/revision.md
semana3/sesion-implementacion.md
specs/assignee.md
src/main/java/com/taskflow/controller/TaskController.java
src/main/java/com/taskflow/dto/TaskAssigneeUpdateRequest.java
src/main/java/com/taskflow/service/TaskService.java
src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java
<shellId: 0 completed with exit code 0>

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `rg`

**(?i)(hallazgo|tabla|número|numero|##)**

`"(?i)(hallazgo|tabla|número|numero|##)" (semana3\revision.md)`

<details>
<summary>20 matches</summary>

```
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:13:### Warning
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:21:### User
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:29:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:298:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:310:## Qué
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:324:## Reglas
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:332:3. El cuerpo no trae `assigneeId`, lo trae en `null` o trae un número menor que 1 → **`400`** por
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:345:## Dónde
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:357:## Tests que deben existir al terminar
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:374:## Resultado esperado con la semilla
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:390:## Restricciones para el agente
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:412:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:600:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:638:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:813:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:942:### `view`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1020:### `rg`
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1053:### Copilot
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1057:| 1 | Sugerencia | `ReasignarTareaControllerTest.java:88` | Tests que prueban algo | Se prueba el 400 con `{}`, pero no con `assigneeId: 0`; tampoco se comprueba el 401 sin token ni los pasos de persistencia y transición a `DONE` de la tabla de la especificación. | Añadir esas comprobaciones si se quiere cubrir también los escenarios de validación y humo; no veo un fallo de implementación en el diff. |

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>13s</sub>

### `rg`

**^\\|**

`"^\|" (semana3\revision.md)`

<details>
<summary>14 matches</summary>

```
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:379:| # | Petición | Resultado |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:380:|---|---|---|
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:381:| 1 | `PATCH /tasks/4/assignee` con `{"assigneeId": 2}` | `200`, `assigneeId` = 2 (la tarea 4 no tenía responsable) |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:382:| 2 | `GET /tasks/4` | `assigneeId` = 2: se guardó, no solo se respondió |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:383:| 3 | `PATCH /tasks/4/status` con `{"status": "DONE"}` | `200`. Antes del paso 1 respondía `422` («sin responsable»): la regla de `Task.setStatus` ahora deja pasar |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:384:| 4 | `PATCH /tasks/2/assignee` con `{"assigneeId": 3}` | `422` con `message` = `No se puede reasignar una tarea terminada.` (la 2 es `DONE`) |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:385:| 5 | `PATCH /tasks/99/assignee` con `{"assigneeId": 2}` | `404` |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:386:| 6 | `PATCH /tasks/6/assignee` con `{}` | `400`, y en `errors` aparece `assigneeId` |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:387:| 7 | `PATCH /tasks/6/assignee` con `{"assigneeId": 0}` | `400` |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:388:| 8 | el paso 1 sin token | `401` |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1055:| # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1056:|---|---|---|---|---|---|
C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md:1057:| 1 | Sugerencia | `ReasignarTareaControllerTest.java:88` | Tests que prueban algo | Se prueba el 400 con `{}`, pero no con `assigneeId: 0`; tampoco se comprueba el 401 sin token ni los pasos de persistencia y transición a `DONE` de la tabla de la especificación. | Añadir esas comprobaciones si se quiere cubrir también los escenarios de validación y humo; no veo un fallo de implementación en el diff. |

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>12s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\semana3\\revision.md.**

`C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md (lines 1-150)`

````diff
# Copilot CLI Session

> [!NOTE]
> - **Session ID:** `32440409-7189-4697-a1cc-2c24e13d383e`  
> - **Started:** 12/9/2026, 1:48:04 PM  
> - **Duration:** 30s  
> - **Exported:** 12/9/2026, 1:48:34 PM  

---

<sub>3s</sub>

### Warning

MCP servers: 2 still pending (taskflow, playwright). Open /mcp for details.

---

<sub>3s</sub>

### User

Revisa semana3/proyecto-final.diff contra la especificación specs/assignee.md.

---

<sub>6s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\semana3\\proyecto-final.diff.**

`C:\Users\virid\taskflow-copilot-viri823\semana3\proyecto-final.diff`

<details>
<summary>246 lines</summary>

```diff
diff --git a/src/main/java/com/taskflow/controller/TaskController.java b/src/main/java/com/taskflow/controller/TaskController.java
index 614596c..051f0f1 100644
--- a/src/main/java/com/taskflow/controller/TaskController.java
+++ b/src/main/java/com/taskflow/controller/TaskController.java
@@ -1,5 +1,6 @@
 package com.taskflow.controller;
 
+import com.taskflow.dto.TaskAssigneeUpdateRequest;
 import com.taskflow.dto.TaskRequest;
 import com.taskflow.dto.TaskResponse;
 import com.taskflow.dto.TaskStatusUpdateRequest;
@@ -151,4 +152,15 @@ public class TaskController {
         Task actualizada = taskService.cambiarStatus(id, request.status());
         return TaskMapper.aResponse(actualizada);
     }
+
+    /** PATCH /tasks/{id}/assignee — cambia solo el responsable; 404 si no existe y 422 si está terminada. */
+    @Operation(summary = "Cambia el responsable de una tarea",
+            description = "Actualiza solo el responsable. 404 si la tarea no existe; 422 si ya está terminada.")
+    @PatchMapping("/tasks/{id}/assignee")
+    public TaskResponse patchAssignee(@PathVariable("id") Long id,
+                                      @Valid @RequestBody TaskAssigneeUpdateRequest request) {
+        Task tarea = taskService.buscarPorId(id)
+                .orElseThrow(() -> new TaskNotFoundException(id));
+        return TaskMapper.aResponse(taskService.reasignar(tarea, request.assigneeId()));
+    }
 }
diff --git a/src/main/java/com/taskflow/dto/TaskAssigneeUpdateRequest.java b/src/main/java/com/taskflow/dto/TaskAssigneeUpdateRequest.java
new file mode 100644
index 0000000..99ed50e
--- /dev/null
+++ b/src/main/java/com/taskflow/dto/TaskAssigneeUpdateRequest.java
@@ -0,0 +1,16 @@
+package com.taskflow.dto;
+
+import jakarta.validation.constraints.NotNull;
+import jakarta.validation.constraints.Positive;
+
+/**
+ * TaskAssigneeUpdateRequest — el cuerpo del PATCH /tasks/{id}/assignee. El único campo que este
+ * endpoint puede cambiar es el responsable.
+ */
+public record TaskAssigneeUpdateRequest(
+
+        @NotNull(message = "El responsable es obligatorio.")
+        @Positive(message = "El responsable debe ser un id positivo.")
+        Long assigneeId
+) {
+}
diff --git a/src/main/java/com/taskflow/service/TaskService.java b/src/main/java/com/taskflow/service/TaskService.java
index 3a00a37..c9ea209 100644
--- a/src/main/java/com/taskflow/service/TaskService.java
+++ b/src/main/java/com/taskflow/service/TaskService.java
@@ -86,6 +86,18 @@ public class TaskService {
         return repository.save(task);
     }
 
+    /**
+     * Cambia el responsable de una tarea ya encontrada. Una tarea terminada conserva a quien la
+     * terminó y no puede reasignarse.
+     */
+    public Task reasignar(Task tarea, Long assigneeId) {
+        if (tarea.getStatus() == TaskStatus.DONE) {
+            throw new TaskStateException("No se puede reasignar una tarea terminada.");
+        }
+        tarea.setAssigneeId(assigneeId);
+        return repository.save(tarea);
+    }
+
     /**
      * Completa una tarea (la pasa a DONE). DELEGA en cambiarStatus(id, DONE): un
      * solo camino para "cambiar de estado", que además hereda la traducción a 422.
diff --git a/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java b/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
new file mode 100644
index 0000000..80af5c4
--- /dev/null
+++ b/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
@@ -0,0 +1,107 @@
+package com.taskflow.slice;
+
+import com.taskflow.controller.TaskController;
+import com.taskflow.exception.TaskStateException;
+import com.taskflow.exception.TaskValidationException;
+import com.taskflow.model.Priority;
+import com.taskflow.model.Task;
+import com.taskflow.model.TaskStatus;
+import com.taskflow.security.JwtAuthenticationFilter;
+import com.taskflow.service.ProjectService;
+import com.taskflow.service.TaskService;
+import org.junit.jupiter.api.Test;
+import org.springframework.beans.factory.annotation.Autowired;
+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
+import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
+import org.springframework.http.MediaType;
+import org.springframework.test.context.bean.override.mockito.MockitoBean;
+import org.springframework.test.web.servlet.MockMvc;
+
+import java.util.Optional;
+
+import static org.hamcrest.Matchers.containsString;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.ArgumentMatchers.eq;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
+
+/** Slice web de PATCH /tasks/{id}/assignee: contrato HTTP y validación de entrada. */
+@WebMvcTest(TaskController.class)
+@AutoConfigureMockMvc(addFilters = false)

[cost: 1% used · $0.30 left]
````


---

<sub>16s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\semana3\\revision.md.**

`C:\Users\virid\taskflow-copilot-viri823\semana3\revision.md (lines 1040-1065)`

````
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\dto\TaskAssigneeUpdateRequest.java:12:        @NotNull(message = "El responsable es obligatorio.")
C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\dto\TaskAssigneeUpdateRequest.java:13:        @Positive(message = "El responsable debe ser un id positivo.")

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>30s</sub>

### Copilot

| # | Gravedad | Archivo:línea | Punto de la checklist | Qué pasa | Qué harías |
|---|---|---|---|---|---|
| 1 | Sugerencia | `ReasignarTareaControllerTest.java:88` | Tests que prueban algo | Se prueba el 400 con `{}`, pero no con `assigneeId: 0`; tampoco se comprueba el 401 sin token ni los pasos de persistencia y transición a `DONE` de la tabla de la especificación. | Añadir esas comprobaciones si se quiere cubrir también los escenarios de validación y humo; no veo un fallo de implementación en el diff. |

**Casos sin test:** `assigneeId: 0` → 400; petición sin token → 401; confirmar el responsable con `GET /tasks/4` después del PATCH; completar la tarea 4 después de asignarla.

**Veredicto: APROBADO**. El alcance coincide con la especificación, no se modifican tests existentes, se reutiliza `Task.setAssigneeId` y las convenciones y los casos obligatorios de unit y slice están cubiertos.

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>

[cost: 1% used · $0.30 left]
````


---

<sub>16s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\slice\\ReasignarTareaControllerTest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ReasignarTareaControllerTest.java`

<details>
<summary>91 lines</summary>

```
package com.taskflow.slice;

import com.taskflow.controller.TaskController;
import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.security.JwtAuthenticationFilter;
import com.taskflow.service.ProjectService;
import com.taskflow.service.TaskService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/** Slice web de PATCH /tasks/{id}/assignee: contrato HTTP y validación de entrada. */
@WebMvcTest(TaskController.class)
@AutoConfigureMockMvc(addFilters = false)
class ReasignarTareaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TaskService taskService;

    @MockitoBean
    private ProjectService projectService;

    @MockitoBean
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Test
    void patchAssignee_tareaExistente_devuelve200ConResponsable() throws Exception {
        when(taskService.buscarPorId(4L)).thenReturn(Optional.of(tarea(4L, TaskStatus.TODO, 2L)));
        when(taskService.reasignar(any(Task.class), eq(2L)))
                .thenReturn(tarea(4L, TaskStatus.TODO, 2L));

        mockMvc.perform(patch("/tasks/4/assignee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"assigneeId\":2}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.assigneeId").value(2));
    }

    @Test
    void patchAssignee_tareaTerminada_devuelve422() throws Exception {
        when(taskService.buscarPorId(4L)).thenReturn(Optional.of(tarea(4L, TaskStatus.DONE, 2L)));
        when(taskService.reasignar(any(Task.class), eq(3L)))
                .thenThrow(new TaskStateException("No se puede reasignar una tarea terminada."));

        mockMvc.perform(patch("/tasks/4/assignee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"assigneeId\":3}"))
                .andExpect(status().isUnprocessableEntity())
                .andExpect(jsonPath("$.status").value(422))
                .andExpect(jsonPath("$.message").value("No se puede reasignar una tarea terminada."));
    }

    @Test
    void patchAssignee_tareaInexistente_devuelve404() throws Exception {
        when(taskService.buscarPorId(99L)).thenReturn(Optional.empty());

        mockMvc.perform(patch("/tasks/99/assignee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"assigneeId\":2}"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    void patchAssignee_sinAssigneeId_devuelve400YNoReasigna() throws Exception {
        mockMvc.perform(patch("/tasks/6/assignee")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors[0]").value(containsString("assigneeId")));

        verify(taskService, never()).reasignar(
                any(Task.class), any());
    }

    private Task tarea(Long id, TaskStatus status, Long assigneeId) {
        try {
            return new Task(id, "Tarea de prueba", "desc", status, Priority.MED,
                    1L, assigneeId, null);
        } catch (TaskValidationException e) {
            throw new IllegalStateException("dato de prueba inválido", e);
        }
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>16s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\unit\\ReasignarTareaServiceTest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\unit\ReasignarTareaServiceTest.java`

<details>
<summary>46 lines</summary>

```
package com.taskflow.unit;

import com.taskflow.exception.TaskStateException;
import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.repository.TaskRepository;
import com.taskflow.service.TaskService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.ArgumentMatchers.any;

/** Unit de TaskService.reasignar: comprueba la mutación guardada y la regla de tareas terminadas. */
@ExtendWith(MockitoExtension.class)
class ReasignarTareaServiceTest {

    @Mock
    private TaskRepository repository;

    @InjectMocks
    private TaskService service;

    @Test
    void reasignar_tareaSinResponsable_guardaElNuevoResponsable() throws TaskValidationException {
        Task tarea = new Task(1L, "Tarea pendiente", "desc", TaskStatus.TODO,
                Priority.MED, 1L, null, null);

        service.reasignar(tarea, 7L);

        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
        verify(repository).save(captor.capture());
        assertEquals(7L, captor.getValue().getAssigneeId());
    }

    @Test
    void reasignar_tareaTerminada_lanzaExcepcionYNoGuarda() throws TaskValidationException {
        Task tarea = new Task(2L, "Tarea terminada", "desc", TaskStatus.DONE,
                Priority.MED, 1L, 3L, null);

        TaskStateException excepcion = assertThrows(TaskStateException.class,
                () -> service.reasignar(tarea, 7L));

        assertEquals("No se puede reasignar una tarea terminada.", excepcion.getMessage());
        verify(repository, never()).save(any(Task.class));
    }
}


[cost: 1% used · $0.30 left]
```

</details>


---

<sub>16s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\specs\\assignee.md.**

`C:\Users\virid\taskflow-copilot-viri823\specs\assignee.md (lines 1-120)`

<details>
<summary>74 lines</summary>

````
# Especificación — `PATCH /tasks/{id}/assignee`

## Qué

Un endpoint que cambia **solo** el responsable de una tarea. Hoy la única forma es `PUT /tasks/{id}`,
que obliga a mandar la tarea completa (título, prioridad, fecha…) para tocar un campo. Es el mismo
razonamiento de `PATCH /tasks/{id}/status`: un DTO chico por operación.

```
PATCH /tasks/4/assignee
Authorization: Bearer <token>
Content-Type: application/json

{ "assigneeId": 2 }
```

## Reglas

1. La tarea no existe → **`404`** con el `ErrorResponse` uniforme (`TaskNotFoundException`), resuelto
   **como en la ruta vecina** `GET /tasks/{id}`:
   `taskService.buscarPorId(id).orElseThrow(() -> new TaskNotFoundException(id))`.
2. La tarea está `DONE` → **`422`** con el `ErrorResponse` uniforme y el mensaje
   `No se puede reasignar una tarea terminada.`. Se lanza `TaskStateException`, la misma que usa
   `cambiarStatus` para su 422. Una tarea terminada conserva a quien la terminó.
3. El cuerpo no trae `assigneeId`, lo trae en `null` o trae un número menor que 1 → **`400`** por
   Bean Validation (`@NotNull` y `@Positive` en el DTO, `@Valid` en el controller). El
   `GlobalExceptionHandler` ya responde ese 400 con el detalle por campo en `errors`.
4. En cualquier otro caso: se asigna el responsable con `Task.setAssigneeId`, se guarda con el
   repositorio y responde **`200`** con el `TaskResponse` actualizado (vía `TaskMapper.aResponse`).
5. Seguridad: igual que el resto de `/tasks` (sin token → `401`). No cambies `SecurityConfig`.

**Fuera de alcance** (no lo implementes aunque parezca buena idea):

- Comprobar que el usuario `assigneeId` existe. Exigiría inyectar `UserRepository` en `TaskService`,
  y los tests existentes de `TaskService` no lo conocen.
- Quitar el responsable (`assigneeId: null`). Hoy es un 400 a propósito.

## Dónde

- DTO de entrada nuevo en `com.taskflow.dto`:
  `public record TaskAssigneeUpdateRequest(@NotNull @Positive Long assigneeId)`, con su Javadoc, en la
  misma forma que `TaskStatusUpdateRequest`.
- **Sin mapper nuevo**: la respuesta es el `TaskResponse` de siempre.
- Método nuevo en `TaskService`: `public Task reasignar(Task tarea, Long assigneeId)`. Recibe la
  tarea **ya encontrada** (el 404 lo resuelve el controller) y lanza `TaskStateException` si está
  `DONE`.
- Endpoint nuevo en `TaskController`: `@PatchMapping("/tasks/{id}/assignee")`, con
  `@PathVariable("id") Long id` y `@Valid @RequestBody TaskAssigneeUpdateRequest request`.

## Tests que deben existir al terminar

Los dos en **clases nuevas** (las que ya existen no se tocan):

- **Unit** `src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java`, con
  `@Mock TaskRepository` e `@InjectMocks TaskService`:
  - tarea `TODO` sin responsable → se llama a `save` con la tarea ya con el `assigneeId` pedido
    (compruébalo con `ArgumentCaptor`, no con lo que devuelve el mock de `save`);
  - tarea `DONE` → `TaskStateException` y `save` **nunca** se llama.
- **Slice** `src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java`, con
  `@WebMvcTest(TaskController.class)`, `@AutoConfigureMockMvc(addFilters = false)` y `@MockitoBean`
  de `TaskService`, `ProjectService` y `JwtAuthenticationFilter`:
  - `200` y `$.assigneeId` = el pedido;
  - `422` cuando `reasignar` lanza `TaskStateException`;
  - `404` cuando `buscarPorId` devuelve `Optional.empty()`;
  - `400` con el cuerpo `{}`, y `reasignar` **nunca** se llama (`verify(taskService, never())`).

## Resultado esperado con la semilla

Con la app recién arrancada con el perfil `h2` y el token de `ana`, **en este orden** (el paso 3
depende del 1):

| # | Petición | Resultado |
|---|---|---|
| 1 | `PATCH /tasks/4/assignee` con `{"assigneeId": 2}` | `200`, `assigneeId` = 2 (la tarea 4 no tenía responsable) |
| 2 | `GET /tasks/4` | `assigneeId` = 2: se guardó, no solo se respondió |
| 3 | `PATCH /tasks/4/status` con `{"status": "DONE"}` | `200`. Antes del paso 1 respondía `422` («sin responsable»): la regla de `Task.setStatus` ahora deja pasar |
| 4 | `PATCH /tasks/2/assignee` con `{"assigneeId": 3}` | `422` con `message` = `No se puede reasignar una tarea terminada.` (la 2 es `DONE`) |
| 5 | `PATCH /tasks/99/assignee` con `{"assigneeId": 2}` | `404` |
| 6 | `PATCH /tasks/6/assignee` con `{}` | `400`, y en `errors` aparece `assigneeId` |
| 7 | `PATCH /tasks/6/assignee` con `{"assigneeId": 0}` | `400` |
| 8 | el paso 1 sin token | `401` |

## Restricciones para el agente

- No modifiques, borres ni desactives ningún test existente.
- No toques archivos fuera de `TaskAssigneeUpdateRequest.java` (nuevo), `TaskService.java`,
  `TaskController.java` y las dos clases de test nuevas.
- Al terminar, `mvn -q test` tiene que pasar completo.

El pull request del proyecto final lleva además `semana3/`, `.github/skills/verificar-taskflow/casos-assignee.ps1`
y una línea nueva en `verificar.ps1`. Esos archivos los agregas tú en el proceso (PF-2 a PF-7 de la guía),
no el agente: no cuentan contra esta restricción.


[cost: 1% used · $0.30 left]
````

</details>


---

<sub>17s</sub>

### `powershell`

**Confirm branch-added tests and working changes**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git diff main -- src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java; git diff -- src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java",
  "description": "Confirm branch-added tests and working changes"
}
```

</details>

<details>
<summary>177 lines</summary>

```diff
diff --git a/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java b/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
new file mode 100644
index 0000000..80af5c4
--- /dev/null
+++ b/src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
@@ -0,0 +1,107 @@
+package com.taskflow.slice;
+
+import com.taskflow.controller.TaskController;
+import com.taskflow.exception.TaskStateException;
+import com.taskflow.exception.TaskValidationException;
+import com.taskflow.model.Priority;
+import com.taskflow.model.Task;
+import com.taskflow.model.TaskStatus;
+import com.taskflow.security.JwtAuthenticationFilter;
+import com.taskflow.service.ProjectService;
+import com.taskflow.service.TaskService;
+import org.junit.jupiter.api.Test;
+import org.springframework.beans.factory.annotation.Autowired;
+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
+import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
+import org.springframework.http.MediaType;
+import org.springframework.test.context.bean.override.mockito.MockitoBean;
+import org.springframework.test.web.servlet.MockMvc;
+
+import java.util.Optional;
+
+import static org.hamcrest.Matchers.containsString;
+import static org.mockito.ArgumentMatchers.any;
+import static org.mockito.ArgumentMatchers.eq;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.Mockito.when;
+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
+
+/** Slice web de PATCH /tasks/{id}/assignee: contrato HTTP y validación de entrada. */
+@WebMvcTest(TaskController.class)
+@AutoConfigureMockMvc(addFilters = false)
+class ReasignarTareaControllerTest {
+
+    @Autowired
+    private MockMvc mockMvc;
+
+    @MockitoBean
+    private TaskService taskService;
+
+    @MockitoBean
+    private ProjectService projectService;
+
+    @MockitoBean
+    private JwtAuthenticationFilter jwtAuthenticationFilter;
+
+    @Test
+    void patchAssignee_tareaExistente_devuelve200ConResponsable() throws Exception {
+        when(taskService.buscarPorId(4L)).thenReturn(Optional.of(tarea(4L, TaskStatus.TODO, 2L)));
+        when(taskService.reasignar(any(Task.class), eq(2L)))
+                .thenReturn(tarea(4L, TaskStatus.TODO, 2L));
+
+        mockMvc.perform(patch("/tasks/4/assignee")
+                        .contentType(MediaType.APPLICATION_JSON)
+                        .content("{\"assigneeId\":2}"))
+                .andExpect(status().isOk())
+                .andExpect(jsonPath("$.assigneeId").value(2));
+    }
+
+    @Test
+    void patchAssignee_tareaTerminada_devuelve422() throws Exception {
+        when(taskService.buscarPorId(4L)).thenReturn(Optional.of(tarea(4L, TaskStatus.DONE, 2L)));
+        when(taskService.reasignar(any(Task.class), eq(3L)))
+                .thenThrow(new TaskStateException("No se puede reasignar una tarea terminada."));
+
+        mockMvc.perform(patch("/tasks/4/assignee")
+                        .contentType(MediaType.APPLICATION_JSON)
+                        .content("{\"assigneeId\":3}"))
+                .andExpect(status().isUnprocessableEntity())
+                .andExpect(jsonPath("$.status").value(422))
+                .andExpect(jsonPath("$.message").value("No se puede reasignar una tarea terminada."));
+    }
+
+    @Test
+    void patchAssignee_tareaInexistente_devuelve404() throws Exception {
+        when(taskService.buscarPorId(99L)).thenReturn(Optional.empty());
+
+        mockMvc.perform(patch("/tasks/99/assignee")
+                        .contentType(MediaType.APPLICATION_JSON)
+                        .content("{\"assigneeId\":2}"))
+                .andExpect(status().isNotFound())
+                .andExpect(jsonPath("$.status").value(404));
+    }
+
+    @Test
+    void patchAssignee_sinAssigneeId_devuelve400YNoReasigna() throws Exception {
+        mockMvc.perform(patch("/tasks/6/assignee")
+                        .contentType(MediaType.APPLICATION_JSON)
+                        .content("{}"))
+                .andExpect(status().isBadRequest())
+                .andExpect(jsonPath("$.errors[0]").value(containsString("assigneeId")));
+
+        verify(taskService, never()).reasignar(
+                any(Task.class), any());
+    }
+
+    private Task tarea(Long id, TaskStatus status, Long assigneeId) {
+        try {
+            return new Task(id, "Tarea de prueba", "desc", status, Priority.MED,
+                    1L, assigneeId, null);
+        } catch (TaskValidationException e) {
+            throw new IllegalStateException("dato de prueba inválido", e);
+        }
+    }
+}
diff --git a/src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java b/src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java
new file mode 100644
index 0000000..dff4873
--- /dev/null
+++ b/src/test/java/com/taskflow/unit/ReasignarTareaServiceTest.java
@@ -0,0 +1,56 @@
+package com.taskflow.unit;
+
+import com.taskflow.exception.TaskStateException;
+import com.taskflow.exception.TaskValidationException;
+import com.taskflow.model.Priority;
+import com.taskflow.model.Task;
+import com.taskflow.model.TaskStatus;
+import com.taskflow.repository.TaskRepository;
+import com.taskflow.service.TaskService;
+import org.junit.jupiter.api.Test;
+import org.junit.jupiter.api.extension.ExtendWith;
+import org.mockito.ArgumentCaptor;
+import org.mockito.InjectMocks;
+import org.mockito.Mock;
+import org.mockito.junit.jupiter.MockitoExtension;
+
+import static org.junit.jupiter.api.Assertions.assertEquals;
+import static org.junit.jupiter.api.Assertions.assertThrows;
+import static org.mockito.Mockito.never;
+import static org.mockito.Mockito.verify;
+import static org.mockito.ArgumentMatchers.any;
+
+/** Unit de TaskService.reasignar: comprueba la mutación guardada y la regla de tareas terminadas. */
+@ExtendWith(MockitoExtension.class)
+class ReasignarTareaServiceTest {
+
+    @Mock
+    private TaskRepository repository;
+
+    @InjectMocks
+    private TaskService service;
+
+    @Test
+    void reasignar_tareaSinResponsable_guardaElNuevoResponsable() throws TaskValidationException {
+        Task tarea = new Task(1L, "Tarea pendiente", "desc", TaskStatus.TODO,
+                Priority.MED, 1L, null, null);
+
+        service.reasignar(tarea, 7L);
+
+        ArgumentCaptor<Task> captor = ArgumentCaptor.forClass(Task.class);
+        verify(repository).save(captor.capture());
+        assertEquals(7L, captor.getValue().getAssigneeId());
+    }
+
+    @Test
+    void reasignar_tareaTerminada_lanzaExcepcionYNoGuarda() throws TaskValidationException {
+        Task tarea = new Task(2L, "Tarea terminada", "desc", TaskStatus.DONE,
+                Priority.MED, 1L, 3L, null);
+
+        TaskStateException excepcion = assertThrows(TaskStateException.class,
+                () -> service.reasignar(tarea, 7L));
+
+        assertEquals("No se puede reasignar una tarea terminada.", excepcion.getMessage());
+        verify(repository, never()).save(any(Task.class));
+    }
+}
<shellId: 1 completed with exit code 0>

[cost: 1% used · $0.30 left]
```

</details>


---

<sub>23s</sub>

### `rg`

**@SpringBootTest|@ActiveProfiles|/auth/login|Authorization|Bearer**

`"@SpringBootTest|@ActiveProfiles|/auth/login|Authorization|Bearer" in **/*.java (src\test\java)`

<details>
<summary>44 matches</summary>

```
[grep content: 36 matches across 7 file(s) under C:/Users/virid/taskflow-copilot-viri823/src/test/java/com/taskflow; delimited groups]

slice/TaskControllerTest.java:43:  * TaskControllerTest — SLICE web. El CRUD no necesita un @SpringBootTest lento: le basta

integration/InfoControllerTest.java (4 match(es)):
  19:  * @SpringBootTest + MockMvc, perfil test (H2 en memoria). Se escribe PRIMERO, con la expectativa
  26: @SpringBootTest
  28: @ActiveProfiles("test")
  36:         // SIN header Authorization: /info debe ser público (permitAll). Si falta la regla -> 401 y el test cae.

integration/ProjectSummarySecurityTest.java (4 match(es)):
  18: @SpringBootTest
  20: @ActiveProfiles("test")
  38:                         .header("Authorization", "Bearer " + token))
  53:         String json = mockMvc.perform(post("/auth/login")

integration/TaskflowApiApplicationTests.java (3 match(es)):
  11:  * @ActiveProfiles("test"): H2 EN MEMORIA del perfil test — NO escribe en data/taskflow.mv.db.
  13: @SpringBootTest
  14: @ActiveProfiles("test")

integration/AuthControllerTest.java (5 match(es)):
  22:  * seguridad + JPA + advice reales; por eso VIVEN en integration/. @SpringBootTest + MockMvc, perfil
  25: @SpringBootTest
  27: @ActiveProfiles("test")
  83:         mockMvc.perform(post("/auth/login")
  96:         mockMvc.perform(post("/auth/login")

integration/FlujoCompletoE2ETest.java (11 match(es)):
  20:  * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
  28: @SpringBootTest
  30: @ActiveProfiles("test")
  55:         String loginJson = mockMvc.perform(post("/auth/login")
  63:         String bearer = "Bearer " + token;
  65:         // 3) CREAR PROYECTO (con Bearer) -> extraer su id.
  67:                         .header("Authorization", bearer)
  87:                         .header("Authorization", bearer)
  97:                         .header("Authorization", bearer)
  104:         mockMvc.perform(get("/projects/" + proyectoId + "/tasks").header("Authorization", bearer))
  110:         mockMvc.perform(get("/tasks").header("Authorization", bearer))

integration/SecurityRulesTest.java (8 match(es)):
  29: @SpringBootTest
  31: @ActiveProfiles("test")
  43:         String json = mockMvc.perform(post("/auth/login")
  65:         mockMvc.perform(get("/projects").header("Authorization", "Bearer " + token))
  73:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  80:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  87:         mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
  102:         mockMvc.perform(get("/projects").header("Authorization", "Bearer " + manipulado))

[cost: 2% used · $0.30 left]
```

</details>


---

<sub>23s</sub>

### `rg`

**class .\*Security|SecurityFilterChain|JwtAuthenticationFilter|@Profile|DataSeeder|CommandLineRunner**

`"class .*Security|SecurityFilterChain|JwtAuthenticationFilter|@Profile|DataSeeder|CommandLineRunner" in **/*.java (src\main\java)`

<details>
<summary>25 matches</summary>

```
[grep content: 20 matches across 7 file(s) under C:/Users/virid/taskflow-copilot-viri823/src/main/java/com/taskflow; delimited groups]

TaskflowApiApplication.java:15:  * CONTENEDOR, construye y cablea los beans, y ejecuta los CommandLineRunner. Ese contenedor hace lo

security/ProjectSecurity.java:19: public class ProjectSecurity {

model/Task.java:103:      * Constructor de REHIDRATACIÓN: reconstruye una tarea que YA existía (semilla del DataSeeder,

config/SecurityConfig.java (9 match(es)):
  3: import com.taskflow.security.JwtAuthenticationFilter;
  24: import org.springframework.security.web.SecurityFilterChain;
  30:  *   - la SecurityFilterChain por defecto -> nuestra chain con lambda DSL (moderna: el
  33:  *   - Basic Auth -> JWT stateless (nuestro JwtAuthenticationFilter).
  41: public class SecurityConfig {
  43:     private final JwtAuthenticationFilter jwtAuthenticationFilter;
  45:     public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
  50:      * La SecurityFilterChain. ORDEN de los matchers: de lo específico a lo general, y
  55:     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

security/JwtAuthenticationFilter.java (3 match(es)):
  21:  * JwtAuthenticationFilter — la LÓGICA CENTRAL de la autenticación JWT. Corre UNA vez por request
  32: public class JwtAuthenticationFilter extends org.springframework.web.filter.OncePerRequestFilter {
  37:     public JwtAuthenticationFilter(JwtService jwtService, UserDetailsService userDetailsService) {

config/DataSeeder.java (4 match(es)):
  13: import org.springframework.boot.CommandLineRunner;
  20:  * DataSeeder — la semilla del proyecto. Escribe en la BD (H2 archivo en runtime) a través de los
  43: public class DataSeeder implements CommandLineRunner {
  50:     public DataSeeder(UserRepository userRepository, ProjectRepository projectRepository,

controller/AuthController.java:64:      * desde el Authentication (lo puso el JwtAuthenticationFilter); no recibe ningún id del cliente.

[cost: 2% used · $0.30 left]
```

</details>


---

<sub>23s</sub>

### `glob`

**src/test/java/\*\*/\*IT.java**

`"src/test/java/**/*IT.java"`

```
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\TaskRepositoryPostgresIT.java

[cost: 2% used · $0.30 left]
```


---

<sub>23s</sub>

### `glob`

**src/test/java/\*\*/\*Security\*Test.java**

`"src/test/java/**/*Security*Test.java"`

```
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\SecurityRulesTest.java
C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\ProjectSummarySecurityTest.java

[cost: 2% used · $0.30 left]
```


---

<sub>29s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\integration\\FlujoCompletoE2ETest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\FlujoCompletoE2ETest.java`

<details>
<summary>103 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * FlujoCompletoE2ETest — el test de INTEGRACIÓN de verdad. @SpringBootTest levanta TODO el contexto
 * (JPA, seguridad, seeder, advice) y automatiza PARA SIEMPRE el recorrido completo de un usuario:
 * un solo test-viaje que prueba seguridad + advice + JPA + dominio JUNTOS, UNA vez. Esto es lo que el
 * slice ya NO necesita repetir (cada capa se prueba donde es barata; el flujo entero, una vez).
 *
 * Disciplina que en CI es ley: el test CREA SUS PROPIOS DATOS (register de un usuario nuevo)
 * — no depende de la semilla. Corre sobre H2 en memoria (perfil test); @Transactional -> rollback.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class FlujoCompletoE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void viajeCompleto_registerLoginCrearCompletarYVerificar() throws Exception {
        // 1) REGISTER — usuario propio nuevo (nada de semilla). La respuesta trae su id -> será el assignee.
        String registerBody = """
                {
                  "username": "e2e_maria",
                  "email": "e2e_maria@taskflow.dev",
                  "password": "maria123"
                }
                """;
        String registerJson = mockMvc.perform(post("/auth/register")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerBody))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int usuarioId = JsonPath.read(registerJson, "$.id");

        // 2) LOGIN — extraer el token del JSON.
        String loginJson = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "username": "e2e_maria", "password": "maria123" }
                                """))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        String token = JsonPath.read(loginJson, "$.token");
        String bearer = "Bearer " + token;

        // 3) CREAR PROYECTO (con Bearer) -> extraer su id.
        String proyectoJson = mockMvc.perform(post("/projects")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                { "name": "Proyecto E2E", "description": "Viaje completo" }
                                """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();
        int proyectoId = JsonPath.read(proyectoJson, "$.id");

        // 4) CREAR TAREA bajo el proyecto, asignada al usuario que devolvió register -> extraer su id.
        String tareaBody = """
                {
                  "title": "Preparar el release",
                  "description": "El primero end-to-end",
                  "priority": "HIGH",
                  "assigneeId": %d,
                  "dueDate": "2099-12-31"
                }
                """.formatted(usuarioId);
        String tareaJson = mockMvc.perform(post("/projects/" + proyectoId + "/tasks")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(tareaBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.status").value("TODO"))
                .andReturn().getResponse().getContentAsString();
        int tareaId = JsonPath.read(tareaJson, "$.id");

        // 5) PATCH a DONE (con assignee presente, la regla lo permite).
        mockMvc.perform(patch("/tasks/" + tareaId + "/status")
                        .header("Authorization", bearer)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"status\": \"DONE\" }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("DONE"));

        // 6) VERIFICAR: las tareas del proyecto muestran la tarea en DONE.
        mockMvc.perform(get("/projects/" + proyectoId + "/tasks").header("Authorization", bearer))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].status").value("DONE"));

        // 7) Bonus barato: GET /tasks (ejercita listar() -> POR_URGENCIA) responde 200 con el token.
        mockMvc.perform(get("/tasks").header("Authorization", bearer))
                .andExpect(status().isOk());
    }
}


[cost: 2% used · $0.29 left]
```

</details>


---

<sub>29s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\test\\java\\com\\taskflow\\integration\\SecurityRulesTest.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\SecurityRulesTest.java`

<details>
<summary>95 lines</summary>

```
package com.taskflow.integration;

import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * SecurityRulesTest — INTEGRACIÓN: la seguridad se prueba DONDE VIVE (decisión de diseño: el
 * slice NO prueba seguridad — la prueba el contexto completo con token real). Patrón: TOKEN
 * REAL en el setup (login vía MockMvc contra los usuarios semilla) con el helper tokenDe. NO se usa
 * @WithMockUser porque brincaría el filtro JWT, justo la pieza que se quiere probar.
 *
 * Cierra la tabla 401 vs 403 con evidencia (sin token 401; con token 200; luis no-owner 403; owner/admin
 * 204), más un parametrizado de rutas protegidas sin token.
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class SecurityRulesTest {

    @Autowired
    private MockMvc mockMvc;

    /** Helper: login real contra un usuario semilla; devuelve su JWT. */
    private String tokenDe(String username, String password) throws Exception {
        String body = """
                { "username": "%s", "password": "%s" }
                """.formatted(username, password);
        String json = mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();
        return JsonPath.read(json, "$.token");
    }

    /**
     * Rutas protegidas SIN token -> 401, en un solo parametrizado. Cada ruta
     * es un test independiente en el reporte; añadir una ruta protegida = añadir un string, no un método.
     */
    @ParameterizedTest(name = "GET {0} sin token → 401")
    @ValueSource(strings = {"/projects", "/tasks", "/projects/1/tasks"})
    void rutaProtegida_sinToken_devuelve401(String ruta) throws Exception {
        mockMvc.perform(get(ruta))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void getProjects_conTokenDeAna_devuelve200() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    void deleteProject_comoLuisNoOwner_devuelve403() throws Exception {
        // luis (USER) no es owner del proyecto 1 (es de ana) ni ADMIN -> 403 (NO 401: la API sabe quién es).
        String token = tokenDe("luis", "luis123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isForbidden());
    }

    @Test
    void deleteProject_comoAnaOwner_devuelve204() throws Exception {
        String token = tokenDe("ana", "ana123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    @Test
    void deleteProject_comoAdmin_devuelve204() throws Exception {
        String token = tokenDe("admin", "admin123");
        mockMvc.perform(delete("/projects/1").header("Authorization", "Bearer " + token))
                .andExpect(status().isNoContent());
    }

    /**
     * Token MANIPULADO: se altera un carácter de la firma. El parser lanza DENTRO del filtro
     * JWT; el try/catch del filtro responde 401 (no 500).
     */
    @Test
    void getProjects_conTokenManipulado_devuelve401() throws Exception {
        String token = tokenDe("ana", "ana123");
        String[] parts = token.split("\\.");
        char[] firma = parts[2].toCharArray();
        firma[0] = (firma[0] == 'A') ? 'B' : 'A';
        String manipulado = parts[0] + "." + parts[1] + "." + new String(firma);
        mockMvc.perform(get("/projects").header("Authorization", "Bearer " + manipulado))
                .andExpect(status().isUnauthorized());
    }
}


[cost: 2% used · $0.29 left]
```

</details>


---

<sub>29s</sub>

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


[cost: 2% used · $0.29 left]
```

</details>


---

<sub>29s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\java\\com\\taskflow\\config\\DataSeeder.java.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\java\com\taskflow\config\DataSeeder.java`

<details>
<summary>117 lines</summary>

```
package com.taskflow.config;

import com.taskflow.exception.TaskValidationException;
import com.taskflow.model.Priority;
import com.taskflow.model.Project;
import com.taskflow.model.Role;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.model.User;
import com.taskflow.repository.ProjectRepository;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 * DataSeeder — la semilla del proyecto. Escribe en la BD (H2 archivo en runtime) a través de los
 * repositorios JPA, condicionada a count()==0 (con ddl-auto=update los datos SOBREVIVEN al reinicio;
 * sembrar en cada arranque duplicaría todo).
 *
 * Los usuarios llevan passwordHash. Decisión de diseño:
 * sembrar con el PasswordEncoder INYECTADO (no data.sql con hashes a mano) — hashes siempre válidos y
 * el código DOCUMENTA los passwords de prueba. El mismo password produce hashes DISTINTOS cada vez
 * (salt) -> se verifica con matches(), jamás comparando strings.
 *
 * Usuarios semilla (los usan los tests y la colección de Postman):
 *   ana   / ana123   / USER  (id 1) — owner del proyecto 1
 *   luis  / luis123  / USER  (id 2) — owner del proyecto 2 (App Movil), NO del 1 -> por eso es el
 *                                    protagonista del 403: borrar el proyecto 1, que es de ana
 *   admin / admin123 / ADMIN (id 3) — puede borrar cualquier proyecto
 * El proyecto 1 tiene ownerId = ana (id 1), la base de la regla "solo owner o ADMIN borra el proyecto".
 *
 * IMPORTANTE al cambiar una entidad (p.ej. añadir a User una columna como password_hash): con ddl-auto=update, borra
 * data/*.mv.db y deja que este seeder resiembre — si no, la columna vieja no cuadra.
 *
 * IDs por orden de inserción en BD fresca: users ana(1)/luis(2)/admin(3); projects 1..3; tasks 1..9.
 * El ORDEN users -> projects -> tasks lo OBLIGA la FK task.project_id.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final PasswordEncoder passwordEncoder;   // para hashear los passwords semilla

    public DataSeeder(UserRepository userRepository, ProjectRepository projectRepository,
                      TaskRepository taskRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (taskRepository.count() > 0) {
            return;   // ya hay datos (arranque posterior con ddl-auto=update): no re-sembrar
        }
        try {
            sembrarUsuarios();
            sembrarProyectos();
            sembrarTareas();
        } catch (TaskValidationException e) {
            // La semilla es válida por construcción: si falla, es un error de programación, no de negocio.
            throw new IllegalStateException("La semilla inicial no pudo construirse: " + e.getMessage(), e);
        }
    }

    /**
     * 3 usuarios semilla con passwordHash (BCrypt vía el encoder inyectado): ana (id 1, USER, owner
     * del proyecto 1), luis (id 2, USER), admin (id 3, ADMIN). En H2 se ve la columna password_hash
     * con prefijo $2a$.
     */
    private void sembrarUsuarios() {
        userRepository.save(new User(null, "ana", passwordEncoder.encode("ana123"),
                "ana@taskflow.dev", Role.USER));      // -> id 1, owner del proyecto 1
        userRepository.save(new User(null, "luis", passwordEncoder.encode("luis123"),
                "luis@taskflow.dev", Role.USER));     // -> id 2, protagonista del 403
        userRepository.save(new User(null, "admin", passwordEncoder.encode("admin123"),
                "admin@taskflow.dev", Role.ADMIN));   // -> id 3, borra cualquier proyecto
    }

    /** 3 proyectos (ids 1..3). El proyecto 1 pertenece a ana (id 1); el 3 se queda SIN tareas. */
    private void sembrarProyectos() {
        projectRepository.save(new Project(null, "Plataforma TaskFlow",
                "El backend REST de TaskFlow", 1L, LocalDate.now().minusDays(30)));    // -> id 1, owner ana
        projectRepository.save(new Project(null, "App Móvil",
                "Cliente móvil que consume la API", 2L, LocalDate.now().minusDays(20))); // -> id 2, owner luis
        projectRepository.save(new Project(null, "Migración Legacy",
                "Aún sin tareas cargadas", 1L, LocalDate.now().minusDays(5)));           // -> id 3, sin tareas
    }

    /**
     * 9 tareas por el CONSTRUCTOR de rehidratación (id = null -> la BD lo asigna). El orden de
     * inserción fija los ids 1..9. Reparto: proyecto 1 = tareas 1..5; proyecto 2 = tareas 6..9;
     * proyecto 3 = 0. Fechas RELATIVAS a hoy. La tarea 7 es la única VENCIDA; la 6 es la única sin
     * responsable elegible para el 422; DONE = tareas 2 y 8.
     */
    private void sembrarTareas() throws TaskValidationException {
        // --- Proyecto 1: Plataforma TaskFlow (tareas 1..5) ---
        taskRepository.save(new Task(null, "Diseñar esquema de BD", "Tablas projects/tasks/users",
                TaskStatus.TODO, Priority.HIGH, 1L, 1L, LocalDate.now().plusDays(5)));           // id 1
        taskRepository.save(new Task(null, "Configurar Spring Boot", "Initializr + starter-web",
                TaskStatus.DONE, Priority.MED, 1L, 1L, LocalDate.now().minusDays(2)));           // id 2 (DONE)
        taskRepository.save(new Task(null, "Endpoint de login", "POST /auth/login con JWT",
                TaskStatus.IN_PROGRESS, Priority.HIGH, 1L, 2L, LocalDate.now().plusDays(3)));    // id 3
        taskRepository.save(new Task(null, "Escribir tests MockMvc", "Capa web con @SpringBootTest",
                TaskStatus.TODO, Priority.MED, 1L, null, LocalDate.now().plusDays(7)));          // id 4 (SIN assignee)
        taskRepository.save(new Task(null, "Optimizar consultas de la API", "Índices y paginación",
                TaskStatus.TODO, Priority.LOW, 1L, 1L, null));                                   // id 5

        // --- Proyecto 2: App Móvil (tareas 6..9) ---
        taskRepository.save(new Task(null, "Publicar en la tienda", "Alta en App Store / Play",
                TaskStatus.TODO, Priority.HIGH, 2L, null, LocalDate.now().plusDays(10)));        // id 6 (SIN assignee -> 422)
        taskRepository.save(new Task(null, "Corregir bug de fechas", "Zona horaria en el cliente",
                TaskStatus.IN_PROGRESS, Priority.LOW, 2L, 2L, LocalDate.now().minusDays(1)));    // id 7 (VENCIDA)
        taskRepository.save(new Task(null, "Integrar pasarela de pago", "Checkout con Stripe",
                TaskStatus.DONE, Priority.HIGH, 2L, 1L, LocalDate.now().minusDays(5)));          // id 8 (DONE)
        taskRepository.save(new Task(null, "Documentar la API con Swagger", "OpenAPI 3",
                TaskStatus.IN_PROGRESS, Priority.MED, 2L, 2L, null));                            // id 9
    }
}


[cost: 2% used · $0.29 left]
```

</details>


---

<sub>29s</sub>

### `view`

**view the file at C:\\Users\\virid\\taskflow-copilot-viri823\\src\\main\\resources\\application-test.yml.**

`C:\Users\virid\taskflow-copilot-viri823\src\main\resources\application-test.yml`

<details>
<summary>26 lines</summary>

```
# application-test.yml — perfil 'test' (se activa con @ActiveProfiles("test")).
#
# Regla: los tests NO tocan los datos reales. El runtime usa H2 en ARCHIVO
# (data/taskflow.mv.db); los @SpringBootTest usan H2 en MEMORIA, efímera y con esquema fresco, así
# NADA se escribe en el archivo.
#
# ${random.uuid} en el nombre de la BD: cada contexto de Spring (el de los MockMvc y el de contextLoads
# se cachean por separado) recibe una BD en memoria DISTINTA -> no se contaminan entre sí. DB_CLOSE_DELAY=-1
# mantiene viva la BD mientras el contexto exista (aunque el pool cierre conexiones).
#
# NOTA: @DataJpaTest NO usa este perfil — trae su propia BD embebida (auto-reemplazo del datasource).
# Este perfil es para la suite @SpringBootTest (los tests de integration/: MockMvc + contextLoads).
spring:
  datasource:
    url: jdbc:h2:mem:taskflow-test-${random.uuid};DB_CLOSE_DELAY=-1
    username: sa
    password: ""
  jpa:
    hibernate:
      ddl-auto: create-drop   # crea el esquema al arrancar el contexto, lo BORRA al pararlo (efímero)
    show-sql: false           # el log de los tests no se ahoga en SQL
    open-in-view: false
  h2:
    console:
      enabled: false


[cost: 2% used · $0.29 left]
```

</details>


---

<sub>44s</sub>

### Copilot

La tabla solo contiene el hallazgo **1**, así que ampliaré únicamente esas comprobaciones: validar `assigneeId: 0`, verificar el `401` real y probar que la asignación persiste antes de completar la tarea. Mantendré intactos los tests que ya estaban en `main`.

---

<sub>44s</sub>

### `apply_patch`

<details>
<summary>Arguments</summary>

```json
"*** Begin Patch\n*** Update File: src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java\n@@\n     void patchAssignee_sinAssigneeId_devuelve400YNoReasigna() throws Exception {\n         mockMvc.perform(patch(\"/tasks/6/assignee\")\n                         .contentType(MediaType.APPLICATION_JSON)\n                         .content(\"{}\"))\n                 .andExpect(status().isBadRequest())\n@@\n         verify(taskService, never()).reasignar(\n                 any(Task.class), any());\n     }\n \n+    @Test\n+    void patchAssignee_conAssigneeIdCero_devuelve400YNoReasigna() throws Exception {\n+        mockMvc.perform(patch(\"/tasks/6/assignee\")\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(\"{\\\"assigneeId\\\":0}\"))\n+                .andExpect(status().isBadRequest())\n+                .andExpect(jsonPath(\"$.errors[0]\").value(containsString(\"assigneeId\")));\n+\n+        verify(taskService, never()).reasignar(\n+                any(Task.class), any());\n+    }\n+\n     private Task tarea(Long id, TaskStatus status, Long assigneeId) {\n         try {\n             return new Task(id, \"Tarea de prueba\", \"desc\", status, Priority.MED,\n                     1L, assigneeId, null);\n*** Add File: src/test/java/com/taskflow/integration/ReasignarTareaFlowTest.java\n+package com.taskflow.integration;\n+\n+import com.jayway.jsonpath.JsonPath;\n+import org.junit.jupiter.api.Test;\n+import org.springframework.beans.factory.annotation.Autowired;\n+import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;\n+import org.springframework.boot.test.context.SpringBootTest;\n+import org.springframework.http.MediaType;\n+import org.springframework.test.context.ActiveProfiles;\n+import org.springframework.test.web.servlet.MockMvc;\n+import org.springframework.transaction.annotation.Transactional;\n+\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;\n+import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;\n+import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;\n+\n+/** Integración de la reasignación con persistencia, transición de estado y seguridad JWT. */\n+@SpringBootTest\n+@AutoConfigureMockMvc\n+@ActiveProfiles(\"test\")\n+@Transactional\n+class ReasignarTareaFlowTest {\n+\n+    @Autowired\n+    private MockMvc mockMvc;\n+\n+    @Test\n+    void patchAssignee_sinToken_devuelve401() throws Exception {\n+        mockMvc.perform(patch(\"/tasks/4/assignee\")\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(\"{\\\"assigneeId\\\":2}\"))\n+                .andExpect(status().isUnauthorized());\n+    }\n+\n+    @Test\n+    void patchAssignee_persisteResponsableYPermiteCompletarTarea() throws Exception {\n+        String token = tokenDeAna();\n+        String bearer = \"Bearer \" + token;\n+\n+        mockMvc.perform(patch(\"/tasks/4/assignee\")\n+                        .header(\"Authorization\", bearer)\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(\"{\\\"assigneeId\\\":2}\"))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.assigneeId\").value(2));\n+\n+        mockMvc.perform(get(\"/tasks/4\").header(\"Authorization\", bearer))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.assigneeId\").value(2));\n+\n+        mockMvc.perform(patch(\"/tasks/4/status\")\n+                        .header(\"Authorization\", bearer)\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(\"{\\\"status\\\":\\\"DONE\\\"}\"))\n+                .andExpect(status().isOk())\n+                .andExpect(jsonPath(\"$.status\").value(\"DONE\"));\n+    }\n+\n+    private String tokenDeAna() throws Exception {\n+        String json = mockMvc.perform(post(\"/auth/login\")\n+                        .contentType(MediaType.APPLICATION_JSON)\n+                        .content(\"\"\"\n+                                { \"username\": \"ana\", \"password\": \"ana123\" }\n+                                \"\"\"))\n+                .andExpect(status().isOk())\n+                .andReturn().getResponse().getContentAsString();\n+        return JsonPath.read(json, \"$.token\");\n+    }\n+}\n*** End Patch\n"
```

</details>

```
Added 1 file(s): C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\integration\ReasignarTareaFlowTest.java
Modified 1 file(s): C:\Users\virid\taskflow-copilot-viri823\src\test\java\com\taskflow\slice\ReasignarTareaControllerTest.java

[cost: 3% used · $0.29 left]
```


---

<sub>2m 30s</sub>

### `powershell`

**Run the complete Maven test suite**

<details>
<summary>Arguments</summary>

```json
{
  "command": "mvn -q test",
  "description": "Run the complete Maven test suite",
  "initial_wait": 180,
  "mode": "sync"
}
```

</details>

<details>
<summary>7 lines</summary>

```
Output too large to read at once (31.0 KB). Saved to: C:\Users\virid\AppData\Local\Temp\1796851167502-copilot-tool-output-15220-e3e02ff1-ec67-4b58-a495-76c504ec6ed5.txt
Consider using tools like rg (for searching), head/tail (for viewing start/end), view with view_range (for specific sections), or jq (for JSON) to examine portions of the output.

Preview (first 500 chars):
15:18:20.285 [main] INFO org.springframework.test.context.support.AnnotationConfigContextLoaderUtils -- Could not detect default configuration classes for test class [com.taskflow.integration.AuthControllerTest]: AuthControllerTest does not declare any static, non-private, non-final, nested classes annotated with @Configuration.
15:18:20.675 [main] INFO org.springframework.boot.test.context.SpringBootTestContextBootstrapper -- Found @SpringBootConfiguration com.taskflow.TaskflowApiApplication fo
<shellId: 2 completed with exit code 0>

[cost: 3% used · $0.29 left]
```

</details>


---

<sub>49s</sub>

### `powershell`

**Check patch formatting and test-file scope**

<details>
<summary>Arguments</summary>

```json
{
  "command": "git diff --check; git status --short; git diff --stat main -- src/test/java",
  "description": "Check patch formatting and test-file scope",
  "initial_wait": 30,
  "mode": "sync"
}
```

</details>

<details>
<summary>7 lines</summary>

```
 M src/test/java/com/taskflow/slice/ReasignarTareaControllerTest.java
?? src/test/java/com/taskflow/integration/ReasignarTareaFlowTest.java
 .../slice/ReasignarTareaControllerTest.java        | 119 +++++++++++++++++++++
 .../taskflow/unit/ReasignarTareaServiceTest.java   |  56 ++++++++++
 2 files changed, 175 insertions(+)
<shellId: 3 completed with exit code 0>

[cost: 3% used · $0.29 left]
```

</details>


---

<sub>2m 34s</sub>

### Copilot

Apliqué el único hallazgo de la tabla (**#1**): añadí la prueba de `assigneeId: 0` y un test de integración para el `401`, la persistencia de la asignación y la transición a `DONE`. No modifiqué tests que ya estaban en `main`. `mvn -q test` pasó.

---

<sub>Generated by [GitHub Copilot CLI](https://github.com/features/copilot/cli)</sub>
