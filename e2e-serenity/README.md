# DemoBlaze — automatización E2E

Ejercicio 1: compra de dos productos en DemoBlaze mediante Serenity BDD,
Cucumber y patrón Screenplay. La arquitectura separa escenario de negocio,
pasos, tareas del actor, interacciones, preguntas y selectores de interfaz.

## Cobertura

- Selección de dos productos distintos y aceptación de alertas.
- Comprobación del contenido y total del carrito.
- Formulario con datos ficticios.
- Confirmación, identificador, nombre e importe final.

## Ejecución

Requiere Java JDK 21, Maven 3.9.6, Chrome e Internet. Serenity BDD 4.2.34,
JUnit 4.13.2 y Maven Failsafe 3.2.5 se resuelven mediante el POM.

```powershell
mvn clean verify
```

Reporte: `target/site/serenity/index.html`. Resultados de ejecución:
`target/failsafe-reports/`. Consulte también `readme.txt`.

## Estructura

- `src/test/resources/features/`: escenarios Gherkin.
- `runners/`: integración con Cucumber.
- `steps/`: definiciones de pasos.
- `screenplay/`: tareas, localizadores, confirmación de alertas y preguntas.
- `model/`: datos de prueba.

La tarjeta y el nombre son ficticios. Se evita usar datos reales de clientes.
