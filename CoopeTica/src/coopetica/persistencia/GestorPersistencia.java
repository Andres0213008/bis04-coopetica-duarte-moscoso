
package coopetica.persistencia;

import coopetica.modelo.Asociado;
import coopetica.modelo.Aporte;
import coopetica.modelo.Sucursal;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Administra el almacenamiento de información.
 * Implementa el patrón Singleton.
 */
public class GestorPersistencia {

    private static final GestorPersistencia INSTANCIA =
            new GestorPersistencia();

    private GestorPersistencia() {
    }

    public static GestorPersistencia getInstancia() {
        return INSTANCIA;
    }

    // Guarda las sucursales.
    public void guardarSucursales(List<Sucursal> sucursales, File archivo) {
        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(archivo))) {

            for (Sucursal s : sucursales) {
                escritor.write(codificar(s.getCodigo()) + "|"
                        + codificar(s.getNombre()) + "|"
                        + codificar(s.getDireccion()));
                escritor.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron guardar las sucursales.", e);
        }
    }

    // Recupera las sucursales.
    public ArrayList<Sucursal> cargarSucursales(File archivo) {
        ArrayList<Sucursal> resultado = new ArrayList<>();

        if (!archivo.exists()) {
            return resultado;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split("\\|", -1);

                if (datos.length == 3) {
                    resultado.add(new Sucursal(
                            decodificar(datos[0]),
                            decodificar(datos[1]),
                            decodificar(datos[2])));
                }
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron cargar las sucursales.", e);
        }

        return resultado;
    }

    // Guarda los asociados.
    public void guardarAsociados(List<Asociado> asociados, File archivo) {
        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(archivo))) {

            for (Asociado a : asociados) {
                escritor.write(codificar(a.getCedula()) + "|"
                        + codificar(a.getNumeroAsociado()) + "|"
                        + codificar(a.getNombre()) + "|"
                        + codificar(a.getTelefono()) + "|"
                        + codificar(a.getCorreo()) + "|"
                        + codificar(a.getSucursal().getCodigo()) + "|"
                        + a.isActivo());
                escritor.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron guardar los asociados.", e);
        }
    }

    // Recupera los asociados relacionándolos con sus sucursales.
    public ArrayList<Asociado> cargarAsociados(
            File archivo, Map<String, Sucursal> sucursales) {

        ArrayList<Asociado> resultado = new ArrayList<>();

        if (!archivo.exists()) {
            return resultado;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split("\\|", -1);

                if (datos.length == 7) {
                    String codigoSucursal = decodificar(datos[5]);
                    Sucursal sucursal = sucursales.get(codigoSucursal);

                    if (sucursal == null) {
                        continue;
                    }

                    Asociado asociado = new Asociado(
                            decodificar(datos[0]),
                            decodificar(datos[1]),
                            decodificar(datos[2]),
                            decodificar(datos[3]),
                            decodificar(datos[4]),
                            sucursal);

                    asociado.setActivo(Boolean.parseBoolean(datos[6]));
                    resultado.add(asociado);
                }
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron cargar los asociados.", e);
        }

        return resultado;
    }

    // Guarda los movimientos de aportes.
    public void guardarAportes(List<Aporte> aportes, File archivo) {
        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(archivo))) {

            for (Aporte a : aportes) {
                escritor.write(codificar(a.getCodigo()) + "|"
                        + codificar(a.getAsociado().getCedula()) + "|"
                        + a.getMonto() + "|"
                        + a.getFecha());
                escritor.newLine();
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron guardar los aportes.", e);
        }
    }

    // Recupera los movimientos de aportes.
    public ArrayList<Aporte> cargarAportes(
            File archivo, Map<String, Asociado> asociados) {

        ArrayList<Aporte> resultado = new ArrayList<>();

        if (!archivo.exists()) {
            return resultado;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                String[] datos = linea.split("\\|", -1);

                if (datos.length == 4) {
                    String cedula = decodificar(datos[1]);
                    Asociado asociado = asociados.get(cedula);

                    if (asociado == null) {
                        continue;
                    }

                    resultado.add(new Aporte(
                            decodificar(datos[0]),
                            asociado,
                            Double.parseDouble(datos[2]),
                            java.time.LocalDate.parse(datos[3])));
                }
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "No se pudieron cargar los aportes.", e);
        }

        return resultado;
    }

    // Convierte los textos para almacenarlos sin conflictos.
    private String codificar(String texto) {
        if (texto == null) {
            texto = "";
        }

        return Base64.getEncoder().encodeToString(
                texto.getBytes(StandardCharsets.UTF_8));
    }

    private String decodificar(String texto) {
        return new String(
                Base64.getDecoder().decode(texto),
                StandardCharsets.UTF_8);
    }
}
