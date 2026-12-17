
package coopetica.modelo;

import java.time.LocalDate;

public class Cuota {

    private int numeroCuota;
    private double monto;
    private LocalDate fechaVencimiento;
    private boolean pagada;
    private boolean anulada;

    public Cuota(int numeroCuota, double monto, LocalDate fechaVencimiento) {

        if (numeroCuota <= 0) {
            throw new IllegalArgumentException("Número de cuota inválido.");
        }

        if (monto <= 0) {
            throw new IllegalArgumentException("El monto debe ser positivo.");
        }

        if (fechaVencimiento == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }

        this.numeroCuota = numeroCuota;
        this.monto = monto;
        this.fechaVencimiento = fechaVencimiento;
        this.pagada = false;
        this.anulada = false;
    }

    public int getNumeroCuota() {
        return numeroCuota;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    public boolean isPagada() {
        return pagada;
    }

    public boolean isAnulada() {
        return anulada;
    }

    public void marcarComoPagada() {
        if (anulada) {
            throw new IllegalStateException("La cuota está anulada.");
        }

        if (pagada) {
            throw new IllegalStateException("La cuota ya está pagada.");
        }

        pagada = true;
    }

    public void anular() {
        if (!pagada) {
            anulada = true;
        }
    }

    @Override
    public String toString() {
        return "Cuota " + numeroCuota
                + " | Monto: " + monto
                + " | Vencimiento: " + fechaVencimiento
                + " | Estado: " + (anulada ? "ANULADA" : pagada ? "PAGADA" : "PENDIENTE");
    }
}
