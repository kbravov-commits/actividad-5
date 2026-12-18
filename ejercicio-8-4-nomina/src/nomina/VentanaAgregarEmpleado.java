package nomina;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;

/**
 * Cuadro de diálogo modal para ingresar los datos de un empleado
 * y agregarlo a la lista de empleados.
 */
public class VentanaAgregarEmpleado extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final ListaEmpleados listaEmpleados;

    private Container contenedor;
    private JTextField campoNombre;
    private JTextField campoApellidos;
    private JList<TipoCargo> listaCargo;
    private JRadioButton masculino;
    private JRadioButton femenino;
    private ButtonGroup grupoGenero;
    private JTextField campoSalarioDia;
    private JSpinner campoDias;
    private JTextField campoOtrosIngresos;
    private JTextField campoPagosSalud;
    private JTextField campoAportePensiones;
    private JButton btnAgregar;
    private JButton btnLimpiar;
    private JButton btnCerrar;

    public VentanaAgregarEmpleado(JFrame propietario, ListaEmpleados listaEmpleados) {
        super(propietario, "Agregar empleado", true); // true = cuadro de diálogo modal
        this.listaEmpleados = listaEmpleados;
        inicio();
        setSize(700, 520);
        setResizable(false);
        setLocationRelativeTo(propietario);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        campoNombre = crearCampo("campoNombre");
        campoApellidos = crearCampo("campoApellidos");
        campoSalarioDia = crearCampo("campoSalarioDia");
        campoOtrosIngresos = crearCampo("campoOtrosIngresos");
        campoPagosSalud = crearCampo("campoPagosSalud");
        campoAportePensiones = crearCampo("campoAportePensiones");

        listaCargo = new JList<>(TipoCargo.values());
        listaCargo.setName("listaCargo");
        listaCargo.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaCargo.setVisibleRowCount(3);
        listaCargo.setSelectionBackground(Tema.VERDE_SUAVE);
        listaCargo.setSelectionForeground(Tema.TEXTO);
        listaCargo.setFixedCellHeight(24);
        listaCargo.setBorder(BorderFactory.createLineBorder(Tema.BORDE, 1, true));

        masculino = new JRadioButton("Masculino");
        femenino = new JRadioButton("Femenino");
        masculino.setName("masculino");
        femenino.setName("femenino");
        masculino.setOpaque(false);
        femenino.setOpaque(false);
        grupoGenero = new ButtonGroup();
        grupoGenero.add(masculino);
        grupoGenero.add(femenino);
        JPanel panelGenero = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panelGenero.setOpaque(false);
        panelGenero.add(masculino);
        panelGenero.add(femenino);

        campoDias = new JSpinner(new SpinnerNumberModel(30, 1, 31, 1));
        campoDias.setName("campoDias");

        // Tarjeta de datos personales
        JPanel personales = crearFormulario(
                new String[]{"Nombre", "Apellidos", "Cargo", "Género"},
                new JComponent[]{campoNombre, campoApellidos, listaCargo, panelGenero});

        // Tarjeta de datos de pago
        JPanel pago = crearFormulario(
                new String[]{"Salario por día", "Días trabajados al mes", "Otros ingresos",
                    "Pagos por salud", "Aporte pensiones"},
                new JComponent[]{campoSalarioDia, campoDias, campoOtrosIngresos,
                    campoPagosSalud, campoAportePensiones});

        JPanel tarjetas = new JPanel(new GridLayout(1, 2, 14, 0));
        tarjetas.setOpaque(false);
        tarjetas.add(Tema.crearTarjeta("Datos personales", personales));
        tarjetas.add(Tema.crearTarjeta("Datos de pago (en pesos)", pago));

        btnAgregar = Tema.crearBoton("Agregar", Tema.VERDE);
        btnLimpiar = Tema.crearBoton("Limpiar", Tema.GRIS);
        btnCerrar = Tema.crearBoton("Cerrar", Tema.ROJO);
        btnAgregar.setName("btnAgregar");
        btnLimpiar.setName("btnLimpiar");
        btnCerrar.setName("btnCerrar");
        btnAgregar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        btnCerrar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        botones.add(btnAgregar);
        botones.add(btnLimpiar);
        botones.add(btnCerrar);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(tarjetas, BorderLayout.CENTER);
        cuerpo.add(botones, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Agregar empleado",
                "Todos los campos son obligatorios"), BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        getRootPane().setDefaultButton(btnAgregar);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnAgregar) {
            agregarEmpleado();
        } else if (evento.getSource() == btnLimpiar) {
            limpiarCampos();
        } else if (evento.getSource() == btnCerrar) {
            dispose();
        }
    }

    /** Valida los datos; si son correctos crea el empleado y lo agrega a la lista. */
    private void agregarEmpleado() {
        List<String> errores = new ArrayList<>();

        String nombre = leerTextoLetras(campoNombre, "Nombre", errores);
        String apellidos = leerTextoLetras(campoApellidos, "Apellidos", errores);
        TipoCargo cargo = listaCargo.getSelectedValue();
        if (cargo == null) {
            errores.add("Seleccione el cargo.");
        }
        TipoGenero genero = null;
        if (masculino.isSelected()) {
            genero = TipoGenero.MASCULINO;
        } else if (femenino.isSelected()) {
            genero = TipoGenero.FEMENINO;
        } else {
            errores.add("Seleccione el género.");
        }
        int erroresAntes = errores.size();
        double salarioDia = leerValor(campoSalarioDia, "Salario por día", errores);
        if (errores.size() == erroresAntes && salarioDia <= 0) {
            errores.add("Salario por día: debe ser mayor que cero.");
        }
        int dias = (Integer) campoDias.getValue();
        double otrosIngresos = leerValor(campoOtrosIngresos, "Otros ingresos", errores);
        double pagosSalud = leerValor(campoPagosSalud, "Pagos por salud", errores);
        double aportePensiones = leerValor(campoAportePensiones, "Aporte pensiones", errores);

        if (!errores.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Revise los siguientes datos:\n\n• "
                    + String.join("\n• ", errores), "Revise los datos",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        Empleado empleado = new Empleado(nombre, apellidos, cargo, genero, salarioDia, dias,
                otrosIngresos, pagosSalud, aportePensiones);
        listaEmpleados.agregarEmpleado(empleado);
        JOptionPane.showMessageDialog(this, "Se agregó a " + nombre + " " + apellidos + ".\n"
                + "Salario mensual: " + Tema.formatoPesos(empleado.calcularSalarioMensual()),
                "Empleado agregado", JOptionPane.INFORMATION_MESSAGE);
        limpiarCampos();
    }

    /** Deja el formulario en blanco para ingresar otro empleado. */
    private void limpiarCampos() {
        campoNombre.setText("");
        campoApellidos.setText("");
        listaCargo.clearSelection();
        grupoGenero.clearSelection();
        campoSalarioDia.setText("");
        campoDias.setValue(30);
        campoOtrosIngresos.setText("");
        campoPagosSalud.setText("");
        campoAportePensiones.setText("");
        campoNombre.requestFocus();
    }

    /** Lee un campo que solo admite letras y espacios. */
    private String leerTextoLetras(JTextField campo, String nombreCampo, List<String> errores) {
        String texto = campo.getText().trim();
        if (texto.isEmpty()) {
            errores.add(nombreCampo + ": es obligatorio.");
        } else if (!texto.matches("[\\p{L} .'-]+")) {
            errores.add(nombreCampo + ": solo puede tener letras.");
        }
        return texto;
    }

    /**
     * Lee un valor en pesos. Acepta solo dígitos y hasta dos decimales,
     * sin separadores de miles (por ejemplo 150000 o 150000,50).
     */
    private double leerValor(JTextField campo, String nombreCampo, List<String> errores) {
        String texto = campo.getText().trim().replace("$", "").replace(" ", "");
        if (texto.isEmpty()) {
            errores.add(nombreCampo + ": es obligatorio.");
            return 0;
        }
        if (!texto.matches("\\d+([.,]\\d{1,2})?")) {
            errores.add(nombreCampo + ": escriba solo números, sin puntos de miles (ej. 150000).");
            return 0;
        }
        return Double.parseDouble(texto.replace(',', '.'));
    }

    private JTextField crearCampo(String nombre) {
        JTextField campo = new JTextField(12);
        campo.setName(nombre);
        Tema.estilizarCampo(campo);
        return campo;
    }

    /** Arma una columna de etiquetas y campos con GridBagLayout. */
    private JPanel crearFormulario(String[] etiquetas, JComponent[] campos) {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setOpaque(false);
        GridBagConstraints g = new GridBagConstraints();
        for (int i = 0; i < etiquetas.length; i++) {
            g.gridx = 0;
            g.gridy = i * 2;
            g.anchor = GridBagConstraints.WEST;
            g.fill = GridBagConstraints.NONE;
            g.weightx = 1;
            g.insets = new Insets(i == 0 ? 0 : 8, 0, 3, 0);
            panel.add(Tema.crearEtiqueta(etiquetas[i]), g);
            g.gridy = i * 2 + 1;
            g.fill = GridBagConstraints.HORIZONTAL;
            g.insets = new Insets(0, 0, 0, 0);
            panel.add(campos[i], g);
        }
        g.gridy = etiquetas.length * 2;
        g.weighty = 1;
        panel.add(Box.createVerticalGlue(), g);
        return panel;
    }
}
