
package duoc.com.clinicaveterinariahuellaviva.model;

public class Gato extends Mascota {

    private EstiloVida estiloVida;
    private Esterilizado esterilizado;

    public Gato(String codigoFicha, String nombre, int edadMeses,
                double pesoKg, EstadoMascota estado, Tutor tutor,
                EstiloVida estiloVida, Esterilizado esterilizado) {

        super(codigoFicha, nombre, edadMeses, pesoKg, estado, tutor);
        setEstiloVida(estiloVida);
        setEsterilizado(esterilizado);
    }

    public EstiloVida getEstiloVida() {
        return estiloVida;
    }

    public void setEstiloVida(EstiloVida estiloVida) {
        if (estiloVida == null) {
            throw new IllegalArgumentException("El estilo de vida es obligatorio.");
        }
        this.estiloVida = estiloVida;
    }

    public Esterilizado getEsterilizado() {
        return esterilizado;
    }

    public void setEsterilizado(Esterilizado esterilizado) {
        if (esterilizado == null) {
            throw new IllegalArgumentException("El estado de esterilización es obligatorio.");
        }
        this.esterilizado = esterilizado;
    }

    @Override
    public double calcularCostoAtencion() {
        double costo = 22000;

        if (estiloVida == EstiloVida.EXTERIOR) {
            costo += 6000;
        }

        if (esterilizado == Esterilizado.NO) {
            costo += 5000;
        }

        return costo;
    }

    @Override
    public String generarResumenClinico() {
        return "Gato: " + getNombre()
                + " | Estilo de vida: " + estiloVida
                + " | Esterilizado: " + esterilizado;
    }

    @Override
    public boolean requiereObservacionEspecial() {
        return estiloVida == EstiloVida.EXTERIOR
                && esterilizado == Esterilizado.NO;
    }
}
