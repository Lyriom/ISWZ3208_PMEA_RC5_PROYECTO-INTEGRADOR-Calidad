package com.udla.taskmanager.exception;

/**
 * Se lanza cuando se intenta registrar una tarea con un titulo ya existente.
 */
public class DuplicateTaskException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion indicando el titulo duplicado.
     *
     * @param title titulo que ya se encuentra registrado
     */
    public DuplicateTaskException(final String title) {
        super("Ya existe una tarea con el titulo: " + title);
    }
}
