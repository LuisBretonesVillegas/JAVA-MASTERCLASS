# Simulacro 6: ordinario en Java, a partir de la Sesión 10

**Introducción a la Programación, Simulacro en Java, Duración: 2 horas, Sin apuntes ni ordenador**

**El que más se parece a la [predicción del ordinario 26/27](../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md).** Convierte la [Sesión 10](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion10.md) en examen igual que hicieron los profesores en 25/26: mismo tema, sin herencia, con otro criterio en `compareTo`, otro formato en el parser y una App sin menú.
- Ejercicio 1: **array incompleto** (array + contador), lo nuevo de este curso.
- Ejercicio 2: **citas médicas** con `Comparable`, `Agenda`, `CitaParser` y `ParseException`.

> Hazlo primero en papel y cronometrado: unos 45 minutos el ejercicio 1 y 75 el ejercicio 2. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Escribe un programa **`CodigosApp`** que guarde códigos enteros en un **array de capacidad fija que se va llenando**. Una variable `contador` indica cuántas posiciones están ocupadas; los códigos están siempre contiguos, entre `0` y `contador - 1`. Usa métodos estáticos.

**1. (1 punto)** Menú y creación del array. Las opciones 2 a 4 necesitan haber ejecutado antes la opción 1, que pide la capacidad máxima (entre 1 y 20; si no, se vuelve a pedir).
```
--- Menú principal ---
1. Crear array
2. Añadir código
3. Eliminar código
4. Ordenar y mostrar
5. Salir
Elige una opción:
```

**2. (1,5 puntos)** *Añadir código.* Si el array está lleno, avisa. Si no, pide un código entre **100 y 999** (repitiendo la lectura hasta que sea válido) y lo guarda en la primera posición libre, salvo que ya exista.
```
Elige una opción: 2
Código (100-999): 50
Debe estar entre 100 y 999.
Código (100-999): 310
Código añadido.
Elige una opción: 2
Código (100-999): 310
Ese código ya existe.
```

**3. (1,5 puntos)** *Eliminar código.* Pide un código y lo elimina **físicamente**, desplazando a la izquierda los posteriores. No puede quedar ningún hueco.
```
Elige una opción: 3
Código a eliminar: 120
Código eliminado.
Elige una opción: 3
Código a eliminar: 999
Ese código no está.
```

**4. (1 punto)** *Ordenar y mostrar.* Ordena los códigos ocupados de menor a mayor con el método de **selección** y los muestra.
```
Elige una opción: 4
Códigos (3 de 4): 207 310 845
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```java
import java.util.Scanner;

