package nomina;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.metal.MetalLookAndFeel;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Colores, fuentes y componentes con el estilo visual de la aplicación.
 * Clase de utilidad: todos sus métodos son estáticos.
 */
public final class Tema {

    public static final Color VERDE_OSCURO = new Color(0x1B5E20);
    public static final Color VERDE = new Color(0x2E7D32);
    public static final Color VERDE_CLARO = new Color(0x66BB6A);
    public static final Color VERDE_SUAVE = new Color(0xDCEFDD);
    public static final Color AZUL = new Color(0x1565C0);
    public static final Color NARANJA = new Color(0xE65100);
    public static final Color ROJO = new Color(0xC62828);
    public static final Color GRIS = new Color(0x546E7A);
    public static final Color FONDO = new Color(0xF2F4F5);
    public static final Color BLANCO = Color.WHITE;
    public static final Color BORDE = new Color(0xDDE2E5);
    public static final Color TEXTO = new Color(0x263238);
    public static final Color TEXTO_SUAVE = new Color(0x607D8B);
    public static final Color FILA_ALTERNA = new Color(0xF7F9FA);

    /** Idioma y formato de números de Colombia (botones "Aceptar", miles con punto). */
    public static final Locale COLOMBIA = new Locale("es", "CO");

    private static final String FAMILIA =
            elegirFamilia("Segoe UI", "Inter", "Roboto", "Helvetica Neue", "Arial");

    private Tema() {
    }

    /** Configura Swing antes de crear las ventanas. */
    public static void aplicar() {
        if (!System.getProperty("os.name", "").toLowerCase().contains("win")) {
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");
        }
        Locale.setDefault(COLOMBIA);
        JComponent.setDefaultLocale(COLOMBIA);
        try {
            UIManager.setLookAndFeel(new MetalLookAndFeel());
        } catch (Exception e) {
            // Si falla, se usa el estilo por defecto
        }
        FontUIResource normal = new FontUIResource(fuente(Font.PLAIN, 13f));
        String[] claves = {"Label.font", "Button.font", "TextField.font", "Table.font",
            "TableHeader.font", "List.font", "ComboBox.font", "RadioButton.font", "CheckBox.font",
            "Spinner.font", "FormattedTextField.font", "Menu.font", "MenuItem.font", "MenuBar.font",
            "OptionPane.messageFont", "OptionPane.buttonFont", "ToolTip.font", "TitledBorder.font"};
        for (String clave : claves) {
            UIManager.put(clave, normal);
        }
        UIManager.put("Panel.background", FONDO);
        UIManager.put("OptionPane.background", FONDO);
        UIManager.put("MenuBar.gradient", null);
        UIManager.put("MenuBar.background", BLANCO);
        UIManager.put("MenuItem.selectionBackground", VERDE_SUAVE);
        UIManager.put("Menu.selectionBackground", VERDE_SUAVE);
    }

    public static Font fuente(int estilo, float tamano) {
        return new Font(FAMILIA, estilo, 12).deriveFont(estilo, tamano);
    }

