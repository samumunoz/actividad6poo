# UNIVERSIDAD NACIONAL DE COLOMBIA

**Asignatura:** Programación Orientada a Objetos (2026-2S)  
**Actividad:** Actividad 6 - Interfaz Gráfica y Archivos de Texto (CRUD)  
**Estudiante:** Samuel Muñoz del Río  
**Docente:** Walter Hugo Arboleda Mazo  

## Descripción
Aplicación de escritorio desarrollada en Java (Swing) que implementa las operaciones **Create**, **Read**, **Update** y **Delete** sobre un archivo de texto plano (`friendsContact.txt`) mediante `RandomAccessFile` para la gestión de contactos (nombre y número telefónico).

## Estructura del proyecto
* `src/Contactos/Contacto.java`: Modelo que representa la entidad contacto.
* `src/Contactos/GestorContactos.java`: Clase encargada de las operaciones CRUD sobre `friendsContact.txt`.
* `src/Contactos/VentanaPrincipal.java`: Interfaz gráfica con el formulario y botones `Create`, `Read`, `Update`, `Delete` y `Clear`.
* `src/Contactos/Principal.java`: Punto de entrada de la aplicación.
