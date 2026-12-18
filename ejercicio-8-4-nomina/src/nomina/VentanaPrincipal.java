package nomina;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

/**
 * Ventana principal con la barra de menús: Agregar empleado,
 * Calcular nómina y Guardar archivo.
 */
public class VentanaPrincipal extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final ListaEmpleados listaEmpleados;

    private Container contenedor;
    private JMenuBar barraMenu;
    private JMenu menuNomina;
    private JMenuItem itemAgregar;
    private JMenuItem itemCalcular;
    private JMenuItem itemGuardar;
    private JMenuItem itemSalir;
    private JButton btnAgregar;
    private JButton btnCalcular;
    private JButton btnGuardar;
    private JLabel lblCantidad;
    private JLabel lblTotal;

    public VentanaPrincipal(ListaEmpleados listaEmpleados) {
        this.listaEmpleados = listaEmpleados;
        inicio();
        setTitle("Nómina");
        setSize(560, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    /** Crea la barra de menús y los componentes de la ventana. */
    private void inicio() {
        // Barra de menús
        barraMenu = new JMenuBar();
        barraMenu.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Tema.BORDE));
        menuNomina = new JMenu("Menú");
        menuNomina.setName("menuNomina");
        menuNomina.setMnemonic(KeyEvent.VK_M);
        itemAgregar = crearItem("Agregar empleado", "itemAgregar", KeyEvent.VK_A);
        itemCalcular = crearItem("Calcular nómina", "itemCalcular", KeyEvent.VK_N);
        itemGuardar = crearItem("Guardar archivo", "itemGuardar", KeyEvent.VK_G);
        itemSalir = crearItem("Salir", "itemSalir", KeyEvent.VK_Q);
        menuNomina.add(itemAgregar);
        menuNomina.add(itemCalcular);
        menuNomina.addSeparator();
        menuNomina.add(itemGuardar);
        menuNomina.addSeparator();
        menuNomina.add(itemSalir);
        barraMenu.add(menuNomina);
        setJMenuBar(barraMenu);

        // Resumen de la nómina
        lblCantidad = crearValorResumen();
        lblTotal = crearValorResumen();
        JPanel resumen = new JPanel(new GridLayout(2, 2, 12, 8));
        resumen.setOpaque(false);
        resumen.add(Tema.crearEtiqueta("Empleados registrados"));
        resumen.add(lblCantidad);
        resumen.add(Tema.crearEtiqueta("Total de la nómina"));
        resumen.add(lblTotal);

        // Accesos directos (hacen lo mismo que el menú)
        btnAgregar = Tema.crearBoton("Agregar empleado", Tema.VERDE);
        btnCalcular = Tema.crearBoton("Calcular nómina", Tema.AZUL);
        btnGuardar = Tema.crearBoton("Guardar archivo", Tema.NARANJA);
        btnAgregar.setName("btnAgregar");
        btnCalcular.setName("btnCalcular");
        btnGuardar.setName("btnGuardar");
        btnAgregar.addActionListener(this);
        btnCalcular.addActionListener(this);
        btnGuardar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        botones.setOpaque(false);
        botones.add(btnAgregar);
        botones.add(btnCalcular);
        botones.add(btnGuardar);

        JLabel ayuda = new JLabel("Use el menú o los botones para registrar empleados y calcular la nómina.");
        ayuda.setForeground(Tema.TEXTO_SUAVE);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
        cuerpo.add(Tema.crearTarjeta("Resumen", resumen), BorderLayout.NORTH);
        cuerpo.add(ayuda, BorderLayout.CENTER);
        cuerpo.add(botones, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Nómina de empleados", "Ejercicio 8.4 · Cuadros de diálogo"),
                BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
        actualizarResumen();
    }

    /** Atiende los ítems del menú y los botones. */
    @Override
    public void actionPerformed(ActionEvent evento) {
        Object origen = evento.getSource();
        if (origen == itemAgregar || origen == btnAgregar) {
            abrirAgregarEmpleado();
        } else if (origen == itemCalcular || origen == btnCalcular) {
            abrirNomina();
        } else if (origen == itemGuardar || origen == btnGuardar) {
            guardarArchivo();
        } else if (origen == itemSalir) {
            dispose();
            System.exit(0);
        }
    }

    private void abrirAgregarEmpleado() {
        VentanaAgregarEmpleado ventana = new VentanaAgregarEmpleado(this, listaEmpleados);
        ventana.setVisible(true); // Es modal: el programa espera hasta que se cierre
        actualizarResumen();
    }

    private void abrirNomina() {
        if (listaEmpleados.estaVacia()) {
            JOptionPane.showMessageDialog(this, "Todavía no hay empleados registrados.",
                    "Calcular nómina", JOptionPane.WARNING_MESSAGE);
            return;
        }
        new VentanaNomina(this, listaEmpleados).setVisible(true);
    }

    /** Pide una carpeta y genera allí el archivo Nómina.txt. */
    private void guardarArchivo() {
        if (listaEmpleados.estaVacia()) {
            JOptionPane.showMessageDialog(this, "No hay empleados para guardar.",
                    "Guardar archivo", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione la carpeta donde se guardará " + ListaEmpleados.NOMBRE_ARCHIVO);
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if (selector.showDialog(this, "Seleccionar carpeta") != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File carpeta = selector.getSelectedFile();
        File destino = new File(carpeta, ListaEmpleados.NOMBRE_ARCHIVO);
        if (destino.exists()) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "Ya existe " + ListaEmpleados.NOMBRE_ARCHIVO + " en esa carpeta. ¿Desea reemplazarlo?",
                    "Guardar archivo", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
        }
        try {
            File archivo = listaEmpleados.guardarArchivo(carpeta);
            JOptionPane.showMessageDialog(this, "Se guardó el archivo:\n" + archivo.getAbsolutePath(),
                    "Guardar archivo", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el archivo:\n" + ex.getMessage(),
                    "Guardar archivo", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarResumen() {
        lblCantidad.setText(String.valueOf(listaEmpleados.getCantidad()));
        lblTotal.setText(Tema.formatoPesos(listaEmpleados.calcularTotalNomina()));
    }

    private JMenuItem crearItem(String texto, String nombre, int tecla) {
        JMenuItem item = new JMenuItem(texto);
        item.setName(nombre);
        item.setAccelerator(KeyStroke.getKeyStroke(tecla, InputEvent.CTRL_DOWN_MASK));
        item.addActionListener(this);
        return item;
    }

    private JLabel crearValorResumen() {
        JLabel etiqueta = new JLabel();
        etiqueta.setFont(Tema.fuente(Font.BOLD, 18f));
        etiqueta.setForeground(Tema.VERDE_OSCURO);
        return etiqueta;
    }
}
