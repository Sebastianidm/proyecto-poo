package modelo;

public class Usuario {
    private int id_usuario;
    private String username;
    private String password;
    private String rol;

 
    public Usuario() {
    }

    public Usuario(int id_usuario, String username, String password, String rol) {
        this.id_usuario = id_usuario;
        this.username = username;
        this.password = password;
        this.rol = rol;
    }

    public int getId_usuario() {
        return id_usuario;
    }
    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }
    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getRol() {
        return rol;
    }
    public void setRol(String rol) {
        this.rol = rol;
    }

    @Override
    public String toString() {
        return "Usuario{" + "id_usuario=" + id_usuario + ", username=" + username + ", password=" + password + ", rol=" + rol + '}';
    }
    
    
}