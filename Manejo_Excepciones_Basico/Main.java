package Manejo_Excepciones_Basico;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Ingresar un número entero
            System.out.print("Ingrese un número entero para dividir 100: ");
            String input = scanner.nextLine();

            // Posible NumberFormatException si se ingresa texto
            int numero = Integer.parseInt(input);

            // Posible ArithmeticException si el número es 0
            int resultadoEntero = 100 / numero;

            // Se formatea a double para cumplir con la salida esperada
            System.out.println("Resultado: " + (double) resultadoEntero);

        } catch (ArithmeticException e) {
            // Salida esperada para división por cero
            System.out.println("No se puede dividir por cero");
        } catch (NumberFormatException e) {
            // Salida esperada para entrada de texto
            System.out.println("Debe ingresar un número válido");
        } finally {
            // Se ejecuta siempre al final
            System.out.println("Programa finalizado correctamente");
            scanner.close();
        }
    }
}
