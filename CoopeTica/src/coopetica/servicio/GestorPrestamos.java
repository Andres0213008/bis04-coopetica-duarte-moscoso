
package coopetica.servicio;

import coopetica.modelo.Prestamo;
import coopetica.modelo.Cuota;
import coopetica.estrategia.PoliticaInteres;
import java.time.LocalDate;
import java.util.ArrayList;

public class GestorPrestamos {

    private ArrayList<Prestamo> prestamos;

    public GestorPrestamos() {
        prestamos = new ArrayList<>();
    }

    public void registrarPrestamo(Prestamo prestamo) {

        if (prestamo == null) {
            throw new IllegalArgumentException("El préstamo no puede ser nulo.");
        }

        if (buscarPorCodigo(prestamo.getCodigoPrestamo()) != null) {
            throw new IllegalArgumentException("El código ya existe.");
        }

        if (tienePrestamoActivo(prestamo.getCedulaAsociado())) {
            throw new IllegalArgumentException(
                "El asociado ya tiene un préstamo activo."
            );
        }

        generarCuotas(prestamo);

        prestamos.add(prestamo);
    }

    private void generarCuotas(Prestamo prestamo) {

        double total = prestamo.calcularMontoTotal();
        double montoCuota = total / prestamo.getPlazoMeses();

        for (int i = 1; i <= prestamo.getPlazoMeses(); i++) {

            LocalDate fecha = LocalDate.now().plusMonths(i);

            double monto = montoCuota;

            if (i == prestamo.getPlazoMeses()) {
                monto = total - montoCuota * (prestamo.getPlazoMeses() - 1);
            }

            prestamo.agregarCuota(
                new Cuota(i, monto, fecha)
            );
        }
    }

    public Prestamo buscarPorCodigo(String codigo) {

        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCodigoPrestamo().equals(codigo)) {
                return prestamo;
            }
        }

        return null;
    }

    public boolean tienePrestamoActivo(String cedula) {

        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCedulaAsociado().equals(cedula)
                    && prestamo.isActivo()) {
                return true;
            }
        }

        return false;
    }

    public void anularPrestamo(String codigo) {

        Prestamo prestamo = buscarPorCodigo(codigo);

        if (prestamo == null) {
            throw new IllegalArgumentException("Préstamo no encontrado.");
        }

        prestamo.anular();
    }

    public void registrarPago(String codigo, int numeroCuota) {

        Prestamo prestamo = buscarPorCodigo(codigo);

        if (prestamo == null) {
            throw new IllegalArgumentException("Préstamo no encontrado.");
        }

        if (!prestamo.isActivo()) {
            throw new IllegalStateException("El préstamo no está activo.");
        }

        prestamo.registrarPago(numeroCuota);
    }

    public ArrayList<Prestamo> listarPrestamos() {
        return new ArrayList<>(prestamos);
    }

    public ArrayList<Prestamo> listarPorAsociado(String cedula) {

        ArrayList<Prestamo> resultado = new ArrayList<>();

        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCedulaAsociado().equals(cedula)) {
                resultado.add(prestamo);
            }
        }

        return resultado;
    }

    public int cantidadPrestamos() {
        return prestamos.size();
    }
}
