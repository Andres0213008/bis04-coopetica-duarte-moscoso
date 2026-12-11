package servicio;

import java.util.ArrayList;
import java.util.List;
import modelo.Cuenta;
import modelo.Prestamo;

/**
 * Servicio encargado de gestionar las cuentas y préstamos de los asociados.
 */
public class GestorCuentasPrestamos {

    private final List<Cuenta> cuentas = new ArrayList<>();
    private final List<Prestamo> prestamos = new ArrayList<>();

    public void registrarCuenta(Cuenta cuenta) {
        if (cuenta != null && buscarCuenta(cuenta.getNumeroCuenta()) == null) {
            cuentas.add(cuenta);
        }
    }

    public Cuenta buscarCuenta(String numeroCuenta) {
        if (numeroCuenta == null) {
            return null;
        }
        for (Cuenta c : cuentas) {
            if (numeroCuenta.equals(c.getNumeroCuenta())) {
                return c;
            }
        }
        return null;
    }

    public List<Cuenta> listarCuentas() {
        return new ArrayList<>(cuentas);
    }

    public boolean depositar(String numeroCuenta, double monto) {
        Cuenta cuenta = buscarCuenta(numeroCuenta);
        if (cuenta != null && monto > 0) {
            cuenta.depositar(monto);
            return true;
        }
        return false;
    }

    public boolean retirar(String numeroCuenta, double monto) {
        Cuenta cuenta = buscarCuenta(numeroCuenta);
        if (cuenta != null) {
            return cuenta.retirar(monto);
        }
        return false;
    }

    public boolean transferir(String cuentaOrigen, String cuentaDestino, double monto) {
        if (cuentaOrigen == null || cuentaDestino == null || cuentaOrigen.equals(cuentaDestino) || monto <= 0) {
            return false;
        }
        Cuenta origen = buscarCuenta(cuentaOrigen);
        Cuenta destino = buscarCuenta(cuentaDestino);
        if (origen == null || destino == null) {
            return false;
        }
        if (origen.retirar(monto)) {
            destino.depositar(monto);
            return true;
        }
        return false;
    }

    public void registrarPrestamo(Prestamo prestamo) {
        if (prestamo != null && buscarPrestamo(prestamo.getCodigoPrestamo()) == null) {
            prestamos.add(prestamo);
        }
    }

    public Prestamo buscarPrestamo(String codigoPrestamo) {
        if (codigoPrestamo == null) {
            return null;
        }
        for (Prestamo p : prestamos) {
            if (codigoPrestamo.equals(p.getCodigoPrestamo())) {
                return p;
            }
        }
        return null;
    }

    public List<Prestamo> listarPrestamos() {
        return new ArrayList<>(prestamos);
    }

    public boolean abonarPrestamo(String codigoPrestamo, double monto) {
        Prestamo prestamo = buscarPrestamo(codigoPrestamo);
        if (prestamo != null) {
            return prestamo.abonar(monto);
        }
        return false;
    }
}