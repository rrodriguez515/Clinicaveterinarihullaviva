package duoc.com.clinicaveterinariahuellaviva.dao;


import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.model.Tutor;

import java.util.List;

public interface TutorDAO {

    void insertar(Tutor tutor) throws PersistenciaException;

    List<Tutor> obtenerTodos() throws PersistenciaException;

    Tutor buscarPorRut(String rut) throws PersistenciaException;

    void actualizar(Tutor tutor) throws PersistenciaException;

    void eliminar(String rut) throws PersistenciaException;
}
