package hotel;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/**
 * Muestra las diez habitaciones con su estado (GridLayout de 2 x 5)
 * y permite escoger la habitación a ocupar.
 */
public class VentanaHabitaciones extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private static final Color FONDO_DISPONIBLE = new Color(0xE8F5E9);
    private static final Color FONDO_OCUPADA = new Color(0xFDECEA);

    private final JFrame propietario;
    private final Hotel hotel;

    private Container contenedor;
    private JPanel panelHabitaciones;
    private JLabel[] etiquetasEstado;
    private JSpinner campoNumero;
    private JButton btnAceptar;
    private JButton btnCancelar;

    public VentanaHabitaciones(JFrame propietario, Hotel hotel) {
        super(propietario, "Habitaciones", true);
        this.propietario = propietario;
        this.hotel = hotel;
        inicio();
        setSize(820, 470);
        setResizable(false);
        setLocationRelativeTo(propietario);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        // Cuadrícula con las 10 habitaciones
        panelHabitaciones = new JPanel(new GridLayout(2, 5, 10, 10));
        panelHabitaciones.setOpaque(false);
        etiquetasEstado = new JLabel[Hotel.CANTIDAD_HABITACIONES];
        for (Habitacion habitacion : hotel.getHabitaciones()) {
            panelHabitaciones.add(crearTarjetaHabitacion(habitacion));
        }

        // Selección de la habitación a ocupar
        campoNumero = new JSpinner(new SpinnerNumberModel(primeraDisponible(), 1,
                Hotel.CANTIDAD_HABITACIONES, 1));
        campoNumero.setName("campoNumero");
        campoNumero.setFont(Tema.fuente(Font.BOLD, 14f));
        btnAceptar = Tema.crearBoton("Aceptar", Tema.VERDE);
        btnCancelar = Tema.crearBoton("Cancelar", Tema.GRIS);
        btnAceptar.setName("btnAceptar");
        btnCancelar.setName("btnCancelar");
        btnAceptar.addActionListener(this);
        btnCancelar.addActionListener(this);

        JPanel seleccion = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 0));
        seleccion.setOpaque(false);
        seleccion.add(Tema.crearEtiqueta("Habitación a ocupar:"));
        seleccion.add(campoNumero);
        seleccion.add(btnAceptar);
        seleccion.add(btnCancelar);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(panelHabitaciones, BorderLayout.CENTER);
        cuerpo.add(seleccion, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Habitaciones del hotel",
                hotel.contarDisponibles() + " de " + Hotel.CANTIDAD_HABITACIONES + " disponibles"),
                BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        getRootPane().setDefaultButton(btnAceptar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCancelar) {
            dispose();
            return;
        }
        int numero = (Integer) campoNumero.getValue();
        if (hotel.estaOcupada(numero)) {
            JOptionPane.showMessageDialog(this,
                    "La habitación " + numero + " no está disponible. Escoja otra.",
                    "Habitación ocupada", JOptionPane.ERROR_MESSAGE);
            return;
        }
        dispose();
        new VentanaIngreso(propietario, hotel, numero).setVisible(true);
    }

    /** Tarjeta con el número, el precio y el estado de una habitación (BorderLayout). */
    private JPanel crearTarjetaHabitacion(Habitacion habitacion) {
        boolean disponible = habitacion.isDisponible();

        JLabel lblNumero = new JLabel("Habitación " + habitacion.getNumero());
        lblNumero.setFont(Tema.fuente(Font.BOLD, 14f));
        lblNumero.setForeground(Tema.TEXTO);
        JLabel lblPrecio = new JLabel(Tema.formatoPesos(habitacion.getPrecioDia()) + " / día");
        lblPrecio.setForeground(Tema.TEXTO_SUAVE);

        JLabel lblEstado = new JLabel(disponible ? "Disponible" : "No disponible");
        lblEstado.setName("estado" + habitacion.getNumero());
        lblEstado.setFont(Tema.fuente(Font.BOLD, 13f));
        lblEstado.setForeground(disponible ? Tema.VERDE : Tema.ROJO);
        etiquetasEstado[habitacion.getNumero() - 1] = lblEstado;

        JPanel tarjeta = new JPanel(new BorderLayout(0, 4));
        tarjeta.setBackground(disponible ? FONDO_DISPONIBLE : FONDO_OCUPADA);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, disponible ? Tema.VERDE : Tema.ROJO),
                BorderFactory.createEmptyBorder(10, 12, 10, 10)));
        tarjeta.add(lblNumero, BorderLayout.NORTH);
        tarjeta.add(lblPrecio, BorderLayout.CENTER);
        tarjeta.add(lblEstado, BorderLayout.SOUTH);
        if (!disponible) {
            tarjeta.setToolTipText("Ocupada por " + habitacion.getHuesped().getNombreCompleto());
        }
        return tarjeta;
    }

    private int primeraDisponible() {
        for (Habitacion h : hotel.getHabitaciones()) {
            if (h.isDisponible()) {
                return h.getNumero();
            }
        }
        return 1;
    }
}
