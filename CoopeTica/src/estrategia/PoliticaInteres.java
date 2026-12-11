package estrategia;

/**
 * Interfaz que define el contrato para el cálculo de intereses en los préstamos.
 * Implementa el patrón Estrategia.
 */
public interface PoliticaInteres {

    /**
     * Calcula el monto total a pagar (capital + intereses) según la política aplicada.
     *
     * @param montoPrincipal Monto solicitado del préstamo.
     * @param plazoMeses     Plazo del préstamo en meses.
     * @return Monto total con intereses incluidos.
     */
    double calcularMontoTotal(double montoPrincipal, int plazoMeses);

    /**
     * Devuelve el nombre descriptivo de la política de interés.
     *
     * @return Nombre de la estrategia.
     */
    String getNombrePolitica();
}