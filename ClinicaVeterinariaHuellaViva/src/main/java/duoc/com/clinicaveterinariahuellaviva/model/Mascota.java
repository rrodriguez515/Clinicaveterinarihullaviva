
package duoc.com.clinicaveterinariahuellaviva.model;

public abstract class Mascota implements Atendible {

    private final String codigoFicha;
    private String nombre;
    private int edadMeses;
    private double pesoKg;
    private EstadoMascota estado;
    private Tutor tutor;

    // Constructor anterior: se conserva para no romper las subclases.
    public Mascota(String codigoFicha, String nombre, int edadMeses,
                   double pesoKg, EstadoMascota estado) {

        if (codigoFicha == null || !codigoFicha.matches("VET-\\d{4}")) {
            throw new IllegalArgumentException("El código debe tener el formato VET-0000.");
        }

        this.codigoFicha = codigoFicha;
        setNombre(nombre);
        setEdadMeses(edadMeses);
        setPesoKg(pesoKg);
        setEstado(estado);
    }

    // Constructor nuevo: incluye al tutor.
    public Mascota(String codigoFicha, String nombre, int edadMeses,
                   double pesoKg, EstadoMascota estado, Tutor tutor) {

        this(codigoFicha, nombre, edadMeses, pesoKg, estado);
        setTutor(tutor);
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().length() < 2
                || nombre.trim().length() > 40) {
            throw new IllegalArgumentException(
                    "El nombre debe tener entre 2 y 40 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(int edadMeses) {
        if (edadMeses < 1 || edadMeses > 360) {
            throw new IllegalArgumentException(
                    "La edad debe estar entre 1 y 360 meses.");
        }
        this.edadMeses = edadMeses;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        if (pesoKg < 0.05 || pesoKg > 120) {
            throw new IllegalArgumentException(
                    "El peso debe estar entre 0.05 y 120 kg.");
        }
        this.pesoKg = pesoKg;
    }

    public EstadoMascota getEstado() {
        return estado;
    }

    public void setEstado(EstadoMascota estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }
        this.estado = estado;
    }

    public Tutor getTutor() {
        return tutor;
    }

    public void setTutor(Tutor tutor) {
        if (tutor == null) {
            throw new IllegalArgumentException("La mascota debe tener un tutor.");
        }
        this.tutor = tutor;
    }

    public abstract double calcularCostoAtencion();
}

