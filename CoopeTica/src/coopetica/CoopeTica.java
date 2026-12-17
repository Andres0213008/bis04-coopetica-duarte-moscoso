
package coopetica;

import coopetica.vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

public class CoopeTica {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal ventana = new VentanaPrincipal();
            ventana.setVisible(true);
        });
    }
}
