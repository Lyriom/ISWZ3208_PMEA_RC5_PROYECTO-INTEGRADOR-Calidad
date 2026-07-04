# Task Manager — Calidad de Software (ISWZ3208)

Sistema de gestión de tareas refactorizado aplicando principios de **Clean Code** y **SOLID**, con análisis automatizado de calidad (Checkstyle, PMD, JaCoCo) y pipeline CI/CD en GitHub Actions.

## Estructura del proyecto

```
task-manager/
├── src/main/java/com/udla/taskmanager/
│   ├── model/Task.java                  # Entidad de dominio
│   ├── service/TaskManager.java         # Lógica de negocio (CRUD)
│   ├── exception/                       # Excepciones personalizadas
│   └── ConsoleApp.java                  # Capa de presentación (main)
├── src/test/java/                       # 24 pruebas unitarias (JUnit 5)
├── config/checkstyle/checkstyle.xml     # Reglas de estilo
├── legacy/TaskManagerOriginal.java      # Código original (evidencia antes/después)
└── .github/workflows/ci.yml             # Pipeline CI/CD
```

## Requisitos

- Java 17+
- Maven 3.8+

## Comandos

```bash
# Build completo: compila, ejecuta tests y valida calidad (Checkstyle + PMD + CPD + cobertura ≥80%)
mvn clean verify

# Ejecutar la demo
mvn compile exec:java -Dexec.mainClass=com.udla.taskmanager.ConsoleApp   # o:
java -cp target/classes com.udla.taskmanager.ConsoleApp

# Reportes individuales
mvn checkstyle:check      # estilo
mvn pmd:check pmd:cpd-check   # defectos y código duplicado
mvn test jacoco:report    # cobertura → target/site/jacoco/index.html
```

## Problemas del código original → soluciones aplicadas

| # | Problema (antes) | Solución (después) |
|---|------------------|--------------------|
| 1 | Raw type: `List tasks` sin genéricos | `List<Task>` tipado |
| 2 | Nombres confusos (`t`, `tm`) | Nombres descriptivos (`title`, `manager`, `taskId`) |
| 3 | CRUD incompleto (faltaba actualizar) | `updateTask`, `completeTask`, `findTaskById` |
| 4 | Sin manejo de errores (`removeTask(99)` explotaba) | Excepciones de dominio: `TaskNotFoundException`, `DuplicateTaskException`, `InvalidTaskException` |
| 5 | Violación SRP: lógica + I/O + main en una clase | Separación en capas: `model` / `service` / `ConsoleApp` |
| 6 | Tareas como `String` sueltos | Entidad `Task` (id, título, estado) |
| 7 | Índice mágico `id - 1` | Búsqueda por id real con Streams |
| 8 | 0% cobertura de pruebas | 24 tests unitarios, cobertura ~100% con umbral mínimo 80% en el build |
| 9 | Imposible de testear (imprimía a consola) | Servicio retorna objetos; la presentación imprime |
| 10 | Sin documentación | Javadoc en toda la API pública |

## Herramientas de calidad

- **Checkstyle 10.14.2** — nomenclatura, longitud de métodos (≤25 líneas), imports, Javadoc.
- **PMD + CPD** — detección de defectos y código duplicado. El build **falla** si hay violaciones.
- **JaCoCo 0.8.12** — el build **falla** si la cobertura de instrucciones baja del 80%.
- **GitHub Actions** — `mvn clean verify` en cada push/PR + publicación de reportes como artefactos.
