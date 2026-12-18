# Nómina de empleados: ejercicio 8.4 "Cuadros de diálogo"

**Actividad 5 · Programación Orientada a Objetos 2026-2**
Universidad Nacional de Colombia, sede Medellín
Docente: Walter Hugo Arboleda Mazo
Estudiante: Karen Dayana Bravo Vera

Texto guía: *Ejercicios de programación orientada a objetos con Java y UML*, Leonardo Bermón Angarita (UNAL, 2021), ejercicio 8.4, página 517.

Programa en **Java Swing** que calcula la nómina de los empleados de una empresa. Tiene una barra de menús con tres opciones y usa cuadros de diálogo (`JDialog` y `JOptionPane`) para ingresar datos, mostrar resultados, confirmar acciones y avisar errores.

![Ventana principal](docs/capturas/n02_menu.png)

## Funcionalidades

| Opción del menú | Qué hace |
|---|---|
| **Agregar empleado** | Abre un cuadro de diálogo modal para ingresar nombre, apellidos, cargo (`JList`: directivo, estratégico u operativo), género (`JRadioButton` en un `ButtonGroup`), salario por día, días trabajados (`JSpinner` de 1 a 31), otros ingresos, pagos por salud y aporte pensiones. |
| **Calcular nómina** | Muestra en una tabla (`JTable`) el nombre, los apellidos y el salario mensual de cada empleado, y abajo el total de la nómina de la empresa. |
| **Guardar archivo** | Pide una carpeta (`JFileChooser`) y crea allí el archivo de texto `Nómina.txt` con los datos de cada empleado, su salario mensual y el total de la nómina. |

**Fórmula del salario mensual:**

```text
Salario mensual = (días trabajados × salario por día) + otros ingresos − pagos por salud − aporte pensiones
```

### Cuadros de diálogo que usa el programa

- `JDialog` modal: ventanas *Agregar empleado* y *Calcular nómina*.
- `JOptionPane.showMessageDialog` de advertencia: datos incompletos o incorrectos, o lista vacía.
- `JOptionPane.showMessageDialog` de información: empleado agregado y archivo guardado.
- `JOptionPane.showConfirmDialog`: pregunta si se reemplaza `Nómina.txt` cuando ya existe.
- `JOptionPane.showMessageDialog` de error: si no se puede escribir el archivo.
- `JFileChooser` en modo solo carpetas para escoger dónde guardar.

## Capturas

| Agregar empleado | Validación |
|---|---|
| ![Agregar](docs/capturas/n04_agregar_empleado.png) | ![Validación](docs/capturas/n03_validacion.png) |
| **Calcular nómina** | **Archivo guardado** |
| ![Nómina](docs/capturas/n06_calcular_nomina.png) | ![Guardado](docs/capturas/n08_archivo_guardado.png) |

En [`docs/ejemplo/Nómina.txt`](docs/ejemplo/Nómina.txt) hay un ejemplo del archivo que genera el programa.

## Cómo ejecutarlo

Requisito: Java 8 o superior.

```bash
java -jar dist/Nomina.jar
```

O compilando el código:

```bash
javac -encoding UTF-8 -d out src/nomina/*.java
java -cp out nomina.Principal
```

Desde un IDE (NetBeans, IntelliJ, Eclipse o VS Code): abrir la carpeta `src` y ejecutar `nomina.Principal`. Si las tildes se ven mal, poner la codificación del proyecto en UTF-8.

## Estructura del proyecto

```text
ejercicio-8-4-nomina/
├── src/nomina/
│   ├── Principal.java               # main: crea la lista de empleados y abre la ventana principal
│   ├── VentanaPrincipal.java        # JFrame con la barra de menús
│   ├── VentanaAgregarEmpleado.java  # JDialog para ingresar un empleado
│   ├── VentanaNomina.java           # JDialog con la tabla y el total de la nómina
│   ├── ListaEmpleados.java          # Lista de empleados, total de la nómina y archivo Nómina.txt
│   ├── Empleado.java                # Datos del empleado y cálculo del salario mensual
│   ├── TipoCargo.java               # Enumeración: DIRECTIVO, ESTRATEGICO, OPERATIVO
│   ├── TipoGenero.java              # Enumeración: MASCULINO, FEMENINO
│   └── Tema.java                    # Colores, fuentes y estilo de los componentes
├── dist/Nomina.jar
└── docs/ (capturas, diagramas y ejemplo de Nómina.txt)
```

## Diagrama de clases

![Diagrama de clases](docs/diagramas/diagrama_clases.png)

- `VentanaPrincipal` hereda de `JFrame`; `VentanaAgregarEmpleado` y `VentanaNomina` heredan de `JDialog`. Las tres implementan `ActionListener`.
- `ListaEmpleados` agrupa a los empleados (agregación `1` a `0..*`).
- `Empleado` usa las enumeraciones `TipoCargo` y `TipoGenero`.

## Diagrama de casos de uso

![Diagrama de casos de uso](docs/diagramas/diagrama_casos_uso.png)
