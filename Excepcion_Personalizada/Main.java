package Excepcion_Personalizada;

public class Main {
    public static void main(String[] args) {
        try {
            // Crear al menos 3 estudiantes (uno con edad inválida)
            Estudiante est1 = new Estudiante("Ana", 20, 9.5);
            System.out.println("Registrado: " + est1);

            Estudiante est2 = new Estudiante("Luis", 25, 8.0);
            System.out.println("Registrado: " + est2);

            // Este estudiante generará la excepción EdadInvalidaException
            Estudiante est3 = new Estudiante("Carlos", 130, 7.5);
            System.out.println("Registrado: " + est3);

        } catch (EdadInvalidaException e) {
            // Manejar la excepción y mostrar error
            System.err.println("Error de Registro: " + e.getMessage());
        }
    }
}
