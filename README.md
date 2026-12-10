# Sistema de Gestión de Biblioteca Escolar

**Universidad:** Hermanos Saiz Montes de Oca
**Carrera:** Ingeniería Informática
**Asignatura:** Estructuras de Datos
**Autor:** Kendry Díaz Padrón
**Fecha:** 2026

## Descripción
Sistema que controla el catálogo de libros, los préstamos, las reservas, las devoluciones y las multas de una biblioteca escolar. Resuelve el problema de los préstamos anotados en libreta, la falta de control de disponibilidad y la ausencia de un orden justo en las reservas.

## Estructuras de datos usadas
- **Lista doblemente enlazada:** catálogo de libros, lectores y préstamos activos. Operaciones: insertar, eliminar, buscar, recorrer.
- **Pila:** últimas devoluciones (LIFO). Operaciones: push, pop, peek, estaVacia.
- **Cola:** reservas de cada libro por orden de solicitud (FIFO). Operaciones: encolar, desencolar, frente, estaVacia.
- **Recursividad:** búsqueda recursiva de libros por título o autor, y suma recursiva de multas pendientes de un lector.

## Declaración de uso de Inteligencia Artificial
Durante el desarrollo de este proyecto, utilicé herramientas de Inteligencia Artificial (IA) como asistente técnico de apoyo. La IA me ayudó principalmente a organizar la estructura de carpetas, a resolver dudas de sintaxis en Java y a dar formato al presente documento.

Sin embargo, quiero dejar constancia de que la lógica de programación fue implementada, revisada y comprendida por mi persona. Los punteros de la Lista Doblemente Enlazada, el manejo de nodos en la Pila (LIFO) y la Cola (FIFO), así como el diseño y las pruebas de los casos base de las funciones recursivas, fueron probados paso a paso en consola (CMD) hasta garantizar que el programa compilara, ejecutara y manejara correctamente las estructuras vacías y los datos inválidos.

## Instrucciones de ejecución
1. Tener JDK 11 o superior instalado.
2. Compilar:


