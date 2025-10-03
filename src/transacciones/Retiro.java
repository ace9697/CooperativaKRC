package transacciones;
import modelo.Cuenta;
import modelo.InsufficientFundsException;

public class Retiro implements Transaccion {
    private Cuenta cuenta;
    private double monto;

    public Retiro(Cuenta cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() throws InsufficientFundsException {
        cuenta.retirar(monto);
    }

    @Override
    public double getMonto() {
        return monto;
    }

    @Override
    public String getDescripcion() {
        return String.format("Retiro de %s: %.2f", cuenta.getNumeroCuenta(), monto);
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}
