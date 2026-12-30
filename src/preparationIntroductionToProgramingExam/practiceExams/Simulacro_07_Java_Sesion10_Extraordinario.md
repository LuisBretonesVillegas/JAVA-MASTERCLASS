# Simulacro 7: extraordinario en Java, a partir de la Sesión 10

**Introducción a la Programación, Simulacro en Java, Duración: 2 horas, Sin apuntes ni ordenador**

La otra mitad de la [Sesión 10](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion10.md): lo que el [Simulacro 6](Simulacro_06_Java_Sesion10_Ordinario.md) deja fuera. Hazlo también si solo vas al ordinario, porque la herencia puede caer en cualquiera de las dos convocatorias.
- Ejercicio 1: **columna de suma mayor** y **multiplicación de matrices** (sesiones 05 y 06, aún no han caído).
- Ejercicio 2: **citas con herencia**, clase abstracta, polimorfismo y un parser que crea el subtipo según la línea.

> Hazlo primero en papel y cronometrado. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Escribe un programa **`MatricesApp`** que trabaje con dos matrices cuadradas de enteros, **A** y **B**, con métodos estáticos.

**1. (1 punto)** Menú. Las opciones 2 y 3 necesitan haber ejecutado antes la opción 1.
```
--- Menú principal ---
1. Generar matrices A y B
2. Columna de suma mayor de A
3. Multiplicar A x B
4. Salir
Elige una opción:
```

**2. (1 punto)** *Generar.* Pide el tamaño N, entre **2 y 6**, y genera dos matrices N×N con enteros aleatorios en **[-5, 5]**. Las muestra con `printf` en columnas alineadas.
```
Elige una opción: 1
Tamaño de las matrices (2-6): 1
El tamaño debe estar entre 2 y 6.
Tamaño de las matrices (2-6): 3
Matriz A:
    1    2    0
   -3    4    5
    2   -1    3
Matriz B:
    2    0    1
    1   -1    3
    0    4   -2
```

**3. (1 punto)** *Columna de suma mayor.* Escribe `int[] sumaColumnas(int[][])`, que devuelve un array con la suma de cada columna, y úsalo para mostrar la columna de suma mayor. Si hay empate, la primera.
```
Elige una opción: 2
La columna de suma mayor es la 3, con un total de 8.
```

**4. (2 puntos)** *Multiplicar.* Calcula y muestra C = A × B, con `C[i][j] = Σk A[i][k] * B[k][j]`. El método debe servir también para matrices no cuadradas y lanzar `IllegalArgumentException` si las columnas de la primera no coinciden con las filas de la segunda.
```
Elige una opción: 3
A x B:
    4   -2    7
   -2   16   -1
    3   13   -7
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```java
import java.util.Scanner;

