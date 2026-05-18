# Tarea 3: Excepciones y Conversión de Datos en Java

Este es mi repositorio para la tarea de Programación Orientada a Objetos. Aquí subí las cuatro actividades prácticas sobre cómo manejar errores para que el programa no se cuelgue y cómo cambiar los tipos de datos en Java.

## ¿Qué hay?

El código está organizado por actividad. Como es costumbre, la lógica está implementada de forma manual y directa, sin depender de librerías externas o atajos innecesarios:

* **Manejo_Excepciones_Basico.java**: División de 100 para un número ingresado por teclado. Usa try, catch y finally para atrapar errores si metes texto o intentas dividir para cero.
* **Excepcion_Personalizada.java**: Un registro de estudiantes. Tiene una excepción propia (`EdadInvalidaException`) que salta y bloquea el registro si le pasas una edad negativa o irreal.
* **Conversion_Implicita_Explicita.java**: Ejemplos de conversiones. Aquí están las conversiones automáticas, las forzadas (donde se pierden decimales), el paso de Strings a números y el casting entre objetos (con las clases Animal y Perro).
* **Integracion_Final.java**: Un conversor básico de dólares a euros y viceversa. Lanza una excepción personalizada si pides una moneda que no está soportada y maneja los errores si escribes mal la cantidad.
