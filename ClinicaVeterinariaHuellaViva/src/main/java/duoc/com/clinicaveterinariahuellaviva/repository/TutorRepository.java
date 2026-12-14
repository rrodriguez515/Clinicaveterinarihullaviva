
package duoc.com.clinicaveterinariahuellaviva.repository;

import duoc.com.clinicaveterinariahuellaviva.dao.TutorDAO;
import duoc.com.clinicaveterinariahuellaviva.dao.TutorDAOImpl;
import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.Tutor;

import java.util.List;

public class TutorRepository {

    private final TutorDAO tutorDAO;

    public TutorRepository() {
        this.tutorDAO = new TutorDAOImpl();
    }

    public void registrar(Tutor tutor) throws PersistenciaException {
        if (tutor == null) {
            throw new IllegalArgumentException("El tutor no puede ser nulo.");
        }

        if (tutorDAO.buscarPorRut(tutor.getRut()) != null) {
            throw new IllegalArgumentException("Ya existe un tutor con ese RUT.");
        }

        tutorDAO.insertar(tutor);
    }

    public List<Tutor> listar() throws PersistenciaException {
        return tutorDAO.obtenerTodos();
    }

    public Tutor buscar(String rut) throws PersistenciaException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }

        return tutorDAO.buscarPorRut(rut);
    }

    public void actualizar(Tutor tutor) throws PersistenciaException {
        if (tutor == null) {
            throw new IllegalArgumentException("El tutor no puede ser nulo.");
        }

        tutorDAO.actualizar(tutor);
    }

    public void eliminar(String rut) throws PersistenciaException {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }

        tutorDAO.eliminar(rut);
    }
}
