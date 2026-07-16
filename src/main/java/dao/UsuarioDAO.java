package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;
import util.ConexionBD;

public class UsuarioDAO {

    /**
     * Valida si un usuario existe en la base de datos con esa contraseña.
     */
    public Usuario validarUsuario(String usuario, String password) {
        
        String sql = "SELECT * FROM usuarios WHERE usuario = ? AND password = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario user = new Usuario();
                    user.setId(rs.getInt("id"));
                    // CORREGIDO: Se lee "usuario" de la BD
                    user.setUsername(rs.getString("usuario")); 
                    user.setPassword(rs.getString("password"));
                    
    
                    
                    return user;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al validar usuario en la BD: " + e.getMessage());
        }
        return null;
    }
}