
package duoc.com.clinicaveterinariahuellaviva.dao;

import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.*;
import duoc.com.clinicaveterinariahuellaviva.util.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAOImpl implements MascotaDAO {

    @Override
    public void insertar(Mascota mascota) throws PersistenciaException {
        String sqlMascota = """
                INSERT INTO mascota
                (codigo_ficha, nombre, edad_meses, peso_kg, estado, rut_tutor)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        String sqlPerro = """
                INSERT INTO perro (codigo_ficha, tamano, vacuna_antirrabica)
                VALUES (?, ?, ?)
                """;

        String sqlGato = """
                INSERT INTO gato (codigo_ficha, estilo_vida, esterilizado)
                VALUES (?, ?, ?)
                """;

        String sqlAve = """
                INSERT INTO ave (codigo_ficha, especie, envergadura_alas_cm)
                VALUES (?, ?, ?)
                """;

        try (Connection conexion = ConexionBD.obtenerConexion()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conexion.prepareStatement(sqlMascota)) {
                    ps.setString(1, mascota.getCodigoFicha());
                    ps.setString(2, mascota.getNombre());
                    ps.setInt(3, mascota.getEdadMeses());
                    ps.setDouble(4, mascota.getPesoKg());
                    ps.setString(5, mascota.getEstado().name());
                    ps.setString(6, mascota.getTutor().getRut());
                    ps.executeUpdate();
                }

                if (mascota instanceof Perro perro) {
                    try (PreparedStatement ps = conexion.prepareStatement(sqlPerro)) {
                        ps.setString(1, perro.getCodigoFicha());
                        ps.setString(2, perro.getTamano().name());
                        ps.setString(3, perro.getVacunaAntirrabica().name());
                        ps.executeUpdate();
                    }
                } else if (mascota instanceof Gato gato) {
                    try (PreparedStatement ps = conexion.prepareStatement(sqlGato)) {
                        ps.setString(1, gato.getCodigoFicha());
                        ps.setString(2, gato.getEstiloVida().name());
                        ps.setString(3, gato.getEsterilizado().name());
                        ps.executeUpdate();
                    }
                } else if (mascota instanceof Ave ave) {
                    try (PreparedStatement ps = conexion.prepareStatement(sqlAve)) {
                        ps.setString(1, ave.getCodigoFicha());
                        ps.setString(2, ave.getEspecieAve().name());
                        ps.setInt(3, ave.getEnvergaduraAlasCm());
                        ps.executeUpdate();
                    }
                }

                conexion.commit();

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException | RuntimeException e) {
            throw new PersistenciaException("Error al insertar la mascota.", e);
        }
    }

    @Override
    public List<Mascota> obtenerTodos() throws PersistenciaException {
        List<Mascota> mascotas = new ArrayList<>();

        String sql = """
                SELECT m.*, t.nombre_completo, t.telefono, t.correo_electronico,
                       p.tamano, p.vacuna_antirrabica,
                       g.estilo_vida, g.esterilizado,
                       a.especie, a.envergadura_alas_cm,
                       CASE
                           WHEN p.codigo_ficha IS NOT NULL THEN 'PERRO'
                           WHEN g.codigo_ficha IS NOT NULL THEN 'GATO'
                           WHEN a.codigo_ficha IS NOT NULL THEN 'AVE'
                       END AS tipo
                FROM mascota m
                JOIN tutor t ON m.rut_tutor = t.rut
                LEFT JOIN perro p ON m.codigo_ficha = p.codigo_ficha
                LEFT JOIN gato g ON m.codigo_ficha = g.codigo_ficha
                LEFT JOIN ave a ON m.codigo_ficha = a.codigo_ficha
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mascotas.add(mapearMascota(rs));
            }

            return mascotas;

        } catch (SQLException | RuntimeException e) {
            throw new PersistenciaException("Error al obtener las mascotas.", e);
        }
    }

    @Override
    public Mascota buscarPorCodigo(String codigoFicha) throws PersistenciaException {
        String sql = """
                SELECT m.*, t.nombre_completo, t.telefono, t.correo_electronico,
                       p.tamano, p.vacuna_antirrabica,
                       g.estilo_vida, g.esterilizado,
                       a.especie, a.envergadura_alas_cm,
                       CASE
                           WHEN p.codigo_ficha IS NOT NULL THEN 'PERRO'
                           WHEN g.codigo_ficha IS NOT NULL THEN 'GATO'
                           WHEN a.codigo_ficha IS NOT NULL THEN 'AVE'
                       END AS tipo
                FROM mascota m
                JOIN tutor t ON m.rut_tutor = t.rut
                LEFT JOIN perro p ON m.codigo_ficha = p.codigo_ficha
                LEFT JOIN gato g ON m.codigo_ficha = g.codigo_ficha
                LEFT JOIN ave a ON m.codigo_ficha = a.codigo_ficha
                WHERE m.codigo_ficha = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigoFicha);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearMascota(rs);
                }
                return null;
            }

        } catch (SQLException | RuntimeException e) {
            throw new PersistenciaException("Error al buscar la mascota.", e);
        }
    }

    @Override
    public void actualizar(Mascota mascota) throws PersistenciaException {
        String sql = """
                UPDATE mascota
                SET nombre = ?, edad_meses = ?, peso_kg = ?, estado = ?, rut_tutor = ?
                WHERE codigo_ficha = ?
                """;

        try (Connection conexion = ConexionBD.obtenerConexion()) {
            conexion.setAutoCommit(false);

            try {
                try (PreparedStatement ps = conexion.prepareStatement(sql)) {
                    ps.setString(1, mascota.getNombre());
                    ps.setInt(2, mascota.getEdadMeses());
                    ps.setDouble(3, mascota.getPesoKg());
                    ps.setString(4, mascota.getEstado().name());
                    ps.setString(5, mascota.getTutor().getRut());
                    ps.setString(6, mascota.getCodigoFicha());

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("No existe la mascota indicada.");
                    }
                }

                if (mascota instanceof Perro perro) {
                    actualizarDetalle(conexion,
                            "UPDATE perro SET tamano=?, vacuna_antirrabica=? WHERE codigo_ficha=?",
                            perro.getTamano().name(),
                            perro.getVacunaAntirrabica().name(),
                            perro.getCodigoFicha());
                } else if (mascota instanceof Gato gato) {
                    actualizarDetalle(conexion,
                            "UPDATE gato SET estilo_vida=?, esterilizado=? WHERE codigo_ficha=?",
                            gato.getEstiloVida().name(),
                            gato.getEsterilizado().name(),
                            gato.getCodigoFicha());
                } else if (mascota instanceof Ave ave) {
                    actualizarDetalle(conexion,
                            "UPDATE ave SET especie=?, envergadura_alas_cm=? WHERE codigo_ficha=?",
                            ave.getEspecieAve().name(),
                            ave.getEnvergaduraAlasCm(),
                            ave.getCodigoFicha());
                }

                conexion.commit();

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }

        } catch (SQLException | RuntimeException e) {
            throw new PersistenciaException("Error al actualizar la mascota.", e);
        }
    }

    private void actualizarDetalle(Connection conexion, String sql,
                                   Object valor1, Object valor2, String codigo)
            throws SQLException {

        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setObject(1, valor1);
            ps.setObject(2, valor2);
            ps.setString(3, codigo);
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String codigoFicha) throws PersistenciaException {
        String sql = "DELETE FROM mascota WHERE codigo_ficha = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, codigoFicha);

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException("No se encontró la mascota.");
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar la mascota.", e);
        }
    }

    private Mascota mapearMascota(ResultSet rs) throws SQLException {
        Tutor tutor = new Tutor(
                rs.getString("rut_tutor"),
                rs.getString("nombre_completo"),
                rs.getString("telefono"),
                rs.getString("correo_electronico")
        );

        String codigo = rs.getString("codigo_ficha");
        String nombre = rs.getString("nombre");
        int edad = rs.getInt("edad_meses");
        double peso = rs.getDouble("peso_kg");
        EstadoMascota estado = EstadoMascota.valueOf(rs.getString("estado"));

        return switch (rs.getString("tipo")) {
            case "PERRO" -> new Perro(
                    codigo, nombre, edad, peso, estado, tutor,
                    TamanoPerro.valueOf(rs.getString("tamano")),
                    EstadoVacuna.valueOf(rs.getString("vacuna_antirrabica"))
            );
            case "GATO" -> new Gato(
                    codigo, nombre, edad, peso, estado, tutor,
                    EstiloVida.valueOf(rs.getString("estilo_vida")),
                    Esterilizado.valueOf(rs.getString("esterilizado"))
            );
            case "AVE" -> new Ave(
                    codigo, nombre, edad, peso, estado, tutor,
                    EspecieAve.valueOf(rs.getString("especie")),
                    rs.getInt("envergadura_alas_cm")
            );
            default -> throw new SQLException("Tipo de mascota desconocido.");
        };
    }
}
