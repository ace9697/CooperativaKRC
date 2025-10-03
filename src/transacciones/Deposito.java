package transacciones;
import modelo.Cuenta;

public class Deposito implements Transaccion {
    private Cuenta cuenta;
    private double monto;

    public Deposito(Cuenta cuenta, double monto) {
        this.cuenta = cuenta;
        this.monto = monto;
    }

    @Override
    public void ejecutar() {
        cuenta.depositar(monto);
    }

    @Override
    public double getMonto() {
        return monto;
    }

    @Override
    public String getDescripcion() {
        return String.format("Depósito a %s: %.2f", cuenta.getNumeroCuenta(), monto);
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}