public class MatricesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = null, b = null;
        int opcion;
        do {
            System.out.println("--- Menú principal ---");
            System.out.println("1. Generar matrices A y B");
            System.out.println("2. Columna de suma mayor de A");
            System.out.println("3. Multiplicar A x B");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    int n = leerTamano(sc);
                    a = generar(n);
                    b = generar(n);
                    mostrar("Matriz A:", a);
                    mostrar("Matriz B:", b);
                    break;
                case 2:
                    if (a == null) System.out.println("Primero debe ejecutar la opción 1.");
                    else mostrarColumnaMayor(a);
                    break;
                case 3:
                    if (a == null) System.out.println("Primero debe ejecutar la opción 1.");
                    else mostrar("A x B:", multiplicacionMatrices(a, b));
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);
        sc.close();
    }

    public static int leerTamano(Scanner sc) {
        int n;
        do {
            System.out.print("Tamaño de las matrices (2-6): ");
            n = sc.nextInt();
            if (n < 2 || n > 6) System.out.println("El tamaño debe estar entre 2 y 6.");
        } while (n < 2 || n > 6);
        return n;
    }

    public static int[][] generar(int n) {
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = (int) (Math.random() * 11) - 5;     // [-5, 5]: 11 valores
        return m;
    }

    public static void mostrar(String titulo, int[][] m) {
        System.out.println(titulo);
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) System.out.printf("%5d", m[i][j]);
            System.out.println();
        }
    }

    public static int[] sumaColumnas(int[][] m) {
        int[] suma = new int[m[0].length];                    // una posición por columna
        for (int j = 0; j < m[0].length; j++)
            for (int i = 0; i < m.length; i++)
                suma[j] += m[i][j];
        return suma;
    }

    public static void mostrarColumnaMayor(int[][] m) {
        int[] suma = sumaColumnas(m);
        int mayor = 0;                                        // posición, no valor
        for (int j = 1; j < suma.length; j++)
            if (suma[j] > suma[mayor]) mayor = j;
        System.out.println("La columna de suma mayor es la " + (mayor + 1)
                + ", con un total de " + suma[mayor] + ".");
    }

    public static int[][] multiplicacionMatrices(int[][] a, int[][] b) {
        if (a[0].length != b.length)
            throw new IllegalArgumentException("Dimensiones incompatibles.");
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++)
                    c[i][j] += a[i][k] * b[k][j];
        return c;
    }
}
```

**Lo que se corrige**
- Aleatorio en `[-5, 5]`: hay **11** valores, `(int) (Math.random() * 11) - 5`.
- `sumaColumnas`: el array tiene `m[0].length` posiciones y el bucle externo recorre columnas.
- La suma mayor puede ser negativa: compara con `suma[0]`, no con 0.
- Multiplicación: tres bucles y acumular en `c[i][j]`. El resultado tiene las filas de A y las columnas de B.

</details>

---

## Ejercicio 2 (5 puntos)

Basándose en el siguiente diagrama de clases, implemente en Java **únicamente** los apartados que se piden.

| Clase | Atributos | Métodos |
|---|---|---|
| *`CitaMedica`* (abstracta) *implements* `Comparable` | `FORMATO: DateTimeFormatter` (constante)<br>`- contadorCitas: int` (de clase)<br>`- identificador: int`<br>`- profesional: String`<br>`- fechaHora: LocalDateTime`<br>`- duracionMinutos: int` | `CitaMedica(profesional, fechaHora, duracionMinutos)` + getters<br>*`generarRecordatorio(): String`* (abstracto)<br>`toString(): String`<br>`compareTo(o: Object): int` |
| `CitaPresencial` *extends* `CitaMedica` | `- ubicacion: String` | constructor, `toString()`, `generarRecordatorio()` |
| `CitaTelemedicina` *extends* `CitaMedica` | `- plataforma: String` | constructor, `toString()`, `generarRecordatorio()` |
| `Agenda` | `- citas: CitaMedica[]`<br>`- contador: int` | `Agenda(maxCitas: int)`<br>`agregarCita(cita: CitaMedica): boolean`<br>`ordenar(): void`<br>`obtenerDuracionTotal(): String`<br>`mostrarAgenda(): void`<br>`mostrarRecordatorios(): void` |
| «final» `CitaParser` | | `parse(linea: String): CitaMedica throws ParseException` |
| `ParseException` *extends* `Exception` | | `ParseException(message: String)` |
| `CitasApp` | | `main(args: String[]): void` |

**1. (1,5 puntos)** Implemente la clase abstracta **`CitaMedica`**. El constructor lanza `IllegalArgumentException` si el profesional está vacío o la duración no es mayor que 0. `compareTo` ordena por **duración, de mayor a menor**, y, si coincide, por **fecha y hora**.

**2. (1 punto)** Implemente **`CitaPresencial`** y **`CitaTelemedicina`**, reutilizando el constructor y el `toString()` de la superclase. El recordatorio de la presencial es **15 minutos antes** y el de la telemedicina, **5 minutos antes**.

**3. (2,5 puntos)** Implemente:
- **`ParseException`** y **`CitaParser.parse(String)`** para líneas `"TIPO;profesional;fechaHora;duracion;datoEspecifico"`, que crea un subtipo u otro según `PRESENCIAL` o `TELEMEDICINA` (sin distinguir mayúsculas).
- De **`Agenda`**: `ordenar` con **burbuja**, `obtenerDuracionTotal` en formato `HH:mm` y `mostrarRecordatorios`, **sin usar `instanceof`**.
- **`CitasApp`**: carga los datos avisando de las líneas erróneas, ordena, muestra la agenda y los recordatorios.

```java
public final class FuenteDeDatos {
    private FuenteDeDatos() { }

