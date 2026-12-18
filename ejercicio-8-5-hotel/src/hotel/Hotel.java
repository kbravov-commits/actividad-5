package hotel;

import java.time.LocalDate;

/**
 * Hotel con diez habitaciones simples: de la 1 a la 5 cuestan $120.000 por día
 * y de la 6 a la 10, $160.000 por día.
 */
public class Hotel {

    public static final int CANTIDAD_HABITACIONES = 10;
    public static final double PRECIO_BAJO = 120000;
    public static final double PRECIO_ALTO = 160000;

    private final Habitacion[] habitaciones;

    public Hotel() {
        habitaciones = new Habitacion[CANTIDAD_HABITACIONES];
        for (int i = 0; i < CANTIDAD_HABITACIONES; i++) {
            int numero = i + 1;
            habitaciones[i] = new Habitacion(numero, numero <= 5 ? PRECIO_BAJO : PRECIO_ALTO);
        }
    }

    /** Devuelve la habitación con ese número (de 1 a 10). */
    public Habitacion getHabitacion(int numero) {
        if (!esNumeroValido(numero)) {
            throw new IllegalArgumentException("No existe la habitación " + numero);
        }
        return habitaciones[numero - 1];
    }

    public Habitacion[] getHabitaciones() {
        return habitaciones.clone();
    }

    public boolean esNumeroValido(int numero) {
        return numero >= 1 && numero <= CANTIDAD_HABITACIONES;
    }

    public boolean estaOcupada(int numero) {
        return !getHabitacion(numero).isDisponible();
    }

    /** Fecha en que ingresó el huésped de una habitación ocupada (null si está disponible). */
    public LocalDate buscarFechaIngreso(int numero) {
        Huesped huesped = getHabitacion(numero).getHuesped();
        return huesped == null ? null : huesped.getFechaIngreso();
    }

    public int contarDisponibles() {
        int disponibles = 0;
        for (Habitacion h : habitaciones) {
            if (h.isDisponible()) {
                disponibles++;
            }
        }
        return disponibles;
    }

    /** Registra el ingreso del huésped. Devuelve false si la habitación ya estaba ocupada. */
    public boolean registrarIngreso(int numero, Huesped huesped) {
        Habitacion habitacion = getHabitacion(numero);
        if (!habitacion.isDisponible()) {
            return false;
        }
        habitacion.ocupar(huesped);
        return true;
    }

    /** Registra la salida del huésped: la habitación queda disponible. */
    public void registrarSalida(int numero) {
        getHabitacion(numero).liberar();
    }
}
