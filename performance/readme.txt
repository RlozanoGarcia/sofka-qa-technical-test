# Prueba de rendimiento - K6

## Autor
Richard Lozano Garcia

## Objetivo
Evaluar el rendimiento del servicio de autenticacion
de Fake Store API mediante una prueba de carga constante.

## Endpoint
POST https://fakestoreapi.com/auth/login

## Herramientas
- Grafana K6
- JavaScript
- CSV
- PowerShell

## Configuracion
- Ejecutor: constant-arrival-rate
- Carga programada: 20 iteraciones por segundo
- Duracion: 60 segundos
- Usuarios virtuales preasignados: 40
- Usuarios virtuales maximos: 100
- Datos parametrizados: 5 usuarios desde CSV

## Ejecucion

$env:BASE_URL = "https://fakestoreapi.com"; k6 run login-load-test.js

## Resultados obtenidos

Fecha: 22/12/2026

- Peticiones totales: 1201
- TPS efectivos: 19.86
- Tiempo promedio: 451.41 ms
- Tiempo minimo: 354.52 ms
- Tiempo maximo: 1086.22 ms
- Percentil 90: 597.82 ms
- Percentil 95: 646.87 ms
- Errores HTTP: 0%
- Errores de autenticacion: 0%
- Iteraciones completadas: 1201
- Iteraciones descartadas: 0
- Checks exitosos: 3603
- Checks fallidos: 0
- Umbrales aprobados: 5 de 5
- Codigo de salida: 0

## Evidencias
- reports/report.html
- reports/summary.json
- reports/textSummary.txt

## Resultado final
PRUEBA EXITOSA.
Todos los umbrales configurados fueron cumplidos.

## Configuracion de datos de prueba

El archivo data/users.csv se excluye del repositorio
para evitar publicar credenciales.

Antes de ejecutar la prueba:

1. Copiar data/users.example.csv como data/users.csv.
2. Reemplazar los valores de ejemplo por credenciales
   validas del servicio de pruebas Fake Store API.
3. Ejecutar el script desde la carpeta performance.

Comando de preparacion en PowerShell:

    Copy-Item data/users.example.csv data/users.csv

Comando de ejecucion:

    $env:BASE_URL = "https://fakestoreapi.com"; k6 run login-load-test.js

No utilizar credenciales personales ni de produccion.


Nota tecnica: Se programaron 20 TPS y se obtuvieron
19.86 TPS efectivos durante el tiempo total de ejecucion.
Se cumplieron los cinco umbrales configurados, aunque
la tasa efectiva fue ligeramente inferior a 20 TPS.
Herramienta utilizada: K6 2.4.0.
