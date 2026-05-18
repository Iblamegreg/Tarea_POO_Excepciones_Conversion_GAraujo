package Conversion_Implicita_Explicita;

public class Main {
    public static void main(String[] args) {
        // PARTE A: Conversión implícita (Widening)
        System.out.println("--- PARTE A: Widening ");
        byte valorByte = 10;
        short valorShort = valorByte; // byte a short
        int valorInt = valorShort;    // short a int
        long valorLong = valorInt;    // int a long
        float valorFloat = valorLong; // long a float
        double valorDouble = valorFloat; // float a double

        System.out.println("byte: " + valorByte + " -> short: " + valorShort +
                " -> int: " + valorInt + " -> long: " + valorLong +
                " -> float: " + valorFloat + " -> double: " + valorDouble);

        // PARTE B: Casting explícito (Narrowing)
        System.out.println("\n--- PARTE B: Narrowing ");
        double dVal = 45.89;
        float fVal = (float) dVal;
        int iVal = (int) dVal;
        short sVal = (short) dVal;
        byte bVal = (byte) dVal;

        System.out.println("Original double: " + dVal);
        System.out.println("A float: " + fVal);
        System.out.println("A int: " + iVal + " (Se pierde la precisión decimal .89)");
        System.out.println("A short: " + sVal + " (Se trunca el decimal)");
        System.out.println("A byte: " + bVal + " (Se trunca el decimal y puede haber overflow en números grandes)");

        // PARTE C: Conversión con Strings
        System.out.println("\n--- PARTE C: Strings ");
        // String a primitivos
        int numEntero = Integer.parseInt("2024");
        double numDecimal = Double.parseDouble("98.6");
        boolean boolVal = Boolean.parseBoolean("false");

        // Primitivos a String con 3 métodos diferentes
        String str1 = String.valueOf(numEntero);        // Método 1: String.valueOf()
        String str2 = Double.toString(numDecimal);      // Método 2: ClaseEnvoltorio.toString()
        String str3 = "" + boolVal;                     // Método 3: Concatenación automática

        System.out.println("A String -> 1: " + str1 + ", 2: " + str2 + ", 3: " + str3);

        // PARTE D: Casting de objetos
        System.out.println("\n--- PARTE D: Object Casting ");
        Animal miMascota = new Perro(); // Upcasting implícito

        // Uso de instanceof para asegurar el downcasting
        if (miMascota instanceof Perro) {
            Perro miPerro = (Perro) miMascota; // Downcasting explícito
            System.out.print("Casting exitoso. Acción del perro: ");
            miPerro.ladrar();
        }
    }
}
