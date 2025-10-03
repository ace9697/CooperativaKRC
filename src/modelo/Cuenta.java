package modelo;
import java.util.ArrayList;
import java.util.List;
public class Cuenta {
    protected String numeroCuenta;
    protected double saldo;
    protected List<String> operaciones; // descripción simple de transacciones

    public Cuenta(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
        this.operaciones = new ArrayList<>();
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) throw new IllegalArgumentException("El monto de depósito debe ser positivo");
        saldo += monto;
        operaciones.add("Depósito: " + monto);
    }

    public void retirar(double monto) throws InsufficientFundsException {
        if (monto <= 0) throw new IllegalArgumentException("El monto de retiro debe ser positivo");
        if (saldo < monto) throw new InsufficientFundsException("Saldo insuficiente. Saldo actual: " + saldo + ", intento retirar: " + monto);
        saldo -= monto;
        operaciones.add("Retiro: " + monto);
    }

    public List<String> getOperaciones() {
        return operaciones;
    }

    @Override
    public String toString() {
        return String.format("Cuenta[%s] - Saldo: %.2f", numeroCuenta, saldo);
    }
}
