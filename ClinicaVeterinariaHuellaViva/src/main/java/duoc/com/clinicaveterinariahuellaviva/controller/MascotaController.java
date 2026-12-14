package duoc.com.clinicaveterinariahuellaviva.controller;

import duoc.com.clinicaveterinariahuellaviva.exception.PersistenciaException;
import duoc.com.clinicaveterinariahuellaviva.exception.ValidacionException;
import duoc.com.clinicaveterinariahuellaviva.model.Mascota;
import duoc.com.clinicaveterinariahuellaviva.repository.MascotaRepository;

import java.util.List;

public class MascotaController {

    private final MascotaRepository mascotaRepository;

    public MascotaController(MascotaRepository mascotaRepository) {
        this.mascotaRepository = mascotaRepository;
    }

    public void registrarMascota(Mascota mascota) throws PersistenciaException, ValidacionException {
        if (mascota == null) {
            throw new ValidacionException("La mascota no puede ser nula.");
        }

        if (mascotaRepository.buscar(mascota.getCodigoFicha())!= null) {
            throw new ValidacionException("Ya existe una mascota con ese codigo");
        }
        mascotaRepository.registrar(mascota);

    }
    public List<Mascota> listarMascotas() throws PersistenciaException {
        return mascotaRepository.listar();
    }

    public Mascota buscarMascota(String codigoFicha) throws PersistenciaException {
        return mascotaRepository.buscar(codigoFicha);
    }

    public void actualizarMascota(Mascota mascota)
            throws PersistenciaException, ValidacionException {

        if (mascota == null) {
            throw new ValidacionException("La mascota no puede ser nula.");
        }
        mascotaRepository.actulizar(mascota);
    }

    public void eliminarMascota(String codigoFicha) throws PersistenciaException {
        mascotaRepository.eleminar(codigoFicha);
    }

}
