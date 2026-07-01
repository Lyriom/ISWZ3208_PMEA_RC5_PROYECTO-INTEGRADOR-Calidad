package com.udla.taskmanager.exception;

/**
 * Se lanza cuando no existe ninguna tarea con el identificador solicitado.
 */
public class TaskNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion indicando el identificador no encontrado.
     *
     * @param taskId identificador de la tarea inexistente
     */
    public TaskNotFoundException(final int taskId) {
        super("No existe una tarea con el taskId: " + taskId);
    }
}
