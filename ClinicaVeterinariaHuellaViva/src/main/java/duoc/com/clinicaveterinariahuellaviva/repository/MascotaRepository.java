package duoc.com.clinicaveterinariahuellaviva.repository;

import duoc.com.clinicaveterinariahuellaviva.dao.MascotaDAO;
import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.Mascota;

import java.util.List;

public class MascotaRepository {
    private final MascotaDAO mascotaDAO;

    public MascotaRepository(MascotaDAO mascotaDAO) {
        this.mascotaDAO = mascotaDAO;
    }

    public void registrar(Mascota mascota) throws PersistenciaException {
        mascotaDAO.insertar(mascota);
    }

    public List<Mascota> listar() throws PersistenciaException {
        return mascotaDAO.obtenerTodos();
    }

    public Mascota buscar(String codigoFicha) throws PersistenciaException {
        return mascotaDAO.buscarPorCodigo(codigoFicha);
    }

    public void actulizar(Mascota mascota) throws PersistenciaException {
        mascotaDAO.actualizar(mascota);
    }

    public void eleminar(String codigoFicha) throws PersistenciaException {
        mascotaDAO.eliminar(codigoFicha);
    }
}
