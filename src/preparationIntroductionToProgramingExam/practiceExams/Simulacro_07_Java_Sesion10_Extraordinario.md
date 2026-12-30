# Simulacro 7: extraordinario en Java, a partir de la Sesión 10

**Introducción a la Programación, Simulacro en Java, Duración: 2 horas, Sin apuntes ni ordenador**

La otra mitad de la [Sesión 10](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion10.md): lo que el [Simulacro 6](Simulacro_06_Java_Sesion10_Ordinario.md) deja fuera. Hazlo también si solo vas al ordinario, porque la herencia puede caer en cualquiera de las dos convocatorias.
- Ejercicio 1: **matriz simétrica** y **producto de matrices** (Tema 6, aún no han caído).
- Ejercicio 2: **citas con herencia**, clase abstracta, polimorfismo y un parser que crea el subtipo según la línea.

> Hazlo primero en papel y cronometrado. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Escribe un programa **`MatricesApp`** que trabaje con una matriz cuadrada de enteros, con métodos estáticos.

**1. (1 punto)** Menú. Las opciones 2 y 3 necesitan haber ejecutado antes la opción 1.
```
--- Menú principal ---
1. Generar matriz aleatoria
2. Comprobar simetría
3. Producto por la traspuesta
4. Salir
Elige una opción:
```

**2. (1 punto)** *Generar.* Pide el tamaño N, entre **2 y 6**, y genera una matriz N×N con enteros aleatorios en **[-5, 5]**. La muestra con `printf` en columnas alineadas.
```
Elige una opción: 1
Tamaño de la matriz cuadrada (2-6): 1
El tamaño debe estar entre 2 y 6.
Tamaño de la matriz cuadrada (2-6): 3
    1    2    0
   -3    4    5
    2   -1    3
```

**3. (1 punto)** *Simetría.* Una matriz es simétrica si `m[i][j] == m[j][i]` para todo `i`, `j`. Escribe `esSimetrica(int[][])`, que deja de comprobar en cuanto encuentra una diferencia.
```
Elige una opción: 2
La matriz no es simétrica.
```

**4. (2 puntos)** *Producto por la traspuesta.* Calcula la traspuesta de A y el producto **C = A × Aᵀ**, con `C[i][j] = Σk A[i][k] * B[k][j]`. Muestra C y comprueba si es simétrica (debe serlo siempre: te sirve para saber si lo has hecho bien).
```
Elige una opción: 3
    5    5    0
    5   50    5
    0    5   14
El producto es simétrico.
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```java
import java.util.Scanner;

public class MatricesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = null;
        int opcion;
        do {
            System.out.println("--- Menú principal ---");
            System.out.println("1. Generar matriz aleatoria");
            System.out.println("2. Comprobar simetría");
            System.out.println("3. Producto por la traspuesta");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    a = generar(sc);
                    mostrar(a);
                    break;
                case 2:
                    if (a == null) System.out.println("Primero debe ejecutar la opción 1.");
                    else System.out.println(esSimetrica(a) ? "La matriz es simétrica." : "La matriz no es simétrica.");
                    break;
                case 3:
                    if (a == null) System.out.println("Primero debe ejecutar la opción 1.");
                    else {
                        int[][] p = producto(a, traspuesta(a));
                        mostrar(p);
                        System.out.println(esSimetrica(p) ? "El producto es simétrico." : "El producto no es simétrico.");
                    }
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

    public static int[][] generar(Scanner sc) {
        int n;
        do {
            System.out.print("Tamaño de la matriz cuadrada (2-6): ");
            n = sc.nextInt();
            if (n < 2 || n > 6) System.out.println("El tamaño debe estar entre 2 y 6.");
        } while (n < 2 || n > 6);
        int[][] m = new int[n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                m[i][j] = (int) (Math.random() * 11) - 5;     // [-5, 5]: 11 valores
        return m;
    }

    public static void mostrar(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) System.out.printf("%5d", m[i][j]);
            System.out.println();
        }
    }

    // Basta comparar la triangular superior con la inferior.
    public static boolean esSimetrica(int[][] m) {
        for (int i = 0; i < m.length - 1; i++)
            for (int j = i + 1; j < m.length; j++)
                if (m[i][j] != m[j][i]) return false;
        return true;
    }

    public static int[][] traspuesta(int[][] m) {
        int[][] t = new int[m[0].length][m.length];
        for (int i = 0; i < m.length; i++)
            for (int j = 0; j < m[i].length; j++)
                t[j][i] = m[i][j];
        return t;
    }

    public static int[][] producto(int[][] a, int[][] b) {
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
- Simetría: `j` empieza en `i + 1`. Devolver `true` solo **después** de los dos bucles.
- Producto: tres bucles y acumular en `c[i][j]`. El resultado tiene las filas de A y las columnas de B.
- La traspuesta se guarda en una matriz **nueva**; si la escribes sobre la original, pisas datos.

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
