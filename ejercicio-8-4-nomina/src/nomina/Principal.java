package nomina;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada del programa de nómina.
 */
public class Principal {

    public static void main(String[] args) {
        Tema.aplicar();
        ListaEmpleados listaEmpleados = new ListaEmpleados();
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(listaEmpleados).setVisible(true));
    }
}
