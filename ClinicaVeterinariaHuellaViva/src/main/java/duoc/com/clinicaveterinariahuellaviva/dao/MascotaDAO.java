package duoc.com.clinicaveterinariahuellaviva.dao;

import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.Mascota;
import java.util.List;

public interface MascotaDAO {

    void insertar(Mascota mascota) throws PersistenciaException;

    List<Mascota> obtenerTodos() throws PersistenciaException;

    Mascota buscarPorCodigo(String codigoFicha) throws PersistenciaException;

    void actualizar(Mascota mascota) throws PersistenciaException;

    void eliminar(String codigoFicha) throws PersistenciaException;
}
