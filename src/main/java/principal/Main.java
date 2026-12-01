
package principal;

import dao.IMesaDAO;
import dao.IProductoDAO;
import dao.MesaDAO;
import dao.ProductoDAO;
import controlador.ControladorRestaurante;
import vista.FrmMesaDiseño;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author Oblivion
 */
public class Main {
    public static void main(String[] args) {

        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {
        }

        IMesaDAO mesaDAO = new MesaDAO();
        IProductoDAO productoDAO = new ProductoDAO();
        ControladorRestaurante controlador = new ControladorRestaurante(mesaDAO, productoDAO);

        SwingUtilities.invokeLater(() -> {
            FrmMesaDiseño frm = new FrmMesaDiseño(controlador);
            frm.setVisible(true);
        });
    }
}