
package coopetica.servicio;

import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.util.ArrayList;

/**
 * Genera reportes de asociados y sus aportes.
 */
public class GeneradorReportes {

    private GestorAsociados gestorAsociados;
    private GestorSucursales gestorSucursales;
    private GestorAportes gestorAportes;

    public GeneradorReportes(
            GestorAsociados gestorAsociados,
            GestorSucursales gestorSucursales,
            GestorAportes gestorAportes) {

        this.gestorAsociados = gestorAsociados;
        this.gestorSucursales = gestorSucursales;
        this.gestorAportes = gestorAportes;
    }

    /**
     * Genera un reporte de asociados agrupados por sucursal.
     */
    public String generarReporteAsociadosPorSucursal() {

        StringBuilder reporte = new StringBuilder();

        reporte.append("====================================\n");
        reporte.append("       REPORTE DE ASOCIADOS\n");
        reporte.append("====================================\n\n");

        ArrayList<Sucursal> sucursales =
                gestorSucursales.listarSucursales();

        for (Sucursal sucursal : sucursales) {

            reporte.append("SUCURSAL: ")
                    .append(sucursal.getNombre())
                    .append(" (")
                    .append(sucursal.getCodigo())
                    .append(")\n");

            reporte.append("------------------------------------\n");

            boolean tieneAsociados = false;

            for (Asociado asociado :
                    gestorAsociados.listarAsociados()) {

                if (asociado.getSucursal().equals(sucursal)) {

                    tieneAsociados = true;

                    reporte.append("Nombre: ")
                            .append(asociado.getNombre())
                            .append("\n");

                    reporte.append("Cédula: ")
                            .append(asociado.getCedula())
                            .append("\n");

                    reporte.append("Número de asociado: ")
                            .append(asociado.getNumeroAsociado())
                            .append("\n");

                    reporte.append("Saldo de aportes: ")
                            .append(String.format("%.2f",
                                    gestorAportes.consultarSaldo(asociado)))
                            .append("\n\n");
                }
            }

            if (!tieneAsociados) {
                reporte.append("No hay asociados registrados.\n\n");
            }
        }

        reporte.append("====================================\n");
        reporte.append("FIN DEL REPORTE\n");

        return reporte.toString();
    }
}
