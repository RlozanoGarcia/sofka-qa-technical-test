# Prueba Técnica QA Automation - Sofka

## Autor

Richard Arturo Lozano García

## Objetivo

Implementar soluciones de automatización de pruebas funcionales,
API REST y rendimiento, aplicando buenas prácticas de QA Automation,
validaciones automatizadas y generación de evidencias.

## Tecnologías utilizadas

- Java 21
- Maven 3.9.6
- Serenity BDD 4.2.34
- Selenium WebDriver
- Screenplay Pattern
- Cucumber / Gherkin
- Karate DSL 1.5.1
- Grafana K6
- JavaScript
- Git y GitHub

## Estructura del proyecto

```text
sofka-qa-technical-test/
|-- e2e-serenity/
|-- api-karate/
|-- performance/
|-- evidencias/
|   |-- serenity/
|   |-- karate/
|   |-- k6/
|-- .gitignore
|-- README.md
```

## 1. Automatización E2E - Serenity BDD

Aplicación: https://www.demoblaze.com/

Se automatizó el flujo completo de compra de dos productos
diferentes, incluyendo:

- Selección de productos.
- Adición de productos al carrito.
- Validación de productos y total de compra.
- Registro de datos del comprador.
- Confirmación de la orden.
- Validación del identificador, nombre e importe final.

### Ejecución

```bash
cd e2e-serenity
mvn clean verify
```

### Resultados

- Escenarios ejecutados: 1
- Escenarios exitosos: 1
- Escenarios fallidos: 0
- Porcentaje de éxito: 100%
- Tiempo de ejecución: 17.54 segundos

[Evidencias Serenity BDD](evidencias/serenity/index.html)

## 2. Automatización API REST - Karate

API: https://api.demoblaze.com

Escenarios automatizados:

- Registro de un nuevo usuario.
- Registro de un usuario existente.
- Inicio de sesión con credenciales correctas.
- Inicio de sesión con credenciales incorrectas.

### Ejecución

```bash
cd api-karate
mvn clean test
```

### Resultados

- Escenarios ejecutados: 4
- Escenarios exitosos: 4
- Escenarios fallidos: 0
- Errores: 0
- Porcentaje de éxito: 100%
- Tiempo de pruebas: 7.029 segundos

[Evidencias Karate](evidencias/karate/karate-summary.html)

## 3. Pruebas de rendimiento - K6

API: https://fakestoreapi.com/auth/login

### Ejercicio 1 - Prueba de carga

Configuración:

- Carga constante: 20 iteraciones por segundo.
- Duración: 60 segundos.
- Usuarios virtuales preasignados: 40.
- Usuarios virtuales máximos permitidos: 100.
- Datos de autenticación parametrizados mediante CSV.

### Ejecución

Preparar el archivo local performance/data/users.csv con
credenciales de prueba autorizadas y las columnas user,passwd.

```bash
cd performance
mkdir reports
$env:BASE_URL = "https://fakestoreapi.com"; k6 run login-load-test.js
```

### Resultados obtenidos

| Indicador | Resultado |
|---|---:|
| Peticiones HTTP | 1201 |
| TPS efectivos | 19.86 |
| Tiempo promedio | 451.41 ms |
| Tiempo mínimo | 354.52 ms |
| Tiempo máximo | 1086.22 ms |
| Percentil 90 | 597.82 ms |
| Percentil 95 | 646.87 ms |
| Errores HTTP | 0% |
| Errores de autenticación | 0% |
| Iteraciones descartadas | 0 |
| Validaciones exitosas | 3603 |
| Validaciones fallidas | 0 |
| Umbrales cumplidos | 5 de 5 |

Resultado: EXITOSO.

### Evidencias

- [Reporte HTML](evidencias/k6/report.html)
- [Resumen JSON](evidencias/k6/summary.json)
- [Resumen de ejecución](evidencias/k6/textSummary.txt)

### Ejercicio 2 - Análisis de resultados

Se realizó el análisis de las métricas proporcionadas en el
ejercicio técnico, identificando:

- Comportamiento bajo carga.
- Tiempos de respuesta.
- Percentiles de rendimiento.
- Distribución de errores HTTP.
- Degradación temporal del servicio.
- Hallazgos y recomendaciones.

[Informe de resultados](performance/InformeResultados.doc)

## Resumen general

| Componente | Resultado |
|---|---|
| Serenity BDD | 100% exitoso |
| Karate API | 100% exitoso |
| K6 - Ejercicio 1 | 5 de 5 umbrales cumplidos |
| K6 - Ejercicio 2 | Informe elaborado |

## Buenas prácticas aplicadas

- Separación de responsabilidades.
- Patrón Screenplay.
- Escenarios BDD.
- Datos de prueba dinámicos y parametrizados.
- Validaciones funcionales y técnicas.
- Configuración de umbrales de rendimiento.
- Generación de reportes y evidencias.
- Documentación de ejecución y resultados.
- Control de versiones.

## Conclusiones

Las pruebas automatizadas E2E y API finalizaron exitosamente.

La prueba de carga cumplió los cinco umbrales configurados,
sin registrar errores HTTP ni errores funcionales de autenticación.

El análisis de rendimiento permitió identificar oportunidades
de mejora y formular recomendaciones técnicas.

Los resultados corresponden a las condiciones específicas
de las ejecuciones realizadas.

## Fecha de ejecución

22 de diciembre de 2026.


Nota tecnica: Se programaron 20 TPS y se obtuvieron
19.86 TPS efectivos durante el tiempo total de ejecucion.
Se cumplieron los cinco umbrales configurados, aunque
la tasa efectiva fue ligeramente inferior a 20 TPS.
Herramienta utilizada: K6 2.4.0.
