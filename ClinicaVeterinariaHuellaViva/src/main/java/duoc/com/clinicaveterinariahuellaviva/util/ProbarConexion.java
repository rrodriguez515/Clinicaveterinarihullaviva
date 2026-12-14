package duoc.com.clinicaveterinariahuellaviva.util;

import java.sql.Connection;
import java.sql.SQLException;

public class ProbarConexion {

    public static void main(String[] args) {

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            System.out.println("¡Conexión exitosa con la base de datos Huella Viva!");

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos:");
            e.printStackTrace();

        }
    }
}