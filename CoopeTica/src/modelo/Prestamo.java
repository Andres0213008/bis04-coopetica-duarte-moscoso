package modelo;

import estrategia.PoliticaInteres;

/**
 * Representa un préstamo otorgado a un asociado de CoopeTica R.L.
 * Delega el cálculo de intereses a una implementación de PoliticaInteres.
 */
public class Prestamo {

    private String codigoPrestamo;
    private String cedulaAsociado;
    private double montoPrincipal;
    private int plazoMeses;
    private double saldoPendiente;
    private PoliticaInteres politicaInteres;

    public Prestamo(String codigoPrestamo, String cedulaAsociado, double montoPrincipal,
                    int plazoMeses, PoliticaInteres politicaInteres) {
        this.codigoPrestamo = codigoPrestamo;
        this.cedulaAsociado = cedulaAsociado;
        this.montoPrincipal = montoPrincipal;
        this.plazoMeses = plazoMeses;
        this.politicaInteres = politicaInteres;
        this.saldoPendiente = calcularMontoTotal();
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

    public void setPoliticaInteres(PoliticaInteres politicaInteres) {
        this.politicaInteres = politicaInteres;
        this.saldoPendiente = calcularMontoTotal();
    }

    public double calcularMontoTotal() {
        if (politicaInteres == null || plazoMeses <= 0) {
            return montoPrincipal;
        }
        return politicaInteres.calcularMontoTotal(montoPrincipal, plazoMeses);
    }

    public double calcularCuotaMensual() {
        if (plazoMeses <= 0) {
            return 0;
        }
        return calcularMontoTotal() / plazoMeses;
    }

    public boolean abonar(double monto) {
        if (monto > 0 && monto <= saldoPendiente) {
            saldoPendiente -= monto;
            return true;
        }
        return false;
    }
}