package estrategia;

/**
 * Política de interés estándar (1.5% mensual simple).
 */
public class InteresSimple implements PoliticaInteres {

    private static final double TASA_MENSUAL = 0.015;

    @Override
    public double calcularMontoTotal(double montoPrincipal, int plazoMeses) {
        return montoPrincipal + (montoPrincipal * TASA_MENSUAL * plazoMeses);
    }

    @Override
    public String getNombrePolitica() {
        return "Interés Estándar (1.5% mensual)";
    }
}