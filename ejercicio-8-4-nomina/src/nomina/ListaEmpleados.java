package nomina;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Agrupa los empleados registrados y calcula el total de la nómina.
 * También genera el archivo de texto "Nómina.txt".
 */
public class ListaEmpleados {

    public static final String NOMBRE_ARCHIVO = "Nómina.txt";

    private final List<Empleado> empleados = new ArrayList<>();

    public ListaEmpleados() {
        // La lista empieza vacía
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public List<Empleado> getEmpleados() {
        return Collections.unmodifiableList(empleados);
    }

    public int getCantidad() {
        return empleados.size();
    }

    public boolean estaVacia() {
        return empleados.isEmpty();
    }

    /** Total de la nómina = suma de los salarios mensuales de todos los empleados. */
    public double calcularTotalNomina() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioMensual();
        }
        return total;
    }

    /** Filas para la tabla: número, nombre, apellidos y salario mensual. */
    public Object[][] obtenerMatriz() {
        Object[][] matriz = new Object[empleados.size()][4];
        for (int i = 0; i < empleados.size(); i++) {
            Empleado e = empleados.get(i);
            matriz[i][0] = i + 1;
            matriz[i][1] = e.getNombre();
            matriz[i][2] = e.getApellidos();
            matriz[i][3] = Tema.formatoPesos(e.calcularSalarioMensual());
        }
        return matriz;
    }

    /** Texto con los datos de cada empleado, su salario mensual y el total de la nómina. */
    public String convertirTexto() {
        String linea = "==================================================";
        String separador = "--------------------------------------------------";
        StringBuilder sb = new StringBuilder();
        sb.append("NÓMINA DE EMPLEADOS").append(System.lineSeparator());
        sb.append("Fecha: ").append(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
          .append(System.lineSeparator());
        sb.append(linea).append(System.lineSeparator());
        for (int i = 0; i < empleados.size(); i++) {
            Empleado e = empleados.get(i);
            sb.append("Empleado ").append(i + 1).append(System.lineSeparator());
            agregarDato(sb, "Nombre", e.getNombre());
            agregarDato(sb, "Apellidos", e.getApellidos());
            agregarDato(sb, "Cargo", e.getCargo().toString());
            agregarDato(sb, "Género", e.getGenero().toString());
            agregarDato(sb, "Salario por día", Tema.formatoPesos(e.getSalarioDia()));
            agregarDato(sb, "Días trabajados", String.valueOf(e.getDiasTrabajados()));
            agregarDato(sb, "Otros ingresos", Tema.formatoPesos(e.getOtrosIngresos()));
            agregarDato(sb, "Pagos por salud", Tema.formatoPesos(e.getPagosSalud()));
            agregarDato(sb, "Aporte pensiones", Tema.formatoPesos(e.getAportePensiones()));
            agregarDato(sb, "Salario mensual", Tema.formatoPesos(e.calcularSalarioMensual()));
            sb.append(separador).append(System.lineSeparator());
        }
        sb.append("TOTAL NÓMINA DE LA EMPRESA: ").append(Tema.formatoPesos(calcularTotalNomina()))
          .append(System.lineSeparator());
        return sb.toString();
    }

    /**
     * Crea (o reemplaza) el archivo "Nómina.txt" dentro de la carpeta indicada.
     * Devuelve el archivo creado.
     */
    public File guardarArchivo(File carpeta) throws IOException {
        File archivo = new File(carpeta, NOMBRE_ARCHIVO);
        try (BufferedWriter escritor = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(archivo), StandardCharsets.UTF_8))) {
            escritor.write(convertirTexto());
        }
        return archivo;
    }

    private void agregarDato(StringBuilder sb, String etiqueta, String valor) {
        sb.append(String.format("  %-18s %s", etiqueta + ":", valor)).append(System.lineSeparator());
    }
}
