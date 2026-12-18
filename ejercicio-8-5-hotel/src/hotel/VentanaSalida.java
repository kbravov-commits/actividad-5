package hotel;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Cuadro de diálogo para registrar la salida de un huésped: se ingresa la fecha
 * de salida, se calculan los días y el total a pagar, y se libera la habitación.
 */
public class VentanaSalida extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Hotel hotel;
    private final int numeroHabitacion;
    private final Habitacion habitacion;
    private final Huesped huesped;

    private Container contenedor;
    private JTextField campoFechaSalida;
    private JLabel lblAviso;
    private JLabel lblDias;
    private JLabel lblTotal;
    private JButton btnCalcular;
    private JButton btnRegistrarSalida;
    private JButton btnCancelar;

    public VentanaSalida(JFrame propietario, Hotel hotel, int numeroHabitacion) {
        super(propietario, "Salida de huésped", true);
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        this.habitacion = hotel.getHabitacion(numeroHabitacion);
        this.huesped = habitacion.getHuesped();
        inicio();
        setSize(520, 560);
        setResizable(false);
        setLocationRelativeTo(propietario);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        // Datos del alojamiento (GridLayout de 4 x 2)
        JPanel datos = new JPanel(new GridLayout(4, 2, 10, 6));
        datos.setOpaque(false);
        agregarDato(datos, "Huésped", huesped.getNombreCompleto());
        agregarDato(datos, "Documento", huesped.getDocumentoIdentidad());
        agregarDato(datos, "Fecha de ingreso", huesped.getFechaIngreso().format(Huesped.FORMATO_FECHA));
        agregarDato(datos, "Precio por día", Tema.formatoPesos(habitacion.getPrecioDia()));

        // Fecha de salida y cálculo
        campoFechaSalida = new JTextField(12);
        campoFechaSalida.setName("campoFechaSalida");
        Tema.estilizarCampo(campoFechaSalida);
        campoFechaSalida.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validarFechaSalida();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validarFechaSalida();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                validarFechaSalida();
            }
        });
        btnCalcular = Tema.crearBoton("Calcular", Tema.AZUL);
        btnCalcular.setName("btnCalcular");
        btnCalcular.addActionListener(this);
        lblAviso = new JLabel(" ");
        lblAviso.setFont(Tema.fuente(Font.PLAIN, 12f));

        JPanel filaFecha = new JPanel(new BorderLayout(10, 0));
        filaFecha.setOpaque(false);
        filaFecha.add(campoFechaSalida, BorderLayout.CENTER);
        filaFecha.add(btnCalcular, BorderLayout.EAST);

        lblDias = crearResultado("—");
        lblTotal = crearResultado("—");
        lblDias.setName("lblDias");
        lblTotal.setName("lblTotal");
        JPanel resultados = new JPanel(new GridLayout(2, 2, 10, 6));
        resultados.setOpaque(false);
        resultados.add(Tema.crearEtiqueta("Cantidad de días"));
        resultados.add(lblDias);
        resultados.add(Tema.crearEtiqueta("Total a pagar"));
        resultados.add(lblTotal);

        JPanel salida = new JPanel(new BorderLayout(0, 8));
        salida.setOpaque(false);
        salida.add(filaFecha, BorderLayout.NORTH);
        salida.add(lblAviso, BorderLayout.CENTER);
        salida.add(resultados, BorderLayout.SOUTH);

        btnRegistrarSalida = Tema.crearBoton("Registrar salida", Tema.NARANJA);
        btnCancelar = Tema.crearBoton("Cancelar", Tema.GRIS);
        btnRegistrarSalida.setName("btnRegistrarSalida");
        btnCancelar.setName("btnCancelar");
        btnRegistrarSalida.addActionListener(this);
        btnCancelar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        botones.add(btnRegistrarSalida);
        botones.add(btnCancelar);

        JPanel tarjetas = new JPanel(new BorderLayout(0, 12));
        tarjetas.setOpaque(false);
        tarjetas.add(Tema.crearTarjeta("Datos del alojamiento", datos), BorderLayout.NORTH);
        tarjetas.add(Tema.crearTarjeta("Fecha de salida (dd/mm/aaaa)", salida), BorderLayout.CENTER);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(tarjetas, BorderLayout.CENTER);
        cuerpo.add(botones, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Habitación " + numeroHabitacion, "Registro de salida"),
                BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);

        validarFechaSalida();
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        Object origen = evento.getSource();
        if (origen == btnCalcular) {
            calcularTotal();
        } else if (origen == btnRegistrarSalida) {
            registrarSalida();
        } else if (origen == btnCancelar) {
            huesped.setFechaSalida(null);
            dispose();
        }
    }

    /**
     * Revisa la fecha mientras se escribe. El botón Calcular solo se habilita
     * si la fecha es válida y posterior a la fecha de ingreso.
     */
    private void validarFechaSalida() {
        String texto = campoFechaSalida.getText().trim();
        LocalDate fechaSalida = Huesped.convertirFecha(texto);
        boolean valida = fechaSalida != null && fechaSalida.isAfter(huesped.getFechaIngreso());

        btnCalcular.setEnabled(valida);
        btnRegistrarSalida.setEnabled(false);
        lblDias.setText("—");
        lblTotal.setText("—");

        if (texto.isEmpty()) {
            mostrarAviso("Escriba la fecha de salida.", Tema.TEXTO_SUAVE);
        } else if (fechaSalida == null) {
            mostrarAviso("Formato inválido. Use dd/mm/aaaa.", Tema.ROJO);
        } else if (!valida) {
            mostrarAviso("La fecha de salida debe ser posterior al "
                    + huesped.getFechaIngreso().format(Huesped.FORMATO_FECHA) + ".", Tema.ROJO);
        } else {
            mostrarAviso("Fecha correcta. Presione Calcular.", Tema.VERDE);
        }
    }

    /** Calcula los días de alojamiento y el total a pagar. */
    private void calcularTotal() {
        LocalDate fechaSalida = Huesped.convertirFecha(campoFechaSalida.getText());
        huesped.setFechaSalida(fechaSalida);
        long dias = huesped.calcularDiasAlojamiento();
        lblDias.setText(dias == 1 ? "1 día" : dias + " días");
        lblTotal.setText(Tema.formatoPesos(habitacion.calcularTotalPagar()));
        btnRegistrarSalida.setEnabled(true);
    }

    /** Confirma y libera la habitación. */
    private void registrarSalida() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Registrar la salida de " + huesped.getNombreCompleto() + " y dejar disponible"
                        + "\nla habitación " + numeroHabitacion + "? Total a pagar: "
                        + Tema.formatoPesos(habitacion.calcularTotalPagar()),
                "Registrar salida", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        hotel.registrarSalida(numeroHabitacion);
        JOptionPane.showMessageDialog(this, "La habitación " + numeroHabitacion + " quedó disponible.",
                "Salida registrada", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void mostrarAviso(String texto, java.awt.Color color) {
        lblAviso.setText(texto);
        lblAviso.setForeground(color);
    }

    private void agregarDato(JPanel panel, String etiqueta, String valor) {
        panel.add(Tema.crearEtiqueta(etiqueta));
        JLabel lblValor = new JLabel(valor);
        lblValor.setFont(Tema.fuente(Font.PLAIN, 14f));
        lblValor.setForeground(Tema.TEXTO);
        panel.add(lblValor);
    }

    private JLabel crearResultado(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(Tema.fuente(Font.BOLD, 18f));
        etiqueta.setForeground(Tema.VERDE_OSCURO);
        return etiqueta;
    }
}
