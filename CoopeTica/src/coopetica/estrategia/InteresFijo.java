
package coopetica.estrategia;

public class InteresFijo implements PoliticaInteres {

    private double tasaMensual;

    public InteresFijo(double tasaMensual) {
        if (tasaMensual < 0) {
            throw new IllegalArgumentException(
                "La tasa no puede ser negativa."
            );
        }

        this.tasaMensual = tasaMensual;
    }

    @Override
    public double calcularInteres(double montoPrincipal, int plazoMeses) {
        if (montoPrincipal <= 0 || plazoMeses <= 0) {
            throw new IllegalArgumentException(
                "El monto y el plazo deben ser positivos."
            );
        }

        return montoPrincipal * (tasaMensual / 100) * plazoMeses;
    }

    @Override
    public String getNombre() {
        return "Interés fijo";
    }

    public double getTasaMensual() {
        return tasaMensual;
    }
}
