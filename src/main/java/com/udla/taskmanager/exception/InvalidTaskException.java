package com.udla.taskmanager.exception;

/**
 * Se lanza cuando los datos de una tarea no cumplen las reglas de validacion.
 */
public class InvalidTaskException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Crea la excepcion con el detalle de la validacion incumplida.
     *
     * @param message descripcion del error de validacion
     */
    public InvalidTaskException(final String message) {
        super(message);
    }
}
