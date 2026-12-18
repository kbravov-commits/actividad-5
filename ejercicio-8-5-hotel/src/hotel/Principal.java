package hotel;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada del programa del hotel.
 */
public class Principal {

    public static void main(String[] args) {
        Tema.aplicar();
        Hotel hotel = new Hotel();
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(hotel).setVisible(true));
    }
}
