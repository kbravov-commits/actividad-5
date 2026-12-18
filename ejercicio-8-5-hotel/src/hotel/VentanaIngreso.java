package hotel;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Cuadro de diálogo para registrar la fecha de ingreso y los datos
 * del huésped que ocupará una habitación.
 */
public class VentanaIngreso extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final Hotel hotel;
    private final int numeroHabitacion;

    private Container contenedor;
    private JTextField campoFechaIngreso;
    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JTextField campoDocumento;
    private JButton btnRegistrar;
    private JButton btnCancelar;

    public VentanaIngreso(JFrame propietario, Hotel hotel, int numeroHabitacion) {
        super(propietario, "Ingreso", true);
        this.hotel = hotel;
        this.numeroHabitacion = numeroHabitacion;
        inicio();
        setSize(480, 470);
        setResizable(false);
        setLocationRelativeTo(propietario);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        campoFechaIngreso = crearCampo("campoFechaIngreso");
        campoFechaIngreso.setText(LocalDate.now().format(Huesped.FORMATO_FECHA));
        campoNombre = crearCampo("campoNombre");
        campoApellidos = crearCampo("campoApellidos");
        campoDocumento = crearCampo("campoDocumento");

        // Formulario con GridBagLayout: etiqueta a la izquierda, campo a la derecha
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setOpaque(false);
        agregarFila(formulario, 0, "Fecha de ingreso (dd/mm/aaaa)", campoFechaIngreso);
        agregarFila(formulario, 1, "Nombre", campoNombre);
        agregarFila(formulario, 2, "Apellidos", campoApellidos);
        agregarFila(formulario, 3, "Documento de identidad", campoDocumento);

        btnRegistrar = Tema.crearBoton("Registrar ingreso", Tema.VERDE);
        btnCancelar = Tema.crearBoton("Cancelar", Tema.GRIS);
        btnRegistrar.setName("btnRegistrar");
        btnCancelar.setName("btnCancelar");
        btnRegistrar.addActionListener(this);
        btnCancelar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        botones.add(btnRegistrar);
        botones.add(btnCancelar);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(Tema.crearTarjeta("Datos del huésped (obligatorios)", formulario), BorderLayout.CENTER);
        cuerpo.add(botones, BorderLayout.SOUTH);

        Habitacion habitacion = hotel.getHabitacion(numeroHabitacion);
        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Habitación " + numeroHabitacion,
                "Precio: " + Tema.formatoPesos(habitacion.getPrecioDia()) + " por día"),
                BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        getRootPane().setDefaultButton(btnRegistrar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCancelar) {
            dispose();
        } else if (evento.getSource() == btnRegistrar) {
            registrarIngreso();
        }
    }

    /** Valida los campos; si están bien registra al huésped en la habitación. */
    private void registrarIngreso() {
        List<String> errores = new ArrayList<>();

        String textoFecha = campoFechaIngreso.getText().trim();
        LocalDate fechaIngreso = Huesped.convertirFecha(textoFecha);
        if (textoFecha.isEmpty()) {
            errores.add("Fecha de ingreso: es obligatoria.");
        } else if (fechaIngreso == null) {
            errores.add("Fecha de ingreso: use el formato dd/mm/aaaa (ej. 18/12/2026).");
        }

        String nombre = campoNombre.getText().trim();
        String apellidos = campoApellidos.getText().trim();
        String documento = campoDocumento.getText().trim();
        validarLetras(nombre, "Nombre", errores);
        validarLetras(apellidos, "Apellidos", errores);
        if (documento.isEmpty()) {
            errores.add("Documento de identidad: es obligatorio.");
        } else if (!documento.matches("\\d{5,12}")) {
            errores.add("Documento de identidad: solo números, entre 5 y 12 dígitos.");
        }

        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Revise los siguientes datos:\n\n• "
                    + String.join("\n• ", errores), "Revise los datos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Huesped huesped = new Huesped(nombre, apellidos, documento, fechaIngreso);
        if (!hotel.registrarIngreso(numeroHabitacion, huesped)) {
            JOptionPane.showMessageDialog(this, "La habitación " + numeroHabitacion
                    + " ya está ocupada.", "Habitación ocupada", JOptionPane.ERROR_MESSAGE);
            return;
        }
        JOptionPane.showMessageDialog(this, "El huésped " + huesped.getNombreCompleto()
                + " quedó registrado en la habitación " + numeroHabitacion
                + "\ndesde el " + fechaIngreso.format(Huesped.FORMATO_FECHA) + ".",
                "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
        dispose();
    }

    private void validarLetras(String texto, String nombreCampo, List<String> errores) {
        if (texto.isEmpty()) {
            errores.add(nombreCampo + ": es obligatorio.");
        } else if (!texto.matches("[\\p{L} .'-]+")) {
            errores.add(nombreCampo + ": solo puede tener letras.");
        }
    }

    private JTextField crearCampo(String nombre) {
        JTextField campo = new JTextField(14);
        campo.setName(nombre);
        Tema.estilizarCampo(campo);
        return campo;
    }

    private void agregarFila(JPanel panel, int fila, String etiqueta, JTextField campo) {
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0;
        g.gridy = fila * 2;
        g.anchor = GridBagConstraints.WEST;
        g.insets = new Insets(fila == 0 ? 0 : 10, 0, 3, 0);
        panel.add(Tema.crearEtiqueta(etiqueta), g);
        g.gridy = fila * 2 + 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        g.weightx = 1;
        g.insets = new Insets(0, 0, 0, 0);
        panel.add(campo, g);
    }
}
