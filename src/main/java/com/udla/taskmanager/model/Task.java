package com.udla.taskmanager.model;

import java.util.Objects;

/**
 * Representa una tarea del sistema con un identificador unico,
 * un titulo descriptivo y su estado de completitud.
 */
public class Task {

    private final int id;
    private String title;
    private boolean completed;

    /**
     * Crea una tarea pendiente con el identificador y titulo indicados.
     *
     * @param taskId identificador unico de la tarea
     * @param title titulo descriptivo de la tarea
     */
    public Task(final int taskId, final String title) {
        this.id = taskId;
        this.title = title;
        this.completed = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(final String title) {
        this.title = title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(final boolean completed) {
        this.completed = completed;
    }

    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Task)) {
            return false;
        }
        final Task task = (Task) other;
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        final String status = completed ? "[X]" : "[ ]";
        return status + " " + id + " - " + title;
    }
}
