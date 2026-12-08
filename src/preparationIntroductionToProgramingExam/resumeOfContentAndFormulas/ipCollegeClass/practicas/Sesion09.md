# Sesión 09 · Ordenación, búsqueda y excepciones

Validar entradas y datos con excepciones, los tres algoritmos de ordenación (inserción, burbuja, selección) y las búsquedas lineal y binaria, sobrecargados para `int[]`, `double[]` y `Comparable[]`, y ordenar las citas médicas de la sesión 08. Teoría asociada: [Tema 6](../teoria/Tema06.md) y las excepciones del [Tema 5](../teoria/Tema05.md). Junto con la sesión 08, es **el núcleo del ejercicio 2 del examen**.

Paquetes `org.ip2027.sesion09.excepciones`, `...sesion09.ordenacion` y `...sesion09.busqueda`.

## ValidacionEntrada
Leer un entero y capturar `InputMismatchException` («Error: Debe introducir un número entero.»). Con `Integer.parseInt("doce")` la excepción es `NumberFormatException`.

Patrón para leer una opción de menú sin que el programa se caiga:
```java
int opcion = -1;
boolean ok = false;
do {
    System.out.print("Introduzca la opción: ");
    try {
        opcion = sc.nextInt();
        ok = true;
    } catch (InputMismatchException e) {
        System.out.println("Error: debe introducir un número.");
        sc.nextLine();                 // descartar lo que se escribió mal, si no, bucle infinito
    }
} while (!ok);
```

## CitaMedica con validaciones (sobre la v2 de la sesión 08)
```java
public CitaMedica(String profesional, String especialidad, LocalDateTime fechaHora)
        throws IllegalArgumentException {
    setProfesional(profesional);           // los setters validan
    setEspecialidad(especialidad);
    setFechaHora(fechaHora);
    this.identificador = ++contadorCitas;  // DESPUÉS de validar: si falla, no se gasta un id
}
public void setProfesional(String p) throws IllegalArgumentException {
    if (p == null || p.trim().isEmpty())
        throw new IllegalArgumentException("El nombre del profesional no puede estar vacío.");
    this.profesional = p;                  // solo se asigna si es válido
}
public void setFechaHora(LocalDateTime f) throws IllegalArgumentException {
    if (f == null) throw new IllegalArgumentException("La fecha y hora no puede ser nula.");
    this.fechaHora = f;
}
```
- `throw` lanza; `throws` en la cabecera avisa de lo que puede salir. `IllegalArgumentException` no es comprobada: aquí se declara solo para que se vea.
- `ValidacionCitaApp`: un `try-catch` **independiente** por cada prueba (crear con datos malos, modificar con datos malos) y comprobar que tras un setter inválido el dato anterior sigue igual.

## Ordenacion (métodos estáticos, todos sobrecargados para `int[]`, `double[]` y `Comparable[]`)
```java
public static void ordenacionInsercion(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int actual = a[i], j = i - 1;
        while (j >= 0 && a[j] > actual) { a[j + 1] = a[j]; j--; }   // desplazar
        a[j + 1] = actual;
    }
}
public static void ordenacionBurbuja(int[] a) {
    for (int i = 0; i < a.length - 1; i++)
        for (int j = 0; j < a.length - 1 - i; j++)
            if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; }
}
public static void ordenacionSeleccion(int[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        int min = i;
        for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
        int t = a[i]; a[i] = a[min]; a[min] = t;
    }
}
```
Versión `Comparable[]`: igual, cambiando `a[j] > actual` por `a[j].compareTo(actual) > 0` y los `int` por `Comparable`. Sirve para `String[]`, `CitaMedica[]`, `Fraccion[]`… (polimorfismo: se ejecuta el `compareTo` de cada clase). Mezclar tipos en el mismo array da `ClassCastException`. Se usa `Comparable` sin parametrizar (sale un aviso del compilador, es normal).

`OrdenacionApp`: menú (1 inserción, 2 burbuja, 3 selección, 0 salir) que ordena un `int[]`, un `double[]` y un `String[]` de ciudades, mostrando antes y después con `Arrays.toString`, y con la opción leída dentro de `try-catch`.

## Busqueda
| Método | Si no lo encuentra |
|---|---|
| `int busquedaLineal(int[] / double[] a, x)` | devuelve `-1` |
| `int busquedaLineal(Comparable[] a, Comparable x)` | lanza `ElementoNoEncontradoException` |
| `int busquedaBinariaIterativa(int[] / double[] a, x)` | devuelve `-1` |
| `int busquedaBinariaIterativa(Comparable[] a, Comparable x)` | lanza `ElementoNoEncontradoException` |

```java
public static int busquedaBinariaIterativa(Comparable[] a, Comparable x) {
    int primero = 0, ultimo = a.length - 1;
    while (primero <= ultimo) {
        int central = (primero + ultimo) / 2;
        int c = x.compareTo(a[central]);
        if (c == 0) return central;
        if (c < 0) ultimo = central - 1; else primero = central + 1;
    }
    throw new ElementoNoEncontradoException("No se encontró " + x);
}
public class ElementoNoEncontradoException extends RuntimeException {
    public ElementoNoEncontradoException(String mensaje) { super(mensaje); }
}
```
- La binaria exige el array **ordenado con el mismo criterio** que usa la búsqueda; la lineal no.
- Dos estrategias para «no encontrado»: valor especial `-1` (hay que comprobarlo siempre) o excepción (al ser `RuntimeException` no es obligatorio capturarla, pero en `BusquedaApp` se pide `try-catch`).
- `BusquedaApp`: menú de 6 opciones (lineal/binaria × enteros/doubles/cadenas), validando con `try-catch` tanto la opción como el valor buscado.

## CitasMedicasOrdenacionApp
- La `CitaMedica` abstracta de la sesión 08 pasa a `implements Comparable` con `compareTo(Object otro)`: primero `fechaHora`, si empatan el identificador. Las subclases lo heredan.
- Array `CitaMedica[]` de al menos 6 citas **de los dos subtipos**, desordenadas y con dos a la misma hora (para ver el desempate).
- Ordenar **copias** del original con cada algoritmo y comprobar que los tres dan lo mismo. La copia, con `for` clásico (nada de `Arrays.copyOf` ni `System.arraycopy`):
```java
CitaMedica[] copia = new CitaMedica[citas.length];
for (int i = 0; i < citas.length; i++) copia[i] = citas[i];
Ordenacion.ordenacionInsercion(copia);
```

## Ejercicios extra (Liang)
Ya resueltos: 7.17 Sort students y 7.20 Descending bubble sort. Nuevos: 12.1 NumberFormatException, 12.3 InputMismatchException, 12.5 IllegalTriangleException (excepción en el constructor), 13.5 / 13.6 Comparable y 23.1 Generic bubble sort. Lista completa por sesión en la [selección de ejercicios del libro](../../../Notes/Seleccion_Ejercicios_Libro_Java.md).
