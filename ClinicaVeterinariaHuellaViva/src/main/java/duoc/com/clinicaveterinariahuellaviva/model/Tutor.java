package duoc.com.clinicaveterinariahuellaviva.model;

public class Tutor {

    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correoElectronico;

    public Tutor(String rut, String nombreCompleto, String telefono, String correoElectronico) {
        setRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreoElectronico(correoElectronico);

    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT es obligatorio.");
        }
        this.rut = rut.trim();
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if (nombreCompleto == null || nombreCompleto.trim().length() < 3 || nombreCompleto.trim().length() > 80) {
            throw new IllegalArgumentException("El nombre debe tener entre 3 y 80 caracteres.");
        }
        this.nombreCompleto = nombreCompleto.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\\\d{9}")) {
            throw new IllegalArgumentException("El telefono debe contener exactamente 9 digitos.");
        }
        this.telefono = telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || !correoElectronico.matches("^[\\w.+-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Ingrese un correo electrónico válido.");
        }
        this.correoElectronico =correoElectronico;
    }
}

