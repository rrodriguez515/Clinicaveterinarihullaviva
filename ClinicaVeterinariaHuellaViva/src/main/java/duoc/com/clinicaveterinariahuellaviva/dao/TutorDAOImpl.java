
package duoc.com.clinicaveterinariahuellaviva.dao;

import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.Tutor;
import duoc.com.clinicaveterinariahuellaviva.util.ConexionBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TutorDAOImpl implements TutorDAO {

    @Override
    public void insertar(Tutor tutor) throws PersistenciaException {
        String sql = """
                INSERT INTO tutor
                (rut, nombre_completo, telefono, correo_electronico)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, tutor.getRut());
            ps.setString(2, tutor.getNombreCompleto());
            ps.setString(3, tutor.getTelefono());
            ps.setString(4, tutor.getCorreoElectronico());

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("Error al registrar el tutor.", e);
        }
    }

    @Override
    public List<Tutor> obtenerTodos() throws PersistenciaException {
        List<Tutor> tutores = new ArrayList<>();
        String sql = "SELECT * FROM tutor";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tutores.add(mapearTutor(rs));
            }

            return tutores;

        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener los tutores.", e);
        }
    }

    @Override
    public Tutor buscarPorRut(String rut) throws PersistenciaException {
        String sql = "SELECT * FROM tutor WHERE rut = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rut);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearTutor(rs);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar el tutor.", e);
        }
    }

    @Override
    public void actualizar(Tutor tutor) throws PersistenciaException {
        String sql = """
                UPDATE tutor
                SET nombre_completo = ?, telefono = ?, correo_electronico = ?
                WHERE rut = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, tutor.getNombreCompleto());
            ps.setString(2, tutor.getTelefono());
            ps.setString(3, tutor.getCorreoElectronico());
            ps.setString(4, tutor.getRut());

            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró el tutor.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el tutor.", e);
        }
    }

    @Override
    public void eliminar(String rut) throws PersistenciaException {
        String sql = "DELETE FROM tutor WHERE rut = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, rut);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró el tutor.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error al eliminar el tutor. Comprueba que no tenga mascotas asociadas.", e);
        }
    }

    private Tutor mapearTutor(ResultSet rs) throws SQLException {
        return new Tutor(
                rs.getString("rut"),
                rs.getString("nombre_completo"),
                rs.getString("telefono"),
                rs.getString("correo_electronico")
        );
    }
}
