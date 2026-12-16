
package coopetica.servicio;

import coopetica.modelo.Sucursal;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Administra las sucursales de CoopeTica.
 */
public class GestorSucursales {

    private ArrayList<Sucursal> sucursales;

    public GestorSucursales() {
        sucursales = new ArrayList<>();
    }

    public void registrarSucursal(Sucursal sucursal) {

        if (sucursal == null) {
            throw new IllegalArgumentException(
                    "La sucursal no puede ser nula.");
        }

        if (buscarPorCodigo(sucursal.getCodigo()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe una sucursal con ese código.");
        }

        sucursales.add(sucursal);
    }

    public Sucursal buscarPorCodigo(String codigo) {

        Iterator<Sucursal> iterador = sucursales.iterator();

        while (iterador.hasNext()) {
            Sucursal sucursal = iterador.next();

            if (sucursal.getCodigo().equals(codigo)) {
                return sucursal;
            }
        }

        return null;
    }

    public ArrayList<Sucursal> listarSucursales() {
        return new ArrayList<>(sucursales);
    }

    public int cantidadSucursales() {
        return sucursales.size();
    }
}
