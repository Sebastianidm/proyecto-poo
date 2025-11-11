package controlador;

import java.util.ArrayList;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Producto;
import modelo.ProductoDAO;

public class ProductoController {
    
    private ProductoDAO productoDAO; // El "plomero" que va a la BD

    public ProductoController() {
        this.productoDAO = new ProductoDAO();
    }
    
    /**
     * Pide al DAO los productos y los carga en un JTable.
     */
    public void cargarProductos(JTable tabla) {
        
        // 1. Definir el modelo de la tabla
        // (Esto reemplazará los "Title 1, Title 2..." por nuestros nombres)
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nombre");
        model.addColumn("Precio");
        model.addColumn("Stock");
        model.addColumn("ID Cat");
        
        // 2. Pedir los datos al DAO (aquí se hace la magia)
        ArrayList<Producto> productos = productoDAO.obtenerProductos();
        
        // 3. Llenar el modelo con los datos de la lista
        for (Producto p : productos) {
            Object[] fila = new Object[5];
            fila[0] = p.getId_producto();
            fila[1] = p.getNombre();
            fila[2] = p.getPrecio();
            fila[3] = p.getStock();
            fila[4] = p.getId_categoria();
            model.addRow(fila);
        }
        
        // 4. Establecer nuestro modelo nuevo en la tabla que recibimos
        tabla.setModel(model);
    }
}