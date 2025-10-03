package app;

import modelo.Socio;
import modelo.CuentaAhorros;
import modelo.DuplicateAccountException;
import modelo.InsufficientFundsException;
import transacciones.Deposito;
import transacciones.Retiro;
import transacciones.Transaccion;

public class MainApp {

    public static void main(String[] args) {
        Cooperativa coop = new Cooperativa("CoopRKC");

        // Registrar socios
        Socio s1 = new Socio("María Pérez", "10370142");
        Socio s2 = new Socio("Carlos Gómez", "10340222");
        Socio s3 = new Socio("Ana Rodríguez", "10961503");
        coop.registrarSocio(s1);
        coop.registrarSocio(s2);
        coop.registrarSocio(s3);

        // Abrir cuentas de ahorro
        try {
            CuentaAhorros c1 = s1.abrirCuentaAhorros("A-0001", 300000.0, 0.03);
            CuentaAhorros c2 = s1.abrirCuentaAhorros("A-0002", 800000.0, 0.035);
            CuentaAhorros c3 = s2.abrirCuentaAhorros("B-1001", 1200000.0, 0.04);
            CuentaAhorros c4 = s3.abrirCuentaAhorros("C-2001", 450000.0, 0.025);

            // Intentar abrir cuenta duplicada (debe lanzar excepción)
            try {
                s1.abrirCuentaAhorros("A-0001", 10000.0, 0.02);
            } catch (DuplicateAccountException dae) {
                System.out.println("Error al abrir cuenta: " + dae.getMessage());
            }

            // Realizar algunas transacciones a través de objetos Transaccion y registrarlas en la cooperativa
            Transaccion t1 = new Deposito(c1, 50000.0);
            Transaccion t2 = new Retiro(c2, 100000.0);
            Transaccion t3 = new Retiro(c4, 600000.0); // intento de retiro con saldo insuficiente

            // Ejecutar y registrar (la función maneja internamente excepciones)
            ejecutarYRegistrar(coop, t1);
            ejecutarYRegistrar(coop, t2);
            ejecutarYRegistrar(coop, t3);

            // Aplicar interés a cuentas de ahorro (por ejemplo 0.5 años)
            c1.aplicarInteres(0.5);
            c2.aplicarInteres(1.0);
            c3.aplicarInteres(0.25);

            // Mostrar listado de socios (POO: encapsulación -> usar getters)
            coop.listarSocios();

            // Programación funcional: listar nombres (map + forEach)
            coop.listarNombresSocios();

            // Filtrar cuentas con saldo mayor a $500_000
            coop.cuentasConSaldoMayorADouble(500000.0);

            // Calcular total de dinero en la cooperativa usando reduce()
            double total = coop.totalSaldos();
            System.out.printf("Total de dinero en la cooperativa: %.2f%n", total);

            // Mostrar ledger de transacciones registradas
            System.out.println("--- Ledger de transacciones ---");
            if (coop.getLedger().isEmpty()) {
                System.out.println("(Ledger vacío)");
            } else {
                coop.getLedger().forEach(t -> System.out.println(t.getDescripcion() + " | Monto: " + t.getMonto()));
            }

        } catch (DuplicateAccountException e) {
            System.err.println("Error general al abrir cuenta: " + e.getMessage());
        }
    }

    /**
     * Ejecuta la transacción y la registra en la cooperativa solo si se ejecutó con éxito.
     * Maneja internamente InsufficientFundsException para no propagarla al main.
     */
    private static void ejecutarYRegistrar(Cooperativa coop, Transaccion t) {
        try {
            t.ejecutar();
            coop.registrarTransaccion(t);
            System.out.println("Transacción ejecutada: " + t.getDescripcion());
        } catch (InsufficientFundsException ife) {
            System.out.println("Gestión de error al ejecutar transacción: " + ife.getMessage());
        } catch (Exception ex) {
            System.out.println("Error ejecutando transacción: " + ex.getMessage());
        }
    }
}