public class CodigosApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] codigos = null;
        int contador = 0;               // posiciones ocupadas: 0 .. contador - 1
        int opcion;
        do {
            System.out.println("--- Menú principal ---");
            System.out.println("1. Crear array");
            System.out.println("2. Añadir código");
            System.out.println("3. Eliminar código");
            System.out.println("4. Ordenar y mostrar");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            if (opcion >= 2 && opcion <= 4 && codigos == null) {
                System.out.println("Primero debe ejecutar la opción 1.");
            } else {
                switch (opcion) {
                    case 1:
                        codigos = crear(sc);
                        contador = 0;
                        break;
                    case 2:
                        contador = anadir(sc, codigos, contador);
                        break;
                    case 3:
                        System.out.print("Código a eliminar: ");
                        int nuevo = eliminar(codigos, contador, sc.nextInt());
                        System.out.println(nuevo < contador ? "Código eliminado." : "Ese código no está.");
                        contador = nuevo;
                        break;
                    case 4:
                        ordenar(codigos, contador);
                        mostrar(codigos, contador);
                        break;
                    case 5:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            }
        } while (opcion != 5);
        sc.close();
    }

    public static int[] crear(Scanner sc) {
        int max;
        do {
            System.out.print("Capacidad máxima (1-20): ");
            max = sc.nextInt();
        } while (max < 1 || max > 20);
        return new int[max];
    }

    public static int buscar(int[] v, int contador, int x) {
        for (int i = 0; i < contador; i++)      // hasta contador, no hasta v.length
            if (v[i] == x) return i;
        return -1;
    }

    // Devuelve el nuevo contador: un int se pasa por valor, cambiarlo aquí no afecta a main.
    public static int anadir(Scanner sc, int[] v, int contador) {
        if (contador == v.length) {
            System.out.println("El array está lleno.");
            return contador;
        }
        int x;
        do {
            System.out.print("Código (100-999): ");
            x = sc.nextInt();
            if (x < 100 || x > 999) System.out.println("Debe estar entre 100 y 999.");
        } while (x < 100 || x > 999);
        if (buscar(v, contador, x) != -1) {
            System.out.println("Ese código ya existe.");
            return contador;
        }
        v[contador] = x;                        // primera posición libre
        System.out.println("Código añadido.");
        return contador + 1;
    }

    public static int eliminar(int[] v, int contador, int x) {
        int pos = buscar(v, contador, x);
        if (pos == -1) return contador;
        for (int i = pos; i < contador - 1; i++) // desplazar a la izquierda
            v[i] = v[i + 1];
        v[contador - 1] = 0;                     // limpiar la última ocupada
        return contador - 1;
    }

    public static void ordenar(int[] v, int contador) {   // selección
        for (int i = 0; i < contador - 1; i++) {
            int min = i;
            for (int j = i + 1; j < contador; j++)
                if (v[j] < v[min]) min = j;
            int t = v[i];
            v[i] = v[min];
            v[min] = t;
        }
    }

    public static void mostrar(int[] v, int contador) {
        System.out.print("Códigos (" + contador + " de " + v.length + "): ");
        for (int i = 0; i < contador; i++) System.out.print(v[i] + " ");
        System.out.println();
    }
}
```

**Lo que se corrige**
- Recorrer hasta `contador`, nunca hasta `v.length`: es el fallo que más puntos quita con arrays incompletos.
- `contador` es un `int`: **se pasa por valor**. Si un método añade o elimina, tiene que **devolver** el contador nuevo y `main` tiene que asignarlo.
- En `eliminar`, el bucle acaba en `contador - 1` para no leer `v[i + 1]` fuera de lo ocupado.
- Comprobar si está lleno **antes** de pedir el código.

</details>

---

## Ejercicio 2 (5 puntos)

Basándose en el siguiente diagrama de clases, implemente en Java **únicamente** los apartados que se piden para gestionar la agenda de una clínica.

| Clase | Atributos | Métodos |
|---|---|---|
| `CitaMedica` *implements* `Comparable` | `FORMATO: DateTimeFormatter` (constante)<br>`- contadorCitas: int` (de clase)<br>`- identificador: int`<br>`- profesional, especialidad: String`<br>`- fechaHora: LocalDateTime`<br>`- duracionMinutos: int` | `CitaMedica(profesional, especialidad, fechaHora, duracionMinutos)`<br>`getIdentificador(): int`<br>`toString(): String`<br>`equals(o: Object): boolean`<br>`compareTo(o: Object): int` |
| `Agenda` | `- nombre: String`<br>`- citas: CitaMedica[]`<br>`- contador: int` | `Agenda(nombre: String, maxCitas: int)`<br>`agregarCita(cita: CitaMedica): boolean`<br>`eliminarCita(identificador: int): boolean`<br>`ordenarPorFecha(): void`<br>`mostrarAgenda(): void` |
| «final» `CitaParser` | | `parse(linea: String): CitaMedica throws ParseException` |
| `ParseException` *extends* `Exception` | | `ParseException(message: String)` |
| «final» `FuenteDeDatos` | `DATOS_CITAS: String[]` | |
| `AgendaApp` | | `main(args: String[]): void` |

**Relaciones:** `Agenda` contiene 0..* `CitaMedica` (composición). `CitaParser` crea `CitaMedica` y lanza `ParseException`. `AgendaApp` usa `FuenteDeDatos`, `CitaParser` y `Agenda`.

Se da hecho: `public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");`

**1. (1,5 puntos)** Implemente la clase **`CitaMedica`**. El constructor lanza `IllegalArgumentException` si el profesional está vacío o la duración no es mayor que 0, y asigna un **identificador autoincremental** (1, 2, 3…). `toString()` sigue el formato de la salida. Dos citas son iguales si tienen el **mismo profesional y la misma fecha y hora**.

**2. (1 punto)** Haga que `CitaMedica` implemente **`Comparable`**: primero por **fecha y hora** y, si coinciden, por **profesional** alfabéticamente.

