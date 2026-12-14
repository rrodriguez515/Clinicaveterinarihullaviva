
package duoc.com.clinicaveterinariahuellaviva.model;

public class Ave extends Mascota {

    private EspecieAve especieAve;
    private int envergaduraAlasCm;

    public Ave(String codigoFicha, String nombre, int edadMeses,
               double pesoKg, EstadoMascota estado, Tutor tutor,
               EspecieAve especieAve, int envergaduraAlasCm) {

        super(codigoFicha, nombre, edadMeses, pesoKg, estado, tutor);
        setEspecieAve(especieAve);
        setEnvergaduraAlasCm(envergaduraAlasCm);
    }

    public EspecieAve getEspecieAve() {
        return especieAve;
    }

    public void setEspecieAve(EspecieAve especieAve) {
        if (especieAve == null) {
            throw new IllegalArgumentException("La especie del ave es obligatoria.");
        }
        this.especieAve = especieAve;
    }

    public int getEnvergaduraAlasCm() {
        return envergaduraAlasCm;
    }

    public void setEnvergaduraAlasCm(int envergaduraAlasCm) {
        if (envergaduraAlasCm < 10 || envergaduraAlasCm > 120) {
            throw new IllegalArgumentException("La envergadura debe estar entre 10 y 120 cm.");
        }
        this.envergaduraAlasCm = envergaduraAlasCm;
    }

    @Override
    public double calcularCostoAtencion() {
        double costo = 20000;

        if (envergaduraAlasCm > 40) {
            costo += 7000;
        }

        if (especieAve == EspecieAve.LORO) {
            costo += 5000;
        }

        return costo;
    }

    @Override
    public String generarResumenClinico() {
        return "Ave: " + getNombre()
                + " | Especie: " + especieAve
                + " | Envergadura: " + envergaduraAlasCm + " cm";
    }

    @Override
    public boolean requiereObservacionEspecial() {
        return envergaduraAlasCm > 40;
    }
}
