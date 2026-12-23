# Reto Tecnico QA - Automatizacion API

## Objetivo

Automatizar las pruebas funcionales de los servicios
Signup y Login de DemoBlaze utilizando Karate Framework.

## Tecnologias

- Java 21
- Maven 3.9.6
- Karate Framework 1.5.1
- JUnit 5
- Gherkin

## Endpoints

POST https://api.demoblaze.com/signup
POST https://api.demoblaze.com/login

## Escenarios automatizados

- API01: Registro de usuario nuevo.
- API02: Registro de usuario existente.
- API03: Login con credenciales correctas.
- API04: Login con credenciales incorrectas.

## Estrategia

Se utilizan usuarios dinamicos mediante UUID para
evitar conflictos entre ejecuciones.

Se valida el codigo HTTP, el contenido de las respuestas,
los mensajes de error y el token de autenticacion.

## Ejecucion

Desde la carpeta api-karate ejecutar:

mvn clean test

## Reporte

target/karate-reports/karate-summary.html

## Resultados

Fecha: 22/12/2026
Escenarios ejecutados: 4
Escenarios exitosos: 4
Escenarios fallidos: 0
Errores: 0
Omitidos: 0
Porcentaje de exito: 100%
Tiempo de pruebas: 7.029 segundos
Tiempo total Maven: 10.333 segundos

Resultado: BUILD SUCCESS
