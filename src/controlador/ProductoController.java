package controlador;

// Importa las clases necesarias
import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Categoria; // <-- Importante
import modelo.CategoriaDAO; // <-- Importante
import modelo.Producto;
import modelo.ProductoDAO;

public class ProductoController {
    
    private ProductoDAO productoDAO; // El "plomero" de productos
    private CategoriaDAO categoriaDAO; // ¡Añadimos el "plomero" de categorías!

    public ProductoController() {
        this.productoDAO = new ProductoDAO();
        this.categoriaDAO = new CategoriaDAO(); // ¡Lo inicializamos!
    }
    
    /**
     * Pide al DAO los productos y los carga en un JTable.
     */
    public void cargarProductos(JTable tabla) {
        
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nombre");
        model.addColumn("Precio");
        model.addColumn("Stock");
        model.addColumn("ID Cat");
        
        ArrayList<Producto> productos = productoDAO.obtenerProductos();
        
        for (Producto p : productos) {
            Object[] fila = new Object[5];
            fila[0] = p.getId_producto();
            fila[1] = p.getNombre();
            fila[2] = p.getPrecio();
            fila[3] = p.getStock();
            fila[4] = p.getId_categoria();
            model.addRow(fila);
        }
        
        tabla.setModel(model);
    }
    


    /**
     * Pide al CategoriaDAO las categorías y las carga en un JComboBox.
     */
    public void cargarCategorias(JComboBox combo) {
        ArrayList<Categoria> categorias = categoriaDAO.obtenerCategorias();
        combo.removeAllItems(); // Limpiamos el combo
        for (Categoria c : categorias) {
            combo.addItem(c); // Añadimos el objeto Categoria (usará toString())
        }
    }

    /**
     * Método "puente" para crear un producto.
     */
    public boolean crearProducto(Producto p) {
        // Llama al método del DAO que ya existe
        return productoDAO.agregarProducto(p);
    }

    /**
     * Método "puente" para eliminar un producto.
     */
    public boolean eliminarProducto(int id) {
        // Llama al método del DAO que ya existe
        return productoDAO.eliminarProducto(id);
    }
    
    public boolean actualizarProducto(modelo.Producto p) {
        return productoDAO.actualizarProducto(p);
    }
}