package hotel;

/**
 * Habitación simple del hotel. Puede estar disponible u ocupada por un huésped.
 */
public class Habitacion {

    private int numero;
    private boolean disponible;
    private double precioDia;
    private Huesped huesped;

    public Habitacion(int numero, double precioDia) {
        this.numero = numero;
        this.precioDia = precioDia;
        this.disponible = true;
    }

    /** Asigna el huésped y marca la habitación como no disponible. */
    public void ocupar(Huesped huesped) {
        this.huesped = huesped;
        this.disponible = false;
    }

    /** Retira al huésped y deja la habitación disponible. */
    public void liberar() {
        this.huesped = null;
        this.disponible = true;
    }

    /** Total a pagar = días de alojamiento * precio por día. */
    public double calcularTotalPagar() {
        if (huesped == null) {
            return 0;
        }
        return huesped.calcularDiasAlojamiento() * precioDia;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public double getPrecioDia() {
        return precioDia;
    }

    public void setPrecioDia(double precioDia) {
        this.precioDia = precioDia;
    }

    public Huesped getHuesped() {
        return huesped;
    }

    public void setHuesped(Huesped huesped) {
        this.huesped = huesped;
    }
}
