
package coopetica.servicio;

import coopetica.modelo.Cuenta;
import coopetica.modelo.Asociado;
import java.util.ArrayList;

public class GestorCuentas {

    private ArrayList<Cuenta> cuentas;

    public GestorCuentas() {
        cuentas = new ArrayList<>();
    }

    public void registrarCuenta(Cuenta cuenta) {

        if (cuenta == null) {
            throw new IllegalArgumentException(
                "La cuenta no puede ser nula."
            );
        }

        if (buscarPorNumero(cuenta.getNumeroCuenta()) != null) {
            throw new IllegalArgumentException(
                "Ya existe una cuenta con ese número."
            );
        }

        cuentas.add(cuenta);
    }

    public Cuenta buscarPorNumero(String numero) {

        for (Cuenta cuenta : cuentas) {
            if (cuenta.getNumeroCuenta().equals(numero)) {
                return cuenta;
            }
        }

        return null;
    }

    public ArrayList<Cuenta> listarCuentas() {
        return new ArrayList<>(cuentas);
    }

    public ArrayList<Cuenta> listarPorAsociado(String cedula) {

        ArrayList<Cuenta> resultado = new ArrayList<>();

        for (Cuenta cuenta : cuentas) {
            if (cuenta.getCedulaAsociado().equals(cedula)) {
                resultado.add(cuenta);
            }
        }

        return resultado;
    }

    public void depositar(String numero, double monto) {

        Cuenta cuenta = buscarPorNumero(numero);

        if (cuenta == null) {
            throw new IllegalArgumentException(
                "La cuenta no existe."
            );
        }

        cuenta.depositar(monto);
    }

    public void retirar(String numero, double monto) {

        Cuenta cuenta = buscarPorNumero(numero);

        if (cuenta == null) {
            throw new IllegalArgumentException(
                "La cuenta no existe."
            );
        }

        cuenta.retirar(monto);
    }

    public int cantidadCuentas() {
        return cuentas.size();
    }
}
