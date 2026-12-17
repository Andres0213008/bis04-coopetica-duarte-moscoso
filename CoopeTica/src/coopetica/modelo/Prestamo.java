
package coopetica.modelo;

import coopetica.estrategia.PoliticaInteres;
import java.util.ArrayList;

public class Prestamo {

    private String codigoPrestamo;
    private String cedulaAsociado;
    private double montoPrincipal;
    private int plazoMeses;
    private double saldoPendiente;
    private PoliticaInteres politicaInteres;
    private boolean activo;
    private ArrayList<Cuota> cuotas;

    public Prestamo(String codigoPrestamo, String cedulaAsociado,
                    double montoPrincipal, int plazoMeses,
                    PoliticaInteres politicaInteres) {

        if (codigoPrestamo == null || codigoPrestamo.trim().isEmpty())
            throw new IllegalArgumentException("Código inválido.");

        if (cedulaAsociado == null || cedulaAsociado.trim().isEmpty())
            throw new IllegalArgumentException("Cédula inválida.");

        if (montoPrincipal <= 0 || plazoMeses <= 0)
            throw new IllegalArgumentException("Monto y plazo deben ser positivos.");

        if (politicaInteres == null)
            throw new IllegalArgumentException("La política de interés es obligatoria.");

        this.codigoPrestamo = codigoPrestamo;
        this.cedulaAsociado = cedulaAsociado;
        this.montoPrincipal = montoPrincipal;
        this.plazoMeses = plazoMeses;
        this.politicaInteres = politicaInteres;
        this.saldoPendiente = calcularMontoTotal();
        this.activo = true;
        this.cuotas = new ArrayList<>();
    }

    public double calcularMontoTotal() {
        return montoPrincipal
                + politicaInteres.calcularInteres(montoPrincipal, plazoMeses);
    }

    public void agregarCuota(Cuota cuota) {
        if (cuota == null)
            throw new IllegalArgumentException("La cuota no puede ser nula.");

        cuotas.add(cuota);
    }

    public void registrarPago(int numeroCuota) {
        for (Cuota cuota : cuotas) {
            if (cuota.getNumeroCuota() == numeroCuota) {
                if (cuota.isPagada() || cuota.isAnulada())
                    throw new IllegalStateException("La cuota no está disponible.");

                if (cuota.getMonto() > saldoPendiente)
                    throw new IllegalArgumentException("El monto supera el saldo pendiente.");

                cuota.marcarComoPagada();
                saldoPendiente -= cuota.getMonto();

                if (saldoPendiente <= 0.000001) {
                    saldoPendiente = 0;
                    activo = false;
                }
                return;
            }
        }

        throw new IllegalArgumentException("No existe esa cuota.");
    }

    public void anular() {
        activo = false;

        for (Cuota cuota : cuotas) {
            cuota.anular();
        }
    }

    public String getCodigoPrestamo() {
        return codigoPrestamo;
    }

    public String getCedulaAsociado() {
        return cedulaAsociado;
    }

    public double getMontoPrincipal() {
        return montoPrincipal;
    }

    public int getPlazoMeses() {
        return plazoMeses;
    }

    public double getSaldoPendiente() {
        return saldoPendiente;
    }

    public PoliticaInteres getPoliticaInteres() {
        return politicaInteres;
    }

    public boolean isActivo() {
        return activo;
    }

    public ArrayList<Cuota> getCuotas() {
        return new ArrayList<>(cuotas);
    }
}
