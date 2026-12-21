# NEO-CITY IMPLANT REGISTRY

Práctica UD2 de Acceso a Datos (2º DAM) — Víctor Ucedo.

Aplicación de escritorio en Java Swing (MVC) que gestionará, sobre una base de datos MySQL,
el registro de implantes cibernéticos de Neo-City: fabricantes, ciudadanos e implantes.

Continuación de la Práctica 1 (implantes en memoria y XML), ahora con persistencia mediante JDBC.

## Estado actual

- Estructura del proyecto (JDK 8, IntelliJ IDEA) y paquetes MVC.
- Librerías en `lib/`: jgoodies-common 1.8.1, jgoodies-forms 1.8.0 y LGoodDatePicker 10.3.1.
- Script `basedatos_java.sql` con las tablas `fabricantes`, `ciudadanos` e `implantes`
  (esta última relacionada con las otras dos mediante claves foráneas).
