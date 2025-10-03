package modelo;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Socio {private String nombre;
    private String cedula;
    private List<Cuenta> cuentas;

    public Socio(String nombre, String cedula) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.cuentas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public List<Cuenta> getCuentas() {
        return cuentas;
    }

    /**
     * Abre una cuenta de ahorros para el socio validando que no exista el número de cuenta en sus cuentas.
     */
    public CuentaAhorros abrirCuentaAhorros(String numeroCuenta, double saldoInicial, double tasaInteres) throws DuplicateAccountException {
        Optional<Cuenta> opt = cuentas.stream().filter(c -> c.getNumeroCuenta().equals(numeroCuenta)).findFirst();
        if (opt.isPresent()) {
            throw new DuplicateAccountException("El número de cuenta ya existe para este socio: " + numeroCuenta);
        }
        CuentaAhorros ca = new CuentaAhorros(numeroCuenta, saldoInicial, tasaInteres);
        cuentas.add(ca);
        return ca;
    }

    public Optional<Cuenta> buscarCuenta(String numeroCuenta) {
        return cuentas.stream().filter(c -> c.getNumeroCuenta().equals(numeroCuenta)).findFirst();
    }

    @Override
    public String toString() {
        return String.format("Socio[%s - %s] -> %d cuentas", nombre, cedula, cuentas.size());
    }
}

