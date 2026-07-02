package com.udla.taskmanager.service;

import com.udla.taskmanager.exception.DuplicateTaskException;
import com.udla.taskmanager.exception.InvalidTaskException;
import com.udla.taskmanager.exception.TaskNotFoundException;
import com.udla.taskmanager.model.Task;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gestiona el ciclo de vida de las tareas: crear, listar, actualizar,
 * completar y eliminar. Contiene unicamente logica de negocio, sin
 * responsabilidades de entrada/salida (principio de responsabilidad unica).
 */
public class TaskManager {

    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    /**
     * Registra una nueva tarea con el titulo indicado.
     *
     * @param title titulo de la tarea a crear
     * @return la tarea creada con su identificador asignado
     * @throws InvalidTaskException   si el titulo es nulo o vacio
     * @throws DuplicateTaskException si ya existe una tarea con ese titulo
     */
    public Task addTask(final String title) {
        final String normalizedTitle = validateTitle(title);
        ensureTitleIsUnique(normalizedTitle);
        final Task task = new Task(nextId, normalizedTitle);
        nextId++;
        tasks.add(task);
        return task;
    }

    /**
     * Devuelve una vista inmutable de todas las tareas registradas.
     *
     * @return lista de solo lectura con las tareas
     */
    public List<Task> listTasks() {
        return Collections.unmodifiableList(tasks);
    }

    /**
     * Busca una tarea por su identificador.
     *
     * @param taskId identificador de la tarea
     * @return la tarea encontrada
     * @throws TaskNotFoundException si no existe una tarea con ese taskId
     */
    public Task findTaskById(final int taskId) {
        return tasks.stream()
                .filter(task -> task.getId() == taskId)
                .findFirst()
                .orElseThrow(() -> new TaskNotFoundException(taskId));
    }

    /**
     * Actualiza el titulo de una tarea existente.
     *
     * @param taskId       identificador de la tarea a actualizar
     * @param newTitle nuevo titulo para la tarea
     * @return la tarea actualizada
     * @throws TaskNotFoundException  si no existe una tarea con ese taskId
     * @throws InvalidTaskException   si el nuevo titulo es nulo o vacio
     * @throws DuplicateTaskException si otra tarea ya usa ese titulo
     */
    public Task updateTask(final int taskId, final String newTitle) {
        final String normalizedTitle = validateTitle(newTitle);
        final Task task = findTaskById(taskId);
        if (!task.getTitle().equalsIgnoreCase(normalizedTitle)) {
            ensureTitleIsUnique(normalizedTitle);
        }
        task.setTitle(normalizedTitle);
        return task;
    }

    /**
     * Marca una tarea como completada.
     *
     * @param taskId identificador de la tarea a completar
     * @return la tarea completada
     * @throws TaskNotFoundException si no existe una tarea con ese taskId
     */
    public Task completeTask(final int taskId) {
        final Task task = findTaskById(taskId);
        task.setCompleted(true);
        return task;
    }

    /**
     * Elimina la tarea con el identificador indicado.
     *
     * @param taskId identificador de la tarea a eliminar
     * @throws TaskNotFoundException si no existe una tarea con ese taskId
     */
    public void removeTask(final int taskId) {
        final Task task = findTaskById(taskId);
        tasks.remove(task);
    }

    private String validateTitle(final String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidTaskException("El titulo de la tarea no puede estar vacio");
        }
        return title.trim();
    }

    private void ensureTitleIsUnique(final String title) {
        final boolean exists = tasks.stream()
                .anyMatch(task -> task.getTitle().equalsIgnoreCase(title));
        if (exists) {
            throw new DuplicateTaskException(title);
        }
    }
}
