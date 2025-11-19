package controlador;

import javax.swing.UnsupportedLookAndFeelException;
import vista.menuPrincipal;


/**
 *
 * @author Ignacio
 */
public class mainControlador {
    
    public static void main(String[] args) {
        
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | UnsupportedLookAndFeelException e) {
            System.out.println("No se pudo cargar Nimbus"+ e.getMessage());
        }
        
        java.awt.EventQueue.invokeLater(() -> {
        new menuPrincipal().setVisible(true);
        
        });
    }
    
}
