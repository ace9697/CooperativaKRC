package modelo;

public class CuentaAhorros extends Cuenta {
    private double tasaInteresAnual; // en porcentaje

    public CuentaAhorros(String numeroCuenta, double saldoInicial, double tasaInteres) {
        super(numeroCuenta,  saldoInicial);
        this.tasaInteresAnual = tasaInteres;
    }

    public double getTasaInteresAnual() {
        return tasaInteresAnual;
    }

    public void aplicarInteres(double periodosEnAnios) {
        if (periodosEnAnios <= 0) return;
        double interes = saldo * tasaInteresAnual * periodosEnAnios;
        depositar(interes); // reutiliza lógica de depósito para sumar interés y registrar la operación
        operaciones.add("Interés aplicado: " + interes);
    }

    @Override
    public String toString() {
        return String.format("CuentaAhorros[%s] - Saldo: %.2f - Tasa: %.2f%%", numeroCuenta, saldo, tasaInteresAnual * 100);
    }
}

