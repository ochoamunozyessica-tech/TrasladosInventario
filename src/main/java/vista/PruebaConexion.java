package vista;

import java.sql.Connection;
import util.ConexionBD;

public class PruebaConexion {
    public static void main(String[] args) {
        System.out.println("Iniciando prueba de conexión...");
        Connection cn = ConexionBD.getConnection();
        if (cn != null) {
            System.out.println("¡Conexión verificada con éxito!");
            ConexionBD.cerrarConexion();
        } else {
            System.err.println("No se pudo conectar a la Base de Datos.");
        }
    }
}