    /** Botón plano de un color, que se aclara al pasar el mouse. */
    public static JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(fuente(Font.BOLD, 13f));
        boton.setForeground(BLANCO);
        boton.setBackground(color);
        // Primero contentAreaFilled y luego opaque: Swing ajusta la opacidad al cambiar el primero
        boton.setContentAreaFilled(false);
        boton.setOpaque(true);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(9, 20, 9, 20));
        boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boton.getModel().addChangeListener(e -> {
            if (!boton.isEnabled()) {
                boton.setBackground(mezclar(color, Color.WHITE, 0.55f));
            } else if (boton.getModel().isPressed()) {
                boton.setBackground(mezclar(color, Color.BLACK, 0.18f));
            } else if (boton.getModel().isRollover()) {
                boton.setBackground(mezclar(color, Color.WHITE, 0.12f));
            } else {
                boton.setBackground(color);
            }
        });
        return boton;
    }

    /** Franja verde superior con un título y un subtítulo. */
    public static JPanel crearEncabezado(String titulo, String subtitulo) {
        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setFont(fuente(Font.BOLD, 20f));
        lblTitulo.setForeground(BLANCO);
        JLabel lblSubtitulo = new JLabel(subtitulo);
        lblSubtitulo.setFont(fuente(Font.PLAIN, 13f));
        lblSubtitulo.setForeground(mezclar(VERDE_CLARO, Color.WHITE, 0.55f));

        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBackground(VERDE_OSCURO);
        encabezado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, VERDE_CLARO),
                BorderFactory.createEmptyBorder(14, 20, 12, 20)));
        encabezado.add(lblTitulo);
        encabezado.add(lblSubtitulo);
        return encabezado;
    }

    /** Panel blanco con borde y un título, para agrupar componentes. */
    public static JPanel crearTarjeta(String titulo, JComponent contenido) {
        JPanel tarjeta = new JPanel(new BorderLayout(0, 10));
        tarjeta.setBackground(BLANCO);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1, true),
                BorderFactory.createEmptyBorder(12, 16, 14, 16)));
        if (titulo != null) {
            JLabel lblTitulo = new JLabel(titulo);
            lblTitulo.setFont(fuente(Font.BOLD, 14f));
            lblTitulo.setForeground(TEXTO);
            tarjeta.add(lblTitulo, BorderLayout.NORTH);
        }
        tarjeta.add(contenido, BorderLayout.CENTER);
        return tarjeta;
    }

    public static JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(fuente(Font.BOLD, 13f));
        etiqueta.setForeground(TEXTO_SUAVE);
        return etiqueta;
    }

    /** Campo de texto con borde redondeado y margen interno. */
    public static void estilizarCampo(JTextField campo) {
        campo.setFont(fuente(Font.PLAIN, 14f));
        campo.setForeground(TEXTO);
        campo.setCaretColor(VERDE);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE, 1, true),
                BorderFactory.createEmptyBorder(6, 9, 6, 9)));
    }

    /** Tabla sin cuadrícula, con filas de color alterno y encabezado verde claro. */
    public static void estilizarTabla(JTable tabla, int... columnasDerecha) {
        tabla.setRowHeight(30);
        tabla.setShowGrid(false);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setFillsViewportHeight(true);
        tabla.setSelectionBackground(VERDE_SUAVE);
        tabla.setSelectionForeground(TEXTO);
        tabla.getTableHeader().setReorderingAllowed(false);
        tabla.getTableHeader().setPreferredSize(new Dimension(0, 32));

        DefaultTableCellRenderer celdas = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean sel,
                                                           boolean foco, int fila, int col) {
                super.getTableCellRendererComponent(t, valor, sel, false, fila, col);
                if (!sel) {
                    setBackground(fila % 2 == 0 ? BLANCO : FILA_ALTERNA);
                }
                setForeground(TEXTO);
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                setHorizontalAlignment(Arrays.stream(columnasDerecha).anyMatch(c -> c == col)
                        ? SwingConstants.RIGHT : SwingConstants.LEFT);
                return this;
            }
        };
        tabla.setDefaultRenderer(Object.class, celdas);
        tabla.setDefaultRenderer(Number.class, celdas);

        tabla.getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor, boolean sel,
                                                           boolean foco, int fila, int col) {
                super.getTableCellRendererComponent(t, valor, false, false, fila, col);
                setOpaque(true);
                setBackground(new Color(0xEEF3EE));
                setForeground(VERDE_OSCURO);
                setFont(fuente(Font.BOLD, 13f));
                setHorizontalAlignment(Arrays.stream(columnasDerecha).anyMatch(c -> c == col)
                        ? SwingConstants.RIGHT : SwingConstants.LEFT);
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDE),
                        BorderFactory.createEmptyBorder(0, 12, 0, 12)));
                return this;
            }
        });
    }

    /** Da formato de pesos colombianos: 1234567 -> $1.234.567 */
    public static String formatoPesos(double valor) {
        String texto = String.format(COLOMBIA, "%,.0f", Math.abs(valor));
        return (valor < 0 ? "-$" : "$") + texto;
    }

    private static Color mezclar(Color a, Color b, float f) {
        int r = Math.round(a.getRed() + (b.getRed() - a.getRed()) * f);
        int g = Math.round(a.getGreen() + (b.getGreen() - a.getGreen()) * f);
        int bl = Math.round(a.getBlue() + (b.getBlue() - a.getBlue()) * f);
        return new Color(r, g, bl);
    }

    private static String elegirFamilia(String... preferidas) {
        try {
            List<String> instaladas = Arrays.asList(
                    GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
            for (String familia : preferidas) {
                if (instaladas.contains(familia)) {
                    return familia;
                }
            }
        } catch (Exception e) {
            // Se usa la fuente genérica
        }
        return Font.SANS_SERIF;
    }
}
