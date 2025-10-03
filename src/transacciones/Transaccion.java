package transacciones;

public interface Transaccion {
    void ejecutar() throws Exception; // puede lanzar excepciones (ej. fondos insuficientes)
    double getMonto();
    String getDescripcion();
}
