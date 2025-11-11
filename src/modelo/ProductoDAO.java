package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import util.ConexionDB; // Importamos nuestra conexión

public class ProductoDAO {

    /**
     * Método para obtener TODOS los productos del inventario.
     */
    public ArrayList<Producto> obtenerProductos() {
        
        ArrayList<Producto> listaProductos = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            // 1. Obtenemos la conexión
            conn = ConexionDB.getConnection();
            
            // 2. Preparamos la consulta SQL
            String sql = "SELECT * FROM productos";
            stmt = conn.prepareStatement(sql);
            
            // 3. Ejecutamos la consulta
            rs = stmt.executeQuery();
            
            // 4. Recorremos los resultados (mientras haya filas)
            while (rs.next()) {
                // Creamos un objeto Producto por cada fila
                Producto p = new Producto();
                
                // Mapeamos los datos de la BD al objeto Java
                p.setId_producto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setId_categoria(rs.getInt("id_categoria"));
                
                // Añadimos el producto a nuestra lista
                listaProductos.add(p);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener productos: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // 5. Cerramos las conexiones (¡Muy importante!)
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return listaProductos; // Devolvemos la lista (puede estar vacía)
    }
    
    // Aquí irán tus futuros métodos:
    // public void crearProducto(Producto p) { ... }
    // public void actualizarProducto(Producto p) { ... }
    // public void eliminarProducto(int id) { ... }
}