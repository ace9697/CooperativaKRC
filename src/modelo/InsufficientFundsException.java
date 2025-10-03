package modelo;
/**
 * Excepción chequeada que representa intento de retiro cuando no hay fondos suficientes.
 * La usamos para forzar un manejo explícito (try/catch) en puntos sensibles.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