**3. (2,5 puntos)** Implemente:
- De **`Agenda`**: el constructor; `agregarCita`, que añade la cita si hay sitio y **no está repetida**; `eliminarCita`, con eliminación física y compactación; y `ordenarPorFecha`, con **inserción** o burbuja y `compareTo`. (`mostrarAgenda` se da hecho.)
- **`ParseException`** y **`CitaParser.parse(String)`**, para líneas `"CITA;profesional;especialidad;dd/MM/yyyy HH:mm;duracion"`. Cualquier error de formato, fecha, número o validación acaba en `ParseException`.
- **`AgendaApp`**: carga `FuenteDeDatos.DATOS_CITAS` avisando de las líneas erróneas o repetidas sin detenerse, muestra la agenda, la ordena, la vuelve a mostrar y elimina las citas 2 y 99.

```java
public final class FuenteDeDatos {
    private FuenteDeDatos() { }

    public static final String[] DATOS_CITAS = {
        "CITA;Dra. Vega;Medicina general;12/02/2027 10:30;20",
        "CITA;Dr. Ríos;Cardiología;10/02/2027 09:00;30",
        "CITA;Dra. Vega;Pediatría;12/02/2027 10:30;15",
        "CITA;Dr. Luna;Pediatría;12/02/2027 10:30;25",
        "CITA;Dr. García;Traumatología;11/02/2027 12:00;veinte",
        "CITA;Dra. Sol;Dermatología;2027-02-11 12:00;20",
        "CITA; ;Neurología;09/02/2027 13:00;30",
        "CITA;Dra. Pérez;Psiquiatría"
    };
}
```

Salida esperada (la línea 3 gastó el identificador 3, por eso el Dr. Luna es el 4):
```
Línea 3: cita repetida o agenda llena.
Línea 5: Duración no numérica: 'veinte'
Línea 6: Fecha y hora no válida: '2027-02-11 12:00'
Línea 7: Datos no válidos: El profesional no puede estar vacío.
Línea 8: Formato incorrecto: CITA;Dra. Pérez;Psiquiatría
--- Agenda: Clínica Central ---
1. 1 - Dra. Vega (Medicina general) - 12/02/2027 10:30 (20 min)
2. 2 - Dr. Ríos (Cardiología) - 10/02/2027 09:00 (30 min)
3. 4 - Dr. Luna (Pediatría) - 12/02/2027 10:30 (25 min)
--- Agenda: Clínica Central ---
1. 2 - Dr. Ríos (Cardiología) - 10/02/2027 09:00 (30 min)
2. 4 - Dr. Luna (Pediatría) - 12/02/2027 10:30 (25 min)
3. 1 - Dra. Vega (Medicina general) - 12/02/2027 10:30 (20 min)
Cita 2 eliminada.
No existe la cita 99.
--- Agenda: Clínica Central ---
1. 4 - Dr. Luna (Pediatría) - 12/02/2027 10:30 (25 min)
2. 1 - Dra. Vega (Medicina general) - 12/02/2027 10:30 (20 min)
```

<details>
<summary>Ver solución del ejercicio 2</summary>

**2.1 y 2.2: `CitaMedica`**
```java
public class CitaMedica implements Comparable {
    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static int contadorCitas = 0;       // de clase: reparte los identificadores

    private final int identificador;
    private String profesional;
    private String especialidad;
    private LocalDateTime fechaHora;
    private int duracionMinutos;

    public CitaMedica(String profesional, String especialidad, LocalDateTime fechaHora, int duracionMinutos) {
        if (profesional == null || profesional.trim().isEmpty())
            throw new IllegalArgumentException("El profesional no puede estar vacío.");
        if (duracionMinutos <= 0)
            throw new IllegalArgumentException("La duración debe ser mayor que cero minutos.");
        this.profesional = profesional;
        this.especialidad = especialidad;
        this.fechaHora = fechaHora;
        this.duracionMinutos = duracionMinutos;
        this.identificador = ++contadorCitas;   // al final: si algo falla, no se gasta un número
    }

    public int getIdentificador() { return identificador; }

    @Override
    public String toString() {
        return identificador + " - " + profesional + " (" + especialidad + ") - "
                + fechaHora.format(FORMATO) + " (" + duracionMinutos + " min)";
    }

    // Iguales si el mismo profesional tiene la misma fecha y hora.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        CitaMedica otra = (CitaMedica) obj;
        return profesional.equals(otra.profesional) && fechaHora.equals(otra.fechaHora);
    }

    // 1º fecha y hora, 2º profesional.
    @Override
    public int compareTo(Object o) {
        CitaMedica otra = (CitaMedica) o;
        int c = this.fechaHora.compareTo(otra.fechaHora);
        if (c != 0) return c;
        return this.profesional.compareTo(otra.profesional);
    }
}
```

