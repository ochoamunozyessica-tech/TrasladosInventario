package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import modelo.Almacen;
import util.ConexionBD;

public class AlmacenDAO {

    /**
     * Registra un nuevo almacén en la base de datos.
     */
    public boolean registrar(Almacen almacen) {
        String sql = "INSERT INTO almacenes (nombre, ubicacion) VALUES (?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, almacen.getNombre());
            ps.setString(2, almacen.getUbicacion());
            
            int resultado = ps.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar almacén en DAO: " + e.getMessage());
            return false;
        }
    }

    /**
     * Actualiza un almacén existente.
     */
    public boolean actualizar(Almacen almacen) {
        String sql = "UPDATE almacenes SET nombre = ?, ubicacion = ? WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, almacen.getNombre());
            ps.setString(2, almacen.getUbicacion());
            ps.setInt(3, almacen.getId());
            
            int resultado = ps.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar almacén en DAO: " + e.getMessage());
            return false;
        }
    }

    /**
     * Obtiene la lista de todos los almacenes.
     */
    public List<Almacen> listar() {
        List<Almacen> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, ubicacion FROM almacenes";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Almacen a = new Almacen();
                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setUbicacion(rs.getString("ubicacion"));
                lista.add(a);
            }
        } catch (SQLException e) {
            System.err.println("Error al listar almacenes en DAO: " + e.getMessage());
        }
        return lista;
    }

    /**
     * Elimina un almacén por su ID.
     */
    public boolean eliminar(int id) {
        String sql = "DELETE FROM almacenes WHERE id = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            int resultado = ps.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar almacén en DAO: " + e.getMessage());
            return false;
        }
    }
}