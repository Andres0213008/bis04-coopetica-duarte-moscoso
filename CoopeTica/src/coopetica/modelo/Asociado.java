
package coopetica.modelo;

/**
 * Representa a una persona asociada a CoopeTica R.L.
 */
public class Asociado {

    private final String cedula;
    private final String numeroAsociado;
    private String nombre;
    private String telefono;
    private String correo;
    private Sucursal sucursal;
    private boolean activo;

    /**
     * Crea un asociado con sus datos principales.
     */
    public Asociado(String cedula, String numeroAsociado,
                    String nombre, String telefono,
                    String correo, Sucursal sucursal) {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("La cédula es obligatoria.");
        }

        if (numeroAsociado == null || numeroAsociado.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de asociado es obligatorio.");
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }

        if (sucursal == null) {
            throw new IllegalArgumentException("Debe seleccionar una sucursal.");
        }

        this.cedula = cedula;
        this.numeroAsociado = numeroAsociado;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.sucursal = sucursal;
        this.activo = true;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNumeroAsociado() {
        return numeroAsociado;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public Sucursal getSucursal() {
        return sucursal;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setSucursal(Sucursal sucursal) {
        if (sucursal == null) {
            throw new IllegalArgumentException("La sucursal no puede ser nula.");
        }
        this.sucursal = sucursal;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Asociado otro = (Asociado) obj;
        return cedula.equals(otro.cedula);
    }

    @Override
    public int hashCode() {
        return cedula.hashCode();
    }

    @Override
    public String toString() {
        return nombre + " - Cédula: " + cedula
                + " - Número de asociado: " + numeroAsociado;
    }
}
