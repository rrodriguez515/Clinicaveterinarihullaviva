
package duoc.com.clinicaveterinariahuellaviva.model;

public class Perro extends Mascota {

    private TamanoPerro tamano;
    private EstadoVacuna vacunaAntirrabica;

    public Perro(String codigoFicha, String nombre, int edadMeses,
                 double pesoKg, EstadoMascota estado, Tutor tutor,
                 TamanoPerro tamano, EstadoVacuna vacunaAntirrabica) {

        super(codigoFicha, nombre, edadMeses, pesoKg, estado, tutor);
        setTamano(tamano);
        setVacunaAntirrabica(vacunaAntirrabica);
    }

    public TamanoPerro getTamano() {
        return tamano;
    }

    public void setTamano(TamanoPerro tamano) {
        if (tamano == null) {
            throw new IllegalArgumentException("El tamaño es obligatorio.");
        }
        this.tamano = tamano;
    }

    public EstadoVacuna getVacunaAntirrabica() {
        return vacunaAntirrabica;
    }

    public void setVacunaAntirrabica(EstadoVacuna vacunaAntirrabica) {
        if (vacunaAntirrabica == null) {
            throw new IllegalArgumentException("El estado de la vacuna es obligatorio.");
        }
        this.vacunaAntirrabica = vacunaAntirrabica;
    }

    @Override
    public double calcularCostoAtencion() {
        double costo = 25000;

        if (tamano == TamanoPerro.GRANDE) {
            costo += 8000;
        }

        if (vacunaAntirrabica == EstadoVacuna.VENCIDA) {
            costo += 10000;
        }

        return costo;
    }

    @Override
    public String generarResumenClinico() {
        return "Perro: " + getNombre()
                + " | Tamaño: " + tamano
                + " | Vacuna antirrábica: " + vacunaAntirrabica;
    }

    @Override
    public boolean requiereObservacionEspecial() {
        return vacunaAntirrabica == EstadoVacuna.VENCIDA;
    }
}
