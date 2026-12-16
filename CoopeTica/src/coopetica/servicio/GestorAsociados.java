
package coopetica.servicio;

import coopetica.modelo.Asociado;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Administra el registro y las consultas de asociados.
 */
public class GestorAsociados {

    private ArrayList<Asociado> asociados;

    public GestorAsociados() {
        asociados = new ArrayList<>();
    }

    public void registrarAsociado(Asociado asociado) {

        if (asociado == null) {
            throw new IllegalArgumentException("El asociado no puede ser nulo.");
        }

        if (buscarPorCedula(asociado.getCedula()) != null) {
            throw new IllegalArgumentException("Ya existe un asociado con esa cédula.");
        }

        if (buscarPorNumero(asociado.getNumeroAsociado()) != null) {
            throw new IllegalArgumentException("Ya existe ese número de asociado.");
        }

        asociados.add(asociado);
    }

    public Asociado buscarPorCedula(String cedula) {

        Iterator<Asociado> iterador = asociados.iterator();

        while (iterador.hasNext()) {
            Asociado asociado = iterador.next();

            if (asociado.getCedula().equals(cedula)) {
                return asociado;
            }
        }

        return null;
    }

    public Asociado buscarPorNumero(String numero) {

        for (Asociado asociado : asociados) {
            if (asociado.getNumeroAsociado().equals(numero)) {
                return asociado;
            }
        }

        return null;
    }

    public ArrayList<Asociado> listarAsociados() {
        return new ArrayList<>(asociados);
    }

    public int cantidadAsociados() {
        return asociados.size();
    }
}
