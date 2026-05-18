package Excepcion_Personalizada;

// Clase EdadInvalidaException que extienda Exception
class EdadInvalidaException extends Exception {
    // Atributo requerido
    private int edadIngresada;

    public EdadInvalidaException(int edadIngresada, String mensaje) {
        super(mensaje); // Mensaje descriptivo
        this.edadIngresada = edadIngresada;
    }

    public int getEdadIngresada() {
        return edadIngresada;
    }
}
