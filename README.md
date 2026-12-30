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
- Conexión JDBC con MySQL (conector `mysql-connector-java-5.1.49.jar` en `lib/`).
  Al arrancar `main.Principal` la aplicación se conecta al servidor e informa de si la conexión
  ha funcionado o no.
- Ventana principal con pestañas. Pestaña **Fabricantes**: muestra los fabricantes guardados en
  una tabla y permite dar de alta fabricantes nuevos (el tipo se elige con un JComboBox alimentado
  por el enum `TiposFabricante`).
- CRUD completo de fabricantes: al seleccionar una fila de la tabla sus datos se cargan en los
  campos y se pueden **modificar** o **eliminar**. Si no hay ninguna fila seleccionada, la aplicación
  avisa en lugar de fallar.
- Pestaña **Ciudadanos**: tabla con los ciudadanos registrados y alta, modificación y eliminación
  (nombre, apellidos, fecha de nacimiento, DNI y email opcional).
- Pestaña **Implantes**: alta, modificación y eliminación de implantes. El fabricante y el ciudadano
  propietario se eligen con JComboBox que se cargan desde sus tablas, y el tipo (Neural, Corporal u
  Ocular) con el enum `TiposImplante`. La tabla muestra el nombre del fabricante y del ciudadano
  gracias a un `inner join`, y se actualiza cuando se modifica un fabricante o un ciudadano.

## Requisitos para ejecutar

- MySQL encendido en `localhost:3306` con el usuario `root`.
- La contraseña de `root` se indica, de momento, en el constructor de `gui.Modelo`.
- La base de datos `neocity` debe existir: de momento se crea ejecutando `basedatos_java.sql` a mano.
