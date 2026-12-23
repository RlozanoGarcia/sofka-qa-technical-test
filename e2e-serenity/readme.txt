EJERCICIO 1 - AUTOMATIZACIÓN E2E DEMOBLAZE

Requisitos:
- Java JDK 21 (LTS), versión local verificada: 21.0.13.1.
- Maven 3.9.6.
- Google Chrome instalado y conexión a Internet.
- Serenity BDD 4.2.34; JUnit 4.13.2; Cucumber integrado por Serenity.

Ejecución:
1. Abrir una terminal dentro de e2e-serenity.
2. Confirmar java -version y mvn -v. Maven debe utilizar JDK 21.
3. Ejecutar: mvn clean verify
4. Si se necesita ejecutar sin ventana: mvn clean verify -Dheadless.mode=true
5. Consultar target/site/serenity/index.html y target/failsafe-reports/.
6. Conservar los resultados reales en evidencias del repositorio, sin publicar datos personales.

El escenario utiliza una sesión de navegador nueva y datos de compra ficticios.
La sincronización se basa en condiciones y no en pausas fijas.
