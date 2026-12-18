package nomina;

/**
 * Representa un empleado de la empresa con los datos necesarios
 * para calcular su salario mensual.
 */
public class Empleado {

    private String nombre;
    private String apellidos;
    private TipoCargo cargo;
    private TipoGenero genero;
    private double salarioDia;
    private int diasTrabajados;
    private double otrosIngresos;
    private double pagosSalud;
    private double aportePensiones;

    public Empleado(String nombre, String apellidos, TipoCargo cargo, TipoGenero genero,
                    double salarioDia, int diasTrabajados, double otrosIngresos,
                    double pagosSalud, double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = salarioDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    /**
     * Salario mensual = (días trabajados * salario por día) + otros ingresos
     *                   - pagos por salud - aporte pensiones
     */
    public double calcularSalarioMensual() {
        return (diasTrabajados * salarioDia) + otrosIngresos - pagosSalud - aportePensiones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public TipoCargo getCargo() {
        return cargo;
    }

    public void setCargo(TipoCargo cargo) {
        this.cargo = cargo;
    }

    public TipoGenero getGenero() {
        return genero;
    }

    public void setGenero(TipoGenero genero) {
        this.genero = genero;
    }

    public double getSalarioDia() {
        return salarioDia;
    }

    public void setSalarioDia(double salarioDia) {
        this.salarioDia = salarioDia;
    }

    public int getDiasTrabajados() {
        return diasTrabajados;
    }

    public void setDiasTrabajados(int diasTrabajados) {
        this.diasTrabajados = diasTrabajados;
    }

    public double getOtrosIngresos() {
        return otrosIngresos;
    }

    public void setOtrosIngresos(double otrosIngresos) {
        this.otrosIngresos = otrosIngresos;
    }

    public double getPagosSalud() {
        return pagosSalud;
    }

    public void setPagosSalud(double pagosSalud) {
        this.pagosSalud = pagosSalud;
    }

    public double getAportePensiones() {
        return aportePensiones;
    }

    public void setAportePensiones(double aportePensiones) {
        this.aportePensiones = aportePensiones;
    }
}
