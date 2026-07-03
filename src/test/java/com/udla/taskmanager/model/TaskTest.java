package com.udla.taskmanager.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskTest {

    @Test
    @DisplayName("una tarea nueva inicia pendiente")
    void shouldStartAsPending() {
        Task task = new Task(1, "Nueva tarea");

        assertEquals(1, task.getId());
        assertEquals("Nueva tarea", task.getTitle());
        assertFalse(task.isCompleted());
    }

    @Test
    @DisplayName("setters actualizan titulo y estado")
    void shouldUpdateTitleAndStatus() {
        Task task = new Task(1, "Titulo inicial");

        task.setTitle("Titulo nuevo");
        task.setCompleted(true);

        assertEquals("Titulo nuevo", task.getTitle());
        assertTrue(task.isCompleted());
    }

    @Test
    @DisplayName("equals y hashCode se basan en el id")
    void shouldCompareTasksById() {
        Task taskA = new Task(1, "Titulo A");
        Task sameId = new Task(1, "Titulo distinto");
        Task otherId = new Task(2, "Titulo A");

        assertEquals(taskA, taskA);
        assertEquals(taskA, sameId);
        assertEquals(taskA.hashCode(), sameId.hashCode());
        assertNotEquals(taskA, otherId);
        assertNotEquals(taskA, null);
        assertNotEquals(taskA, "no soy una tarea");
    }

    @Test
    @DisplayName("toString refleja el estado de la tarea")
    void shouldRenderStatusInToString() {
        Task pending = new Task(1, "Pendiente");
        Task done = new Task(2, "Lista");
        done.setCompleted(true);

        assertEquals("[ ] 1 - Pendiente", pending.toString());
        assertEquals("[X] 2 - Lista", done.toString());
    }
}
