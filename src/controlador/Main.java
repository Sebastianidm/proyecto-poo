package controlador;

// Importa el tema de FlatLaf (tema claro por defecto)
import com.formdev.flatlaf.FlatLightLaf; 
import javax.swing.UIManager;
import vista.VentanaProductos; // Importa tu ventana

public class Main {

    public static void main(String[] args) {
        
        // --- 1. Instalar el Look and Feel (FlatLaf) ---
        // Esto DEBE ser lo primero que se ejecute.
        try {
    // Esto activa el tema oscuro moderno (estilo IntelliJ/VS Code)
    com.formdev.flatlaf.FlatDarkLaf.setup(); 
    // O si prefieres uno más "Universo" con tonos azulados:
    // com.formdev.flatlaf.themes.FlatMacDarkLaf.setup();
} catch(Exception ex) {
    System.err.println("Error al iniciar tema");
}
        // -------------------------------------------------

        // --- 2. Lanzar la ventana principal ---
        // Esto asegura que la UI se ejecute en su propio hilo (buena práctica)
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                // Crea y muestra tu ventana
                new VentanaProductos().setVisible(true);
            }
        });
    }
}