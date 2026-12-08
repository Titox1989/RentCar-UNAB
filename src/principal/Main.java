package principal;

import controlador.ControladorCarRent;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import vista.VtnPrincipal;

/**
 * Clase principal del sistema CarRent.
 * Permite iniciar la aplicacion.
 */
public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println(
                    "Se utilizara la apariencia predeterminada.");
        }

        SwingUtilities.invokeLater(() -> {

            ControladorCarRent controlador =
                    new ControladorCarRent();

            VtnPrincipal ventana =
                    new VtnPrincipal(controlador);

            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);

        });
    }
}