    public static final String[] DATOS_CITAS = {
        "PRESENCIAL;Dra. Vega;12/02/2027 10:30;20;Centro de Salud Norte",
        "TELEMEDICINA;Dr. Ríos;13/02/2027 11:00;45;Plataforma Demo",
        "PRESENCIAL;Dr. Luna;10/02/2027 09:00;20;Clínica del Parque",
        "DOMICILIO;Dra. Sol;12/02/2027 11:00;30;Calle Mayor 1",
        "TELEMEDICINA;Dra. Martín;09/02/2027 13:00;-30;TeleSalud",
        "telemedicina;Dra. Pérez;11/02/2027 09:30;30;Consulta Virtual",
        "PRESENCIAL;Dr. García;08/02/2027 12:00"
    };
}
```

Salida esperada:
```
ADVERTENCIA, línea 4: Tipo de cita desconocido: 'DOMICILIO'.
ADVERTENCIA, línea 5: Datos no válidos: La duración debe ser mayor que cero minutos.
ADVERTENCIA, línea 7: Se esperaban 5 campos y hay 3.
1. 2 - Dr. Ríos - 13/02/2027 11:00 (45 min) [Telemedicina: Plataforma Demo]
2. 4 - Dra. Pérez - 11/02/2027 09:30 (30 min) [Telemedicina: Consulta Virtual]
3. 3 - Dr. Luna - 10/02/2027 09:00 (20 min) [Presencial: Clínica del Parque]
4. 1 - Dra. Vega - 12/02/2027 10:30 (20 min) [Presencial: Centro de Salud Norte]
Duración total: 01:55
Cita #2: conéctese a las 13/02/2027 10:55 en Plataforma Demo.
Cita #4: conéctese a las 11/02/2027 09:25 en Consulta Virtual.
Cita #3: llegue a las 10/02/2027 08:45 a Clínica del Parque.
Cita #1: llegue a las 12/02/2027 10:15 a Centro de Salud Norte.
```

<details>
<summary>Ver solución del ejercicio 2</summary>

**2.1: `CitaMedica`**
```java
public abstract class CitaMedica implements Comparable {
    public static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static int contadorCitas = 0;

    private final int identificador;
    private String profesional;
    private LocalDateTime fechaHora;
    private int duracionMinutos;

    public CitaMedica(String profesional, LocalDateTime fechaHora, int duracionMinutos) {
        if (profesional == null || profesional.trim().isEmpty())
            throw new IllegalArgumentException("El profesional no puede estar vacío.");
        if (duracionMinutos <= 0)
            throw new IllegalArgumentException("La duración debe ser mayor que cero minutos.");
        this.profesional = profesional;
        this.fechaHora = fechaHora;
        this.duracionMinutos = duracionMinutos;
        this.identificador = ++contadorCitas;
    }

    public int getIdentificador()       { return identificador; }
    public LocalDateTime getFechaHora() { return fechaHora; }
    public int getDuracionMinutos()     { return duracionMinutos; }

    public abstract String generarRecordatorio();

    @Override
    public String toString() {
        return identificador + " - " + profesional + " - " + fechaHora.format(FORMATO)
                + " (" + duracionMinutos + " min)";
    }

    // 1º duración, de mayor a menor; 2º fecha y hora.
    @Override
    public int compareTo(Object o) {
        CitaMedica otra = (CitaMedica) o;
        if (this.duracionMinutos != otra.duracionMinutos)
            return otra.duracionMinutos - this.duracionMinutos;     // descendente
        return this.fechaHora.compareTo(otra.fechaHora);
    }
}
```

**2.2: subclases**
```java
public class CitaPresencial extends CitaMedica {
    private String ubicacion;

    public CitaPresencial(String profesional, LocalDateTime fechaHora, int duracion, String ubicacion) {
        super(profesional, fechaHora, duracion);     // siempre la primera línea
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return super.toString() + " [Presencial: " + ubicacion + "]";
    }

    @Override
    public String generarRecordatorio() {
        return "Cita #" + getIdentificador() + ": llegue a las "
                + getFechaHora().minusMinutes(15).format(FORMATO) + " a " + ubicacion + ".";
    }
}

public class CitaTelemedicina extends CitaMedica {
    private String plataforma;

    public CitaTelemedicina(String profesional, LocalDateTime fechaHora, int duracion, String plataforma) {
        super(profesional, fechaHora, duracion);
        this.plataforma = plataforma;
    }

