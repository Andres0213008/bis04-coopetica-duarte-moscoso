package estrategia;

/**
 * Política de interés preferencial para asociados con antigüedad o montos altos (0.8% mensual).
 */
public class InteresPreferencial implements PoliticaInteres {

    private static final double TASA_MENSUAL = 0.008;

    @Override
    public double calcularMontoTotal(double montoPrincipal, int plazoMeses) {
        return montoPrincipal + (montoPrincipal * TASA_MENSUAL * plazoMeses);
    }

    @Override
    public String getNombrePolitica() {
        return "Interés Preferencial (0.8% mensual)";
    }
}