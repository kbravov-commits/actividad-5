# Hotel: ejercicio 8.5 "Gestión de contenidos"

**Actividad 5 · Programación Orientada a Objetos 2026-2**
Universidad Nacional de Colombia, sede Medellín
Docente: Walter Hugo Arboleda Mazo
Estudiante: Karen Dayana Bravo Vera

Texto guía: *Ejercicios de programación orientada a objetos con Java y UML*, Leonardo Bermón Angarita (UNAL, 2021), ejercicio 8.5, página 546.

Programa en **Java Swing** que gestiona el ingreso y la salida de los huéspedes de un hotel con diez habitaciones simples. Las habitaciones 1 a 5 cuestan **$120.000** por día y las habitaciones 6 a 10, **$160.000** por día. Las ventanas se organizan con distintos administradores de diseño (*layouts*).

![Habitaciones](docs/capturas/h06_no_disponible.png)

## Funcionalidades

**Consultar habitaciones**
1. Muestra las diez habitaciones con su precio y su estado: *Disponible* o *No disponible*.
2. Se escoge el número de la habitación a ocupar con un `JSpinner`. Si está ocupada, sale un mensaje de error.
3. Se abre la ventana de ingreso: fecha de ingreso (dd/mm/aaaa), nombre, apellidos y documento de identidad. Todos los campos son obligatorios y se validan.
4. Si el registro es correcto, aparece un mensaje de confirmación y la habitación queda *No disponible*.

**Salida de huéspedes**
1. Un cuadro de entrada pide el número de la habitación a entregar. Si el dato no es un número, si la habitación no existe o si no está ocupada, sale un mensaje de error.
2. Se abre la ventana de salida con los datos del huésped y un campo para la fecha de salida.
3. El botón **Calcular** solo se habilita cuando la fecha es válida y posterior a la fecha de ingreso. Calcula los días de alojamiento y el total a pagar (días × precio por día).
4. **Registrar salida** pide confirmación y deja la habitación disponible.

## Layouts utilizados

| Layout | Dónde se usa |
|---|---|
| `BorderLayout` | Estructura general de todas las ventanas (encabezado, cuerpo y botones) y tarjetas de cada habitación |
| `GridLayout` | Cuadrícula de 2 × 5 con las habitaciones, resumen de la ventana principal y datos de la ventana de salida |
| `GridBagLayout` | Formulario de ingreso del huésped (etiquetas y campos alineados) |
| `FlowLayout` | Filas de botones y selector del número de habitación |
| `BoxLayout` | Título y subtítulo de los encabezados |

## Capturas

| Ingreso del huésped | Registro exitoso |
|---|---|
| ![Ingreso](docs/capturas/h04_ingreso_huesped.png) | ![Registro](docs/capturas/h05_registro_exitoso.png) |
| **Fecha de salida no válida** | **Total a pagar** |
| ![Fecha inválida](docs/capturas/h09_salida_fecha_invalida.png) | ![Total](docs/capturas/h10_salida_total.png) |

## Cómo ejecutarlo

Requisito: Java 8 o superior.

```bash
java -jar dist/Hotel.jar
```

O compilando el código:

```bash
javac -encoding UTF-8 -d out src/hotel/*.java
java -cp out hotel.Principal
```

Desde un IDE: abrir la carpeta `src` y ejecutar `hotel.Principal`.

## Estructura del proyecto

```text
ejercicio-8-5-hotel/
├── src/hotel/
│   ├── Principal.java            # main: crea el hotel y abre la ventana principal
│   ├── VentanaPrincipal.java     # JFrame con el menú; pide el número de habitación para la salida
│   ├── VentanaHabitaciones.java  # JDialog con las 10 habitaciones y su estado
│   ├── VentanaIngreso.java       # JDialog para registrar al huésped
│   ├── VentanaSalida.java        # JDialog para registrar la salida y calcular el total
│   ├── Hotel.java                # Contiene las 10 habitaciones
│   ├── Habitacion.java           # Número, precio, disponibilidad y huésped
│   ├── Huesped.java              # Datos del huésped, fechas y días de alojamiento
│   └── Tema.java                 # Colores, fuentes y estilo de los componentes
├── dist/Hotel.jar
└── docs/ (capturas y diagramas)
```

## Diagrama de clases

![Diagrama de clases](docs/diagramas/diagrama_clases.png)

- `Hotel` está compuesto por exactamente 10 objetos `Habitacion` (composición).
- Cada `Habitacion` puede tener un `Huesped` (`0..1`).
- `VentanaPrincipal` hereda de `JFrame`; las otras tres ventanas heredan de `JDialog`. Las cuatro implementan `ActionListener`.

## Diagrama de casos de uso

![Diagrama de casos de uso](docs/diagramas/diagrama_casos_uso.png)
