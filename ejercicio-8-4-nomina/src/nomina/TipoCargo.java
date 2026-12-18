package nomina;

/**
 * Dato enumerado con los cargos que puede tener un empleado.
 */
public enum TipoCargo {
    DIRECTIVO("Directivo"),
    ESTRATEGICO("Estratégico"),
    OPERATIVO("Operativo");

    private final String nombre;

    TipoCargo(String nombre) {
        this.nombre = nombre;
    }

    /** Texto que se muestra en la ventana y en el archivo. */
    @Override
    public String toString() {
        return nombre;
    }
}
