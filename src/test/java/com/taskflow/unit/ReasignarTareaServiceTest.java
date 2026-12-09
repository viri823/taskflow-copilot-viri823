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
