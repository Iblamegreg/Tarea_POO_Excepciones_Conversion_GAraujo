package Excepcion_Personalizada;

class Estudiante {
    private String nombre;
    private int edad;
    private double promedio;

    // Lanzar excepción desde el constructor si la edad < 0 o > 120
    public Estudiante(String nombre, int edad, double promedio) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException(edad, "La edad " + edad + " no es válida");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
    }

    @Override
    public String toString() {
        return "Estudiante: " + nombre + " | Edad: " + edad + " | Promedio: " + promedio;
    }
}