    @Override
    public String toString() {
        return super.toString() + " [Telemedicina: " + plataforma + "]";
    }

    @Override
    public String generarRecordatorio() {
        return "Cita #" + getIdentificador() + ": conéctese a las "
                + getFechaHora().minusMinutes(5).format(FORMATO) + " en " + plataforma + ".";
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

public final class CitaParser {
    private CitaParser() { }

    // Formato: "TIPO;profesional;fechaHora;duracion;datoEspecifico"
    public static CitaMedica parse(String linea) throws ParseException {
        String[] c = linea.split(";", -1);
        if (c.length != 5)
            throw new ParseException("Se esperaban 5 campos y hay " + c.length + ".");
        try {
            LocalDateTime fechaHora = LocalDateTime.parse(c[2], CitaMedica.FORMATO);
            int duracion = Integer.parseInt(c[3]);
            if (c[0].equalsIgnoreCase("PRESENCIAL"))
                return new CitaPresencial(c[1], fechaHora, duracion, c[4]);
            if (c[0].equalsIgnoreCase("TELEMEDICINA"))
                return new CitaTelemedicina(c[1], fechaHora, duracion, c[4]);
        } catch (DateTimeParseException e) {
            throw new ParseException("Fecha y hora no válida: '" + c[2] + "'.");
        } catch (NumberFormatException e) {
            throw new ParseException("Duración no numérica: '" + c[3] + "'.");
        } catch (IllegalArgumentException e) {
            throw new ParseException("Datos no válidos: " + e.getMessage());
        }
        throw new ParseException("Tipo de cita desconocido: '" + c[0] + "'.");
    }
}
```

**2.3: `Agenda`**
```java
public class Agenda {
    private CitaMedica[] citas;
    private int contador;

    public Agenda(int maxCitas) {
        citas = new CitaMedica[maxCitas];
        contador = 0;
    }

    public boolean agregarCita(CitaMedica cita) {
        if (contador == citas.length) return false;
        citas[contador] = cita;
        contador++;
        return true;
    }

    public void ordenar() {                                  // burbuja
        for (int i = 0; i < contador - 1; i++)
            for (int j = 0; j < contador - 1 - i; j++)
                if (citas[j].compareTo(citas[j + 1]) > 0) {
                    CitaMedica aux = citas[j];
                    citas[j] = citas[j + 1];
                    citas[j + 1] = aux;
                }
    }

    public String obtenerDuracionTotal() {                   // HH:mm
        int total = 0;
        for (int i = 0; i < contador; i++) total += citas[i].getDuracionMinutos();
        return String.format("%02d:%02d", total / 60, total % 60);
    }

    public void mostrarAgenda() {
        for (int i = 0; i < contador; i++) System.out.println((i + 1) + ". " + citas[i]);
        System.out.println("Duración total: " + obtenerDuracionTotal());
    }

    public void mostrarRecordatorios() {                     // polimorfismo: sin instanceof
        for (int i = 0; i < contador; i++) System.out.println(citas[i].generarRecordatorio());
    }
}
```

**2.3: `CitasApp`**
```java
public class CitasApp {
    public static void main(String[] args) {
        Agenda agenda = new Agenda(FuenteDeDatos.DATOS_CITAS.length);
        for (int i = 0; i < FuenteDeDatos.DATOS_CITAS.length; i++) {
            try {
                agenda.agregarCita(CitaParser.parse(FuenteDeDatos.DATOS_CITAS[i]));
            } catch (ParseException e) {
                System.out.println("ADVERTENCIA, línea " + (i + 1) + ": " + e.getMessage());
            }
        }
        agenda.ordenar();
        agenda.mostrarAgenda();
        agenda.mostrarRecordatorios();
    }
}
```

**Lo que se corrige**
- `abstract` en la clase y en el método, que no lleva cuerpo: `public abstract String generarRecordatorio();`
- `super(...)` como primera línea del constructor y `super.toString()` para no repetir código.
- Los atributos de la superclase son `private`: en las subclases se usan los **getters**.
- `parse` devuelve `CitaMedica`, aunque cree un subtipo (polimorfismo).
- Duración total: `total / 60` y `total % 60` con `%02d`.
- El tipo desconocido también es `ParseException`: que ninguna rama se quede sin `return` ni `throw`.

</details>
