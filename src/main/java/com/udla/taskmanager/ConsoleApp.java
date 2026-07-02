package com.udla.taskmanager;

import com.udla.taskmanager.model.Task;
import com.udla.taskmanager.service.TaskManager;

import java.util.List;

/**
 * Punto de entrada de consola. Concentra toda la interaccion con el usuario,
 * separando la presentacion de la logica de negocio de {@link TaskManager}.
 */
public final class ConsoleApp {

    private ConsoleApp() {
    }

    /**
     * Ejecuta una demostracion del ciclo de vida completo de las tareas.
     *
     * @param args argumentos de linea de comandos (no utilizados)
     */
    public static void main(final String[] args) {
        final TaskManager manager = new TaskManager();

        final Task project = manager.addTask("Completar el proyecto de Calidad de Software");
        final Task presentation = manager.addTask("Preparar la presentacion final");
        final Task pipeline = manager.addTask("Configurar el pipeline en GitHub Actions");
        printTasks("Tareas creadas:", manager.listTasks());

        manager.updateTask(presentation.getId(), "Preparar la presentacion final del grupo");
        manager.completeTask(project.getId());
        printTasks("Despues de actualizar y completar:", manager.listTasks());

        manager.removeTask(pipeline.getId());
        printTasks("Despues de eliminar la tarea 3:", manager.listTasks());
    }

    private static void printTasks(final String header, final List<Task> tasks) {
        System.out.println(header);
        if (tasks.isEmpty()) {
            System.out.println("  (no hay tareas registradas)");
            return;
        }
        tasks.forEach(task -> System.out.println("  " + task));
        System.out.println();
    }
}
