package modelo;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import util.ConexionDB;

/**
 *
 * @author ASUS
 */
public class CategoriaDAO {
    
    // Crear categoría
    
    public boolean agregarCategoria(Categoria c){
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;
        
        try {
            
            // 1. Validar si la categoría ya existe
            Categoria existente = buscarCategoriaPorNombre(c.getNombre());
            if (existente != null) {
                System.err.println("La categoría '" + c.getNombre() + "' ya existe. No se puede agregar duplicada.");
                return false;
            }
 

            // 2. Insertar si no existe
            
            conn = ConexionDB.getConnection();
            String sql = "INSERT INTO categorias (nombre) VALUES (?)";
            stmt = conn.prepareStatement(sql);
           
            stmt.setString(1, c.getNombre());
            
            int filas = stmt.executeUpdate();
            
            if (filas > 0) {
                exito = true;
                System.out.println("Categoría agregada correctamente.");
            }


        } catch (SQLException e) {
            System.err.println("Error al agregar categorias: " + e.getMessage());
            e.printStackTrace();
            
        }finally {
            
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return exito;
    }
    
    // Buscar categoría por id y por nombre
    
    public ArrayList<Categoria> obtenerCategorias(){
        
        ArrayList<Categoria> listaCategorias = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            
            conn = ConexionDB.getConnection();
            
            String sql = "SELECT * FROM categorias";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                
                Categoria c = new Categoria();
                c.setId_categoria(rs.getInt("id_categoria"));
                c.setNombre(rs.getString("nombre"));
                
                listaCategorias.add(c);
            }
            
            
        } catch (SQLException e) {
            System.err.println("Error al obtener categorias: " + e.getMessage());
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
        return listaCategorias;
        
    }
    
    
    // Buscar categoría por ID
    
    public Categoria buscarCategoriaPorId(int id) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Categoria categoria = null;

        try {
            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM categorias WHERE id_categoria = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId_categoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar categoría por ID: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return categoria;
    }

    
    
    // Buscar categoría por nombre
    
    
    public Categoria buscarCategoriaPorNombre(String nombre) {
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Categoria categoria = null;

        try {
            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM categorias WHERE nombre = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, nombre);
            rs = stmt.executeQuery();

            if (rs.next()) {
                categoria = new Categoria();
                categoria.setId_categoria(rs.getInt("id_categoria"));
                categoria.setNombre(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar categoría por nombre: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return categoria;
    }

    
    
    
    // Actualizar Categoría
    
    public boolean actualizarCategoria(Categoria c){
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;
        
        try {
            
            // 1. Validar nombre vacío
            
            if (c.getNombre() == null || c.getNombre().trim().isEmpty()) {
                System.err.println("El nombre de la categoría no puede estar vacío.");
                return false;
            }
            
            // 2. Validar duplicado (que no exista otro con el mismo nombre)
            
            Categoria existente = buscarCategoriaPorNombre(c.getNombre());
            if (existente != null && existente.getId_categoria() != c.getId_categoria()) {
                System.err.println("Ya existe otra categoría con el nombre '" + c.getNombre() + "'.");
                return false;
            }
            
            
            // 3. Ejecutamos la actualización
            
            conn = ConexionDB.getConnection();
            String sql = "UPDATE categorias SET nombre = ? WHERE id_categoria = ?";
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, c.getNombre());
            stmt.setInt(2, c.getId_categoria());
            
            int filas = stmt.executeUpdate();
            
            if (filas > 0) {
                exito = true;
                System.out.println("Categoría actualizada correctamente.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al actualizar categorias: " + e.getMessage());
            e.printStackTrace();
            
        }finally {
            
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return exito;
        
    }
    
    // Eliminar Categoria por ID
    
    public boolean eliminarCategoria(int id){
        
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        boolean exito = false;
        
        try {
            
            conn = ConexionDB.getConnection();
            
            //1. Verificar si existen productos asociados a la categoría
            
            String sqlVerificar = "SELECT COUNT(*) AS total FROM productos WHERE id_categoria = ?";
            stmt = conn.prepareStatement(sqlVerificar);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next() && rs.getInt("total") > 0) {
                System.err.println("No se puede eliminar la categoría porque tiene productos asociados.");
                return false;
            }
            
            // 2. Cerrar stmt anterior antes del DELETE
            
            stmt.close();
            
            //3. Eliminar si no hay productos asociados
        
            String sql = "DELETE FROM categorias WHERE id_categoria = ?;";
            stmt = conn.prepareStatement(sql);
            
            stmt.setInt(1, id);
            
            int filas = stmt.executeUpdate();
            if (filas > 0) {
                exito = true;
                System.out.println("Categoría eliminada correctamente.");
            }
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar categoría: " + e.getMessage());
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
        return exito;
    }
   
    
    
}
