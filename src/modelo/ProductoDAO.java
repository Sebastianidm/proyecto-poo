package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import util.ConexionDB; 

public class ProductoDAO {
    
    // Crear productos
    
    public boolean agregarProducto(Producto p){
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;
        
        try {
            
            //1. Validar nombre
            
            if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
                System.err.println("El nombre del producto no puede estar vacío.");
                return false;
            }
            
            //2. Validar que el precio sea mayor a 0

            if (p.getPrecio() <= 0) {
                System.err.println("El precio debe ser mayor a 0.");
                return false;
            }
            
            //3. Validar stock
            
            if (p.getStock() < 0) {
                System.err.println("El stock no puede ser negativo.");
                return false;
            }

            
            //4. Validar que la categoria exista
            
            CategoriaDAO categoriaDAO = new CategoriaDAO();
            Categoria categoriaExistente = categoriaDAO.buscarCategoriaPorId(p.getId_categoria());
            if (categoriaExistente == null) {
                System.err.println("La categoría con ID " + p.getId_categoria() + " no existe. No se puede agregar el producto.");
                return false;
            }

            
            //5. Crear el producto
            
            conn = ConexionDB.getConnection();
            String sql = "INSERT INTO productos (nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, p.getNombre());
            stmt.setDouble(2, p.getPrecio());
            stmt.setInt(3, p.getStock());
            stmt.setInt(4, p.getId_categoria());
            
            int filas = stmt.executeUpdate();
            
            if (filas > 0) {
                exito = true;
                System.out.println("Producto agregado correctamente.");
            }
            
        } catch (SQLException e) {
            
            System.err.println("Error al agregar producto: " + e.getMessage());
            e.printStackTrace();
            
        }finally{
            
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return exito;
    }

    
    //Listar productos
    
    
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
    
    
    // Buscar productos por ID
    
    public Producto buscarProductoPorId(int id){
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Producto producto = null;
        
        try {
            
            //1. Validar el ID
            
            if (id <= 0) {
                System.err.println("El ID del producto debe ser mayor a 0.");
                return null;
            }
            
            
            //2. Buscar por id
            
            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM productos WHERE id_producto = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                producto = new Producto();
                producto.setId_producto(rs.getInt("id_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                producto.setId_categoria(rs.getInt("id_categoria"));
                
                System.out.println("Producto encontrado: " + producto.getNombre());

            }
            else{
                
                System.err.println("No se encontró ningún producto con el ID " + id);
                
            }
        } catch (SQLException e) {
            
            System.err.println("Error al buscar producto por ID: " + e.getMessage());
            e.printStackTrace();
            
        }finally{
            
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return producto;
    }
    
        // Buscar productos por nombre
    
    public Producto buscarProductoPorNombre(String nombre){
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Producto producto = null;
        
        try {
            
            //1.  Validar nombre
            
            if (nombre == null || nombre.trim().isEmpty()) {
                System.err.println("El nombre del producto no puede estar vacío.");
                return null;
            }
            
            //2. Buscar el producto
            
            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM productos WHERE nombre = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, nombre);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                
                producto = new Producto();
                producto.setId_producto(rs.getInt("id_producto"));
                producto.setNombre(rs.getString("nombre"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stock"));
                producto.setId_categoria(rs.getInt("id_categoria"));
                
                System.out.println("Producto encontrado: " + producto.getNombre());

            }
            else{
                
                System.err.println("No se encontró ningún producto con el nombre '" + nombre + "'.");
                
            }
        } catch (SQLException e) {
            
            System.err.println("Error al buscar producto por nombre: " + e.getMessage());
            e.printStackTrace();
            
        }finally{
            
            try {
                
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
                
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return producto;
    }
    
    
    
    // Actualizar producto
    
    public boolean actualizarProducto(Producto p){
        
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;

        try {
            
            //1. Validar nombre vacío
            
            if (p.getNombre() == null || p.getNombre().trim().isEmpty()) {
                
                System.err.println("El nombre del producto no puede estar vacío");
                return false;
                
            }
            
            //2. Validar que el precio no sea negativo ni 0
            
            if (p.getPrecio() <= 0) {
                System.err.println("El precio debe ser mayor a 0.");
                return false;
            }
            
            //3. Validar que el stock no sea negativo
            
            if (p.getStock() < 0) {
                System.err.println("El stock no puede ser negativo.");
                return false;
            }
            
            //4. Validar que la categoria exista
            
            CategoriaDAO categoriaDAO = new CategoriaDAO();
            Categoria categoriaExistente = categoriaDAO.buscarCategoriaPorId(p.getId_categoria());

            if (categoriaExistente == null) {
                System.err.println("La categoría con ID " + p.getId_categoria() + " no existe.");
                return false;
            }

            //5. Actualizar producto
            
            conn = ConexionDB.getConnection();
            String sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ?, id_categoria = ? WHERE id_producto = ?";
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, p.getNombre());
            stmt.setDouble(2, p.getPrecio());
            stmt.setInt(3, p.getStock());
            stmt.setInt(4, p.getId_categoria());
            stmt.setInt(5, p.getId_producto());
            
            int filas = stmt.executeUpdate();

            if (filas > 0) {
                exito = true;
                System.out.println("Producto actualizado correctamente.");
            } else {
                System.err.println("No se actualizó ningún producto. Verifica el ID ingresado.");
            }


        } catch (SQLException e) {
            System.err.println("Error al actualizar producto: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return exito;
    }
    
  
    
    // Eliminar producto por ID
    
    
    public boolean eliminarProducto(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;

        try {
            // 1. Verificar existencia del producto
            Producto existente = buscarProductoPorId(id);
            if (existente == null) {
                System.err.println("No se puede eliminar: el producto con ID " + id + " no existe.");
                return false;
            }

            // 2. Validar stock
            if (existente.getStock() > 0) {
                System.err.println("No se puede eliminar el producto con stock disponible (" + existente.getStock() + ").");
                return false;
            }

            // 3. Eliminar producto
            conn = ConexionDB.getConnection();
            String sql = "DELETE FROM productos WHERE id_producto = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                exito = true;
                System.out.println("Producto eliminado correctamente.");
            } else {
                System.err.println("No se eliminó ningún producto. Verifica el ID ingresado.");
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar producto: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return exito;
    }

    
    
    
}