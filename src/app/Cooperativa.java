package app;

import modelo.Socio;
import transacciones.Transaccion;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import modelo.Cuenta;

public class Cooperativa {
    private String nombre;
    private List<Socio> socios;
    private List<Transaccion> ledger; // registro de todas las transacciones

    public Cooperativa(String nombre) {
        this.nombre = nombre;
        this.socios = new ArrayList<>();
        this.ledger = new ArrayList<>();
    }

    public void registrarSocio(Socio s) {
        socios.add(s);
    }

    public List<Socio> getSocios() {
        return socios;
    }

    public List<Transaccion> getLedger() {
        return ledger;
    }

    public void registrarTransaccion(Transaccion t) {
        ledger.add(t);
    }

    public Optional<Socio> buscarPorCedula(String cedula) {
        return socios.stream().filter(s -> s.getCedula().equals(cedula)).findFirst();
    }

    public void listarSocios() {
        System.out.println("--- Lista de socios ---");
        socios.forEach(System.out::println);
    }

    // Métodos funcionales requeridos:

    /**
     * Lista los nombres de todos los socios (map + forEach) utilizando programación funcional.
     */
    public void listarNombresSocios() {
        System.out.println("Nombres de socios:");
        socios.stream()
                .map(Socio::getNombre) // método de referencia
                .forEach(System.out::println);
    }

    /**
     * Filtra y muestra cuentas con saldo mayor a "umbral"
     */
    public void cuentasConSaldoMayorADouble(double umbral) {
        System.out.println("Cuentas con saldo > " + umbral + ":");
        socios.stream()
                .flatMap(s -> s.getCuentas().stream()) // aplanar
                .filter(c -> c.getSaldo() > umbral)
                .forEach(System.out::println);
    }

    /**
     * Calcula la suma total de saldos usando reduce()
     */
    public double totalSaldos() {
        return socios.stream()
                .flatMap(s -> s.getCuentas().stream())
                .map(c -> c.getSaldo())
                .reduce(0.0, Double::sum);
    }
}
