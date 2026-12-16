
package coopetica.servicio;

import coopetica.modelo.Asociado;
import coopetica.modelo.Aporte;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Administra los depósitos, retiros y saldos de aportes.
 */
public class GestorAportes {

    private ArrayList<Aporte> movimientos;
    private HashMap<String, Double> saldos;
    private int contador;

    public GestorAportes() {
        movimientos = new ArrayList<>();
        saldos = new HashMap<>();
        contador = 1;
    }

    public Aporte depositar(Asociado asociado, double monto) {

        validarMovimiento(asociado, monto);

        String cedula = asociado.getCedula();

        double saldoActual = saldos.getOrDefault(cedula, 0.0);
        double nuevoSaldo = saldoActual + monto;

        Aporte aporte = new Aporte(
                generarCodigo(), asociado, monto, LocalDate.now());

        saldos.put(cedula, nuevoSaldo);
        movimientos.add(aporte);

        return aporte;
    }

    public Aporte retirar(Asociado asociado, double monto) {

        validarMovimiento(asociado, monto);

        String cedula = asociado.getCedula();

        double saldoActual = saldos.getOrDefault(cedula, 0.0);

        if (monto > saldoActual) {
            throw new IllegalArgumentException(
                    "No hay saldo suficiente para realizar el retiro.");
        }

        Aporte aporte = new Aporte(
                generarCodigo(), asociado, -monto, LocalDate.now());

        saldos.put(cedula, saldoActual - monto);
        movimientos.add(aporte);

        return aporte;
    }

    private void validarMovimiento(Asociado asociado, double monto) {

        if (asociado == null) {
            throw new IllegalArgumentException(
                    "El asociado no puede ser nulo.");
        }

        if (monto <= 0) {
            throw new IllegalArgumentException(
                    "El monto debe ser mayor que cero.");
        }
    }

    private String generarCodigo() {
        return "APO-" + contador++;
    }

    public double consultarSaldo(Asociado asociado) {

        if (asociado == null) {
            throw new IllegalArgumentException(
                    "El asociado no puede ser nulo.");
        }

        return saldos.getOrDefault(asociado.getCedula(), 0.0);
    }

    public ArrayList<Aporte> listarMovimientos() {
        return new ArrayList<>(movimientos);
    }

    public ArrayList<Aporte> listarMovimientosPorAsociado(
            Asociado asociado) {

        ArrayList<Aporte> resultado = new ArrayList<>();

        if (asociado == null) {
            return resultado;
        }

        for (Aporte aporte : movimientos) {
            if (aporte.getAsociado().equals(asociado)) {
                resultado.add(aporte);
            }
        }

        return resultado;
    }
}
