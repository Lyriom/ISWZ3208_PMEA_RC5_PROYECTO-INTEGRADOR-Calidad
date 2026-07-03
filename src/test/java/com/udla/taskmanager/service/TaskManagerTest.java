package com.udla.taskmanager.service;

import com.udla.taskmanager.exception.DuplicateTaskException;
import com.udla.taskmanager.exception.InvalidTaskException;
import com.udla.taskmanager.exception.TaskNotFoundException;
import com.udla.taskmanager.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskManagerTest {

    private TaskManager manager;

    @BeforeEach
    void setUp() {
        manager = new TaskManager();
    }

    @Test
    @DisplayName("addTask asigna ids incrementales comenzando en 1")
    void shouldAddTasksWithIncrementalIds() {
        Task first = manager.addTask("Estudiar Clean Code");
        Task second = manager.addTask("Configurar JaCoCo");

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
        assertEquals(2, manager.listTasks().size());
    }

    @Test
    @DisplayName("addTask normaliza el titulo eliminando espacios")
    void shouldTrimTitleWhenAdding() {
        Task task = manager.addTask("   Revisar PMD   ");

        assertEquals("Revisar PMD", task.getTitle());
    }

    @Test
    @DisplayName("addTask rechaza titulo nulo")
    void shouldRejectNullTitle() {
        assertThrows(InvalidTaskException.class, () -> manager.addTask(null));
    }

    @Test
    @DisplayName("addTask rechaza titulo vacio o en blanco")
    void shouldRejectBlankTitle() {
        assertThrows(InvalidTaskException.class, () -> manager.addTask(""));
        assertThrows(InvalidTaskException.class, () -> manager.addTask("     "));
    }

    @Test
    @DisplayName("addTask rechaza titulos duplicados sin importar mayusculas")
    void shouldRejectDuplicateTitle() {
        manager.addTask("Redactar informe");

        assertThrows(DuplicateTaskException.class, () -> manager.addTask("redactar INFORME"));
        assertEquals(1, manager.listTasks().size());
    }

    @Test
    @DisplayName("listTasks devuelve las tareas registradas")
    void shouldListAllTasks() {
        manager.addTask("Tarea A");
        manager.addTask("Tarea B");

        List<Task> tasks = manager.listTasks();

        assertEquals(2, tasks.size());
        assertEquals("Tarea A", tasks.get(0).getTitle());
        assertEquals("Tarea B", tasks.get(1).getTitle());
    }

    @Test
    @DisplayName("listTasks devuelve una lista inmutable")
    void shouldReturnUnmodifiableList() {
        manager.addTask("Tarea protegida");
        List<Task> tasks = manager.listTasks();

        assertThrows(UnsupportedOperationException.class,
                () -> tasks.add(new Task(99, "Intruso")));
    }

    @Test
    @DisplayName("findTaskById devuelve la tarea correcta")
    void shouldFindTaskById() {
        manager.addTask("Primera");
        Task expected = manager.addTask("Segunda");

        Task found = manager.findTaskById(2);

        assertEquals(expected, found);
        assertEquals("Segunda", found.getTitle());
    }

    @Test
    @DisplayName("findTaskById lanza excepcion con id inexistente")
    void shouldThrowWhenFindingUnknownId() {
        assertThrows(TaskNotFoundException.class, () -> manager.findTaskById(42));
    }

    @Test
    @DisplayName("updateTask cambia el titulo de una tarea existente")
    void shouldUpdateTaskTitle() {
        manager.addTask("Titulo original");

        Task updated = manager.updateTask(1, "Titulo corregido");

        assertEquals("Titulo corregido", updated.getTitle());
        assertEquals("Titulo corregido", manager.findTaskById(1).getTitle());
    }

    @Test
    @DisplayName("updateTask rechaza ids inexistentes")
    void shouldThrowWhenUpdatingUnknownId() {
        assertThrows(TaskNotFoundException.class,
                () -> manager.updateTask(7, "Nuevo titulo"));
    }

    @Test
    @DisplayName("updateTask rechaza titulos vacios")
    void shouldThrowWhenUpdatingWithBlankTitle() {
        manager.addTask("Tarea valida");

        assertThrows(InvalidTaskException.class, () -> manager.updateTask(1, "  "));
    }

    @Test
    @DisplayName("updateTask rechaza duplicar el titulo de otra tarea")
    void shouldThrowWhenUpdatingToDuplicateTitle() {
        manager.addTask("Tarea uno");
        manager.addTask("Tarea dos");

        assertThrows(DuplicateTaskException.class, () -> manager.updateTask(2, "Tarea uno"));
    }

    @Test
    @DisplayName("updateTask permite conservar el mismo titulo de la tarea")
    void shouldAllowKeepingSameTitleOnUpdate() {
        manager.addTask("Mismo titulo");

        Task updated = manager.updateTask(1, "Mismo titulo");

        assertEquals("Mismo titulo", updated.getTitle());
    }

    @Test
    @DisplayName("completeTask marca la tarea como completada")
    void shouldCompleteTask() {
        Task task = manager.addTask("Tarea por completar");
        assertFalse(task.isCompleted());

        Task completed = manager.completeTask(1);

        assertTrue(completed.isCompleted());
    }

    @Test
    @DisplayName("completeTask lanza excepcion con id inexistente")
    void shouldThrowWhenCompletingUnknownId() {
        assertThrows(TaskNotFoundException.class, () -> manager.completeTask(3));
    }

    @Test
    @DisplayName("removeTask elimina la tarea indicada")
    void shouldRemoveTask() {
        manager.addTask("Tarea a eliminar");
        manager.addTask("Tarea que permanece");

        manager.removeTask(1);

        assertEquals(1, manager.listTasks().size());
        assertEquals("Tarea que permanece", manager.listTasks().get(0).getTitle());
    }

    @Test
    @DisplayName("removeTask lanza excepcion con id inexistente (antes explotaba)")
    void shouldThrowWhenRemovingUnknownId() {
        assertThrows(TaskNotFoundException.class, () -> manager.removeTask(99));
    }

    @Test
    @DisplayName("los ids no se reutilizan despues de eliminar")
    void shouldNotReuseIdsAfterRemoval() {
        manager.addTask("Primera");
        manager.removeTask(1);

        Task newTask = manager.addTask("Segunda");

        assertEquals(2, newTask.getId());
    }
}
