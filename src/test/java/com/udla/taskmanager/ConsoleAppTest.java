package com.udla.taskmanager;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ConsoleAppTest {

    @Test
    @DisplayName("la demo de consola ejecuta el ciclo CRUD sin errores")
    void shouldRunDemoWithoutErrors() {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        System.setOut(new PrintStream(captured, true, StandardCharsets.UTF_8));

        try {
            assertDoesNotThrow(() -> ConsoleApp.main(new String[0]));
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString(StandardCharsets.UTF_8);
        assertTrue(output.contains("Tareas creadas:"));
        assertTrue(output.contains("[X] 1"));
        assertTrue(output.contains("Despues de eliminar la tarea 3:"));
    }
}