**2.3: `Agenda`**
```java
public class Agenda {
    private String nombre;
    private CitaMedica[] citas;
    private int contador;

    public Agenda(String nombre, int maxCitas) {
        this.nombre = nombre;
        this.citas = new CitaMedica[maxCitas];
        this.contador = 0;
    }

    public boolean agregarCita(CitaMedica cita) {
        if (contador == citas.length) return false;          // llena
        for (int i = 0; i < contador; i++)
            if (citas[i].equals(cita)) return false;         // repetida
        citas[contador] = cita;
        contador++;
        return true;
    }

    public boolean eliminarCita(int identificador) {
        for (int i = 0; i < contador; i++) {
            if (citas[i].getIdentificador() == identificador) {
                for (int j = i; j < contador - 1; j++)       // compactar
                    citas[j] = citas[j + 1];
                citas[contador - 1] = null;
                contador--;
                return true;
            }
        }
        return false;
    }

    public void ordenarPorFecha() {                          // inserción
        for (int i = 1; i < contador; i++) {
            CitaMedica aux = citas[i];
            int j = i - 1;
            while (j >= 0 && citas[j].compareTo(aux) > 0) {
                citas[j + 1] = citas[j];
                j--;
            }
            citas[j + 1] = aux;
        }
    }

    public void mostrarAgenda() {
        System.out.println("--- Agenda: " + nombre + " ---");
        for (int i = 0; i < contador; i++)
            System.out.println((i + 1) + ". " + citas[i]);
    }
}
```

**2.3: `ParseException` y `CitaParser`**
```java
public class ParseException extends Exception {
    public ParseException(String message) {
        super(message);
    }
}
```
```java
public final class CitaParser {
    private CitaParser() { }

    // Formato: "CITA;profesional;especialidad;dd/MM/yyyy HH:mm;duracion"
    public static CitaMedica parse(String linea) throws ParseException {
        if (linea == null || linea.isEmpty())
            throw new ParseException("Línea vacía.");
        String[] c = linea.split(";", -1);
        if (c.length != 5 || !c[0].equalsIgnoreCase("CITA"))
            throw new ParseException("Formato incorrecto: " + linea);
        try {
            LocalDateTime fechaHora = LocalDateTime.parse(c[3], CitaMedica.FORMATO);
            int duracion = Integer.parseInt(c[4]);
            return new CitaMedica(c[1], c[2], fechaHora, duracion);
        } catch (DateTimeParseException e) {
            throw new ParseException("Fecha y hora no válida: '" + c[3] + "'");
        } catch (NumberFormatException e) {      // antes que IllegalArgumentException: es subclase suya
            throw new ParseException("Duración no numérica: '" + c[4] + "'");
        } catch (IllegalArgumentException e) {
            throw new ParseException("Datos no válidos: " + e.getMessage());
        }
    }
}
```

**2.3: `AgendaApp`**
```java
public class AgendaApp {
    public static void main(String[] args) {
        Agenda agenda = new Agenda("Clínica Central", FuenteDeDatos.DATOS_CITAS.length);
        for (int i = 0; i < FuenteDeDatos.DATOS_CITAS.length; i++) {
            try {
                CitaMedica cita = CitaParser.parse(FuenteDeDatos.DATOS_CITAS[i]);
                if (!agenda.agregarCita(cita))
                    System.out.println("Línea " + (i + 1) + ": cita repetida o agenda llena.");
            } catch (ParseException e) {
                System.out.println("Línea " + (i + 1) + ": " + e.getMessage());
            }
        }
        agenda.mostrarAgenda();
        agenda.ordenarPorFecha();
        agenda.mostrarAgenda();
        System.out.println(agenda.eliminarCita(2) ? "Cita 2 eliminada." : "No existe la cita 2.");
        System.out.println(agenda.eliminarCita(99) ? "Cita 99 eliminada." : "No existe la cita 99.");
        agenda.mostrarAgenda();
    }
}
```

**Lo que se corrige**
- `contadorCitas` es `static`; `identificador` no. Se incrementa **después** de validar.
- `LocalDateTime` se compara con `equals` y `compareTo`, nunca con `==` ni `<`.
- `catch (NumberFormatException)` va **antes** que `catch (IllegalArgumentException)`: es una subclase, y al revés **no compila**.
- `split(";", -1)` conserva los campos vacíos del final; con `split(";")` se pierden.
- El `try/catch` va **dentro** del bucle: una línea mala no para la carga.
- En `eliminarCita`, `return` justo después de compactar.

</details>
