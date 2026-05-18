package Integracion_Final;

import java.util.Scanner;

public class Main {

    // Método de conversión que lanza la excepción
    public static double convertir(String monedaOrigen, String monedaDestino, double cantidad)
            throws MonedaNoSoportadaException {

        // Estandarizamos a mayúsculas para evitar errores
        monedaOrigen = monedaOrigen.toUpperCase();
        monedaDestino = monedaDestino.toUpperCase();

        // Tasas de cambio hardcodeadas (Aproximaciones EUR <-> USD)
        if (monedaOrigen.equals("USD") && monedaDestino.equals("EUR")) {
            return cantidad * 0.92;
        } else if (monedaOrigen.equals("EUR") && monedaDestino.equals("USD")) {
            return cantidad * 1.09;
        } else {
            // Lanza excepción si las monedas no son USD o EUR
            throw new MonedaNoSoportadaException("Conversión de " + monedaOrigen + " a " + monedaDestino + " no está soportada");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingrese moneda de origen (USD / EUR): ");
            String origen = scanner.nextLine();

            System.out.print("Ingrese moneda de destino (USD / EUR): ");
            String destino = scanner.nextLine();

            // Leer la cantidad como String
            System.out.print("Ingrese la cantidad a convertir: ");
            String cantString = scanner.nextLine();

            // Conversión a double que puede lanzar NumberFormatException
            double cantidad = Double.parseDouble(cantString);

            double resultado = convertir(origen, destino, cantidad);

            // Imprimir con exactamente 2 decimales
            System.out.println("Resultado de la conversión: " + String.format("%.2f", resultado));

        } catch (NumberFormatException e) {
            System.err.println("Error: La cantidad ingresada debe ser un número válido");
        } catch (MonedaNoSoportadaException e) {
            System.err.println("Error de Moneda: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Operación finalizada");
        }
    }
}
