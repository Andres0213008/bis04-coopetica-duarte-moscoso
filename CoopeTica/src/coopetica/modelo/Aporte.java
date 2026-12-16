
package coopetica.modelo;

import java.time.LocalDate;

/**
 * Representa un movimiento económico realizado por un asociado.
 * Un monto positivo representa un depósito y uno negativo un retiro.
 */
public class Aporte {

    private final String codigo;
    private final Asociado asociado;
    private final double monto;
    private final LocalDate fecha;

    public Aporte(String codigo, Asociado asociado,
                  double monto, LocalDate fecha) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código es obligatorio.");
        }

        if (monto == 0) {
            throw new IllegalArgumentException("El monto no puede ser cero.");
        }

        if (asociado == null) {
            throw new IllegalArgumentException("El asociado no puede ser nulo.");
        }

        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }

        this.codigo = codigo;
        this.asociado = asociado;
        this.monto = monto;
        this.fecha = fecha;
    }

    public String getCodigo() {
        return codigo;
    }

    public Asociado getAsociado() {
        return asociado;
    }

    public double getMonto() {
        return monto;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public boolean esDeposito() {
        return monto > 0;
    }

    public boolean esRetiro() {
        return monto < 0;
    }

    @Override
    public String toString() {
        return "Movimiento: " + codigo
                + " | Asociado: " + asociado.getNombre()
                + " | Tipo: " + (esDeposito() ? "DEPÓSITO" : "RETIRO")
                + " | Monto: " + Math.abs(monto)
                + " | Fecha: " + fecha;
    }
}
