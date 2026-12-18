package nomina;

/**
 * Dato enumerado con el género de un empleado.
 */
public enum TipoGenero {
    MASCULINO("Masculino"),
    FEMENINO("Femenino");

    private final String nombre;

    TipoGenero(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
