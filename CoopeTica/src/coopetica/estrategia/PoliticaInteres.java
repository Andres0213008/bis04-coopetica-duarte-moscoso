
package coopetica.estrategia;

public interface PoliticaInteres {

    double calcularInteres(double montoPrincipal, int plazoMeses);

    String getNombre();
}
