package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import modelo.Traslado;
import util.ConexionBD;

public class TrasladoDAO {

    /**
     * Registra un nuevo traslado en la base de datos.
     */
    public boolean registrar(Traslado traslado) {
        String sql = "INSERT INTO traslados (producto_id, almacenes_origen, almacenes_destino, cantidad, fecha) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, traslado.getProductoId());
            ps.setInt(2, traslado.getAlmacenesOrigen());
            ps.setInt(3, traslado.getAlmacenesDestino());
            ps.setInt(4, traslado.getCantidad());
            ps.setDate(5, traslado.getFecha());
            
            int resultado = ps.executeUpdate();
            return resultado > 0;
        } catch (SQLException e) {
            System.err.println("Error al registrar traslado en DAO: " + e.getMessage());
            return false;
        }
    }
}
