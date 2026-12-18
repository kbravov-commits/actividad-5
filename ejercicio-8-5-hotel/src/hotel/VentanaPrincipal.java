package hotel;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

/**
 * Ventana principal del hotel con el menú: Consultar habitaciones
 * y Salida de huéspedes.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Hotel hotel;

    private Container contenedor;
    private JMenuBar barraMenu;
    private JMenu menu;
    private JMenuItem itemConsultar;
    private JMenuItem itemSalida;
    private JMenuItem itemSalir;
    private JButton btnConsultar;
    private JButton btnSalida;
    private JLabel lblDisponibles;
    private JLabel lblOcupadas;

    public VentanaPrincipal(Hotel hotel) {
        this.hotel = hotel;
        inicio();
        setTitle("Hotel");
        setSize(560, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {
        barraMenu = new JMenuBar();
        barraMenu.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Tema.BORDE));
        menu = new JMenu("Menú");
        menu.setName("menu");
        menu.setMnemonic(KeyEvent.VK_M);
        itemConsultar = crearItem("Consultar habitaciones", "itemConsultar", KeyEvent.VK_H);
        itemSalida = crearItem("Salida de huéspedes", "itemSalida", KeyEvent.VK_S);
        itemSalir = crearItem("Salir", "itemSalir", KeyEvent.VK_Q);
        menu.add(itemConsultar);
        menu.add(itemSalida);
        menu.addSeparator();
        menu.add(itemSalir);
        barraMenu.add(menu);
        setJMenuBar(barraMenu);

        // Resumen (GridLayout de 3 filas x 2 columnas)
        lblDisponibles = crearValor();
        lblOcupadas = crearValor();
        JLabel lblPrecios = new JLabel("1 a 5: " + Tema.formatoPesos(Hotel.PRECIO_BAJO)
                + "  ·  6 a 10: " + Tema.formatoPesos(Hotel.PRECIO_ALTO));
        lblPrecios.setFont(Tema.fuente(Font.BOLD, 13f));
        lblPrecios.setForeground(Tema.TEXTO);
        JPanel resumen = new JPanel(new GridLayout(3, 2, 12, 8));
        resumen.setOpaque(false);
        resumen.add(Tema.crearEtiqueta("Habitaciones disponibles"));
        resumen.add(lblDisponibles);
        resumen.add(Tema.crearEtiqueta("Habitaciones ocupadas"));
        resumen.add(lblOcupadas);
        resumen.add(Tema.crearEtiqueta("Precio por día"));
        resumen.add(lblPrecios);

        btnConsultar = Tema.crearBoton("Consultar habitaciones", Tema.VERDE);
        btnSalida = Tema.crearBoton("Salida de huéspedes", Tema.NARANJA);
        btnConsultar.setName("btnConsultar");
        btnSalida.setName("btnSalida");
        btnConsultar.addActionListener(this);
        btnSalida.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        botones.add(btnConsultar);
        botones.add(btnSalida);

        JLabel ayuda = new JLabel("Use el menú o los botones para registrar ingresos y salidas.");
        ayuda.setForeground(Tema.TEXTO_SUAVE);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        cuerpo.add(Tema.crearTarjeta("Estado del hotel", resumen), BorderLayout.NORTH);
        cuerpo.add(ayuda, BorderLayout.CENTER);
        cuerpo.add(botones, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Hotel", "Ejercicio 8.5 · Gestión de contenidos"),
                BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        actualizarResumen();
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        Object origen = evento.getSource();
        if (origen == itemConsultar || origen == btnConsultar) {
            new VentanaHabitaciones(this, hotel).setVisible(true);
            actualizarResumen();
        } else if (origen == itemSalida || origen == btnSalida) {
            registrarSalida();
            actualizarResumen();
        } else if (origen == itemSalir) {
            dispose();
            System.exit(0);
        }
    }

    /** Pide el número de la habitación a entregar y abre la ventana de salida. */
    private void registrarSalida() {
        String respuesta = JOptionPane.showInputDialog(this,
                "Ingrese el número de la habitación a entregar (1 a 10):",
                "Salida de huéspedes", JOptionPane.QUESTION_MESSAGE);
        if (respuesta == null) {
            return; // El usuario canceló
        }
        int numero;
        try {
            numero = Integer.parseInt(respuesta.trim());
        } catch (NumberFormatException e) {
            mostrarError("\"" + respuesta.trim() + "\" no es un número de habitación válido.");
            return;
        }
        if (!hotel.esNumeroValido(numero)) {
            mostrarError("La habitación " + numero + " no existe. Las habitaciones van de la 1 a la 10.");
            return;
        }
        if (!hotel.estaOcupada(numero)) {
            mostrarError("La habitación " + numero + " no está ocupada.");
            return;
        }
        new VentanaSalida(this, hotel, numero).setVisible(true);
    }

    private void actualizarResumen() {
        int disponibles = hotel.contarDisponibles();
        lblDisponibles.setText(disponibles + " de " + Hotel.CANTIDAD_HABITACIONES);
        lblOcupadas.setText(String.valueOf(Hotel.CANTIDAD_HABITACIONES - disponibles));
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Salida de huéspedes", JOptionPane.ERROR_MESSAGE);
    }

    private JMenuItem crearItem(String texto, String nombre, int tecla) {
        JMenuItem item = new JMenuItem(texto);
        item.setName(nombre);
        item.setAccelerator(KeyStroke.getKeyStroke(tecla, InputEvent.CTRL_DOWN_MASK));
        item.addActionListener(this);
        return item;
    }

    private JLabel crearValor() {
        JLabel etiqueta = new JLabel();
        etiqueta.setFont(Tema.fuente(Font.BOLD, 18f));
        etiqueta.setForeground(Tema.VERDE_OSCURO);
        return etiqueta;
    }
}
