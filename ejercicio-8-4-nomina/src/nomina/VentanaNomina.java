package nomina;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Cuadro de diálogo que muestra en una tabla el nombre, los apellidos
 * y el salario mensual de cada empleado, y abajo el total de la nómina.
 */
public class VentanaNomina extends JDialog implements ActionListener {

    private static final long serialVersionUID = 1L;

    private final ListaEmpleados listaEmpleados;

    private Container contenedor;
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JLabel lblTotal;
    private JButton btnCerrar;

    public VentanaNomina(JFrame propietario, ListaEmpleados listaEmpleados) {
        super(propietario, "Calcular nómina", true);
        this.listaEmpleados = listaEmpleados;
        inicio();
        setSize(620, 460);
        setLocationRelativeTo(propietario);
        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
    }

    private void inicio() {
        String[] columnas = {"#", "Nombre", "Apellidos", "Salario mensual"};
        modeloTabla = new DefaultTableModel(listaEmpleados.obtenerMatriz(), columnas) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setName("tabla");
        Tema.estilizarTabla(tabla, 3);
        tabla.getColumnModel().getColumn(0).setMaxWidth(45);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(Tema.BORDE));

        JLabel etiquetaTotal = new JLabel("Total de la nómina de la empresa:");
        etiquetaTotal.setFont(Tema.fuente(Font.BOLD, 14f));
        etiquetaTotal.setForeground(Tema.TEXTO);
        lblTotal = new JLabel(Tema.formatoPesos(listaEmpleados.calcularTotalNomina()));
        lblTotal.setName("lblTotal");
        lblTotal.setFont(Tema.fuente(Font.BOLD, 20f));
        lblTotal.setForeground(Tema.VERDE_OSCURO);

        JPanel panelTotal = new JPanel(new BorderLayout());
        panelTotal.setBackground(Tema.BLANCO);
        panelTotal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Tema.VERDE_CLARO, 1, true),
                BorderFactory.createEmptyBorder(10, 14, 10, 14)));
        panelTotal.add(etiquetaTotal, BorderLayout.WEST);
        panelTotal.add(lblTotal, BorderLayout.EAST);

        btnCerrar = Tema.crearBoton("Cerrar", Tema.GRIS);
        btnCerrar.setName("btnCerrar");
        btnCerrar.addActionListener(this);
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        botones.setOpaque(false);
        botones.add(btnCerrar);

        JPanel abajo = new JPanel(new BorderLayout(0, 12));
        abajo.setOpaque(false);
        abajo.add(panelTotal, BorderLayout.NORTH);
        abajo.add(botones, BorderLayout.SOUTH);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 14));
        cuerpo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        cuerpo.add(scroll, BorderLayout.CENTER);
        cuerpo.add(abajo, BorderLayout.SOUTH);

        contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(Tema.crearEncabezado("Nómina de la empresa",
                listaEmpleados.getCantidad() + " empleados registrados"), BorderLayout.NORTH);
        contenedor.add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {
        if (evento.getSource() == btnCerrar) {
            dispose();
        }
    }
}
