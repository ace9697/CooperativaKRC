package modelo;
/**
 * Excepción chequeada que indica intento de crear una cuenta con un número ya existente
 * para un mismo socio. Permite validar la integridad del dominio.
 */
public class DuplicateAccountException extends Exception {
    public DuplicateAccountException(String message) {
        super(message);
    }
}
