package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import util.ConexionDB;

public class UsuarioDAO {

    // Crear usuario

    public boolean agregarUsuario(Usuario u) {

        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;

        try {

            // 1. Validar username
            if (u.getUsername() == null || u.getUsername().trim().isEmpty()) {
                System.err.println("El username no puede estar vacío.");
                return false;
            }

            // 2. Validar password
            if (u.getPassword() == null || u.getPassword().trim().isEmpty()) {
                System.err.println("El password no puede estar vacío.");
                return false;
            }

            // 3. Validar rol
            if (u.getRol() == null || u.getRol().trim().isEmpty()) {
                System.err.println("El rol no puede estar vacío.");
                return false;
            }

            // 4. Verificar si ya existe el username
            Usuario existente = buscarUsuarioPorUsername(u.getUsername());
            if (existente != null) {
                System.err.println("El username ya está registrado.");
                return false;
            }

            // 5. Registrar usuario
            conn = ConexionDB.getConnection();
            String sql = "INSERT INTO usuarios (username, password, rol) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, u.getUsername());
            stmt.setString(2, u.getPassword());
            stmt.setString(3, u.getRol());

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                exito = true;
                System.out.println("Usuario agregado correctamente.");
            }

        } catch (SQLException e) {
            System.err.println("Error al agregar usuario: " + e.getMessage());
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


    //  Listar usuarios

    public ArrayList<Usuario> obtenerUsuarios() {

        ArrayList<Usuario> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {

            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM usuarios ORDER BY id_usuario ASC";
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
                lista.add(u);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar usuarios: " + e.getMessage());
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

        return lista;
    }


    // Buscar usuario por ID

    public Usuario buscarUsuarioPorId(int id) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario u = null;

        try {

            if (id <= 0) {
                System.err.println("ID inválido.");
                return null;
            }

            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM usuarios WHERE id_usuario = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por ID: " + e.getMessage());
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

        return u;
    }


    //  Buscar usuario por username

    public Usuario buscarUsuarioPorUsername(String username) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario u = null;

        try {
            
            //1. Validar que username no esté vacío

            if (username == null || username.trim().isEmpty()) {
                System.err.println("El username no puede estar vacío.");
                return null;
            }
            
            //2. Buscar por username

            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM usuarios WHERE username = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            rs = stmt.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
            }

        } catch (SQLException e) {
            System.err.println("Error al buscar usuario por username: " + e.getMessage());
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

        return u;
    }


    //  Método Login
    
    public Usuario login(String username, String password) {

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        Usuario u = null;

        try {

            if (username == null || username.trim().isEmpty() ||
                password == null || password.trim().isEmpty()) {

                System.err.println("Username y password son obligatorios.");
                return null;
            }

            conn = ConexionDB.getConnection();
            String sql = "SELECT * FROM usuarios WHERE username = ? AND password = ?";
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, username);
            stmt.setString(2, password);

            rs = stmt.executeQuery();

            if (rs.next()) {
                u = new Usuario();
                u.setId_usuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
            } else {
                System.err.println("Credenciales inválidas.");
                return null;
            }

        } catch (SQLException e) {
            System.err.println("Error en login: " + e.getMessage());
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

        return u;
    }



    //  Actualizar usuario

    public boolean actualizarUsuario(Usuario u) {

        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;

        try {

            //1.  Validar que todos lo campos sean obligatorios
            
            if (u.getUsername() == null || u.getUsername().trim().isEmpty() ||
                u.getPassword() == null || u.getPassword().trim().isEmpty() ||
                u.getRol() == null || u.getRol().trim().isEmpty()) {

                System.err.println("Todos los campos son obligatorios.");
                return false;
            }

            //2. Verificar que el usuario exista
            
            Usuario existe = buscarUsuarioPorId(u.getId_usuario());
            if (existe == null) {
                System.err.println("Usuario no encontrado.");
                return false;
            }

            //3. Evitar duplicados
            
            Usuario otro = buscarUsuarioPorUsername(u.getUsername());
            if (otro != null && otro.getId_usuario() != u.getId_usuario()) {
                System.err.println("El username ya está en uso.");
                return false;
            }

            //4. Actualizar usuario
            
            conn = ConexionDB.getConnection();
            String sql = "UPDATE usuarios SET username = ?, password = ?, rol = ? WHERE id_usuario = ?";
            stmt = conn.prepareStatement(sql);

            stmt.setString(1, u.getUsername());
            stmt.setString(2, u.getPassword());
            stmt.setString(3, u.getRol());
            stmt.setInt(4, u.getId_usuario());

            int filas = stmt.executeUpdate();

            if (filas > 0) {
                exito = true;
                System.out.println("Usuario actualizado correctamente.");
            } else {
                System.err.println("No se actualizó ningún usuario.");
            }

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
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


    //  Eliminar usuario

    public boolean eliminarUsuario(int id) {

        Connection conn = null;
        PreparedStatement stmt = null;
        boolean exito = false;

        try {

            if (id <= 0) {
                System.err.println("ID inválido.");
                return false;
            }

            Usuario existe = buscarUsuarioPorId(id);
            if (existe == null) {
                System.err.println("No existe un usuario con ese ID.");
                return false;
            }

            conn = ConexionDB.getConnection();
            String sql = "DELETE FROM usuarios WHERE id_usuario = ?";
            stmt = conn.prepareStatement(sql);

            stmt.setInt(1, id);

            int filas = stmt.executeUpdate();
            if (filas > 0) {
                exito = true;
                System.out.println("Usuario eliminado correctamente.");
            }

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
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
