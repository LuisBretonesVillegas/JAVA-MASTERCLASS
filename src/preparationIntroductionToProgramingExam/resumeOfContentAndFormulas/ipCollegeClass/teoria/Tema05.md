# Tema 5 · Clases y objetos

Principios de la POO, clases, constructores, métodos básicos (`toString`, `equals`, `compareTo`), paquetes y visibilidad, paso de objetos, composición, herencia, clases abstractas, interfaces y excepciones. Prácticas asociadas: [Sesión 07](../practicas/Sesion07.md), [08](../practicas/Sesion08.md) y [09](../practicas/Sesion09.md) (excepciones). Las fichas de [contenidosPOOExamen](../contenidosPOOExamen/README.md) lo aplican al formato del examen.

## Principios
- POO: el programa se organiza alrededor de los **datos** (objetos = estado + comportamiento), no de las funciones.
- **Abstracción** (quedarse con lo esencial), **encapsulamiento** (datos privados, acceso por métodos), **herencia** (subclases que reutilizan la superclase), **polimorfismo** (un mismo mensaje se comporta distinto según el objeto).
- **Clase** = plantilla; **objeto/instancia** = ejemplar concreto en memoria. Enviar un mensaje = llamar a un método: `c1.acelerar(50)`.

## Miembros de instancia y de clase
| | De instancia | De clase (`static`) |
|---|---|---|
| Atributo | un valor por objeto | uno compartido por todos (p. ej. `contadorCoches`) |
| Método | actúa sobre un objeto: `c1.acelerar()` | se llama con la clase: `Coche.obtenerNumeroCoches()` |

## Constructores
- Mismo nombre que la clase, sin tipo de retorno (ni `void`), normalmente `public`, admite sobrecarga.
- Si no escribes ninguno, Java crea uno por defecto (primitivos a 0/`false`, referencias a `null`).
- `this.x = x` distingue atributo de parámetro. `this(...)` llama a otro constructor de la clase (primera sentencia).
- **Constructor copia**: `public Hora(Hora h) { this.hora = h.hora; ... }`

## Uso de objetos
`Rectangulo r;` (referencia `null`) → `r = new Rectangulo(1, 1, 1, 1);` → `r.calcularArea()`. Acceder a algo de una referencia `null` lanza `NullPointerException`.

## Métodos básicos
- Atributos `private` + **getters** (consultan) y **setters** (modifican).
- `toString()`: devuelve el estado como String (`String.format("%02d:%02d:%02d", h, m, s)`).
- `equals(Object o)`: igualdad de contenido.
```java
@Override public boolean equals(Object obj) {
    if (this == obj) return true;
    if (obj == null || getClass() != obj.getClass()) return false;
    Hora o = (Hora) obj;
    return hora == o.hora && minuto == o.minuto && segundo == o.segundo;
}
```
- `hashCode()`: si sobrescribes `equals`, también `hashCode` (objetos iguales → mismo hash).
- `compareTo(o)`: `<0` si `this` va antes, `0` si iguales, `>0` si va después.

## Paquetes y visibilidad
`java.lang` (se importa solo), `java.util`, `java.io`, `java.time`… `import paquete.Clase;` o `import paquete.*;`.

| Modificador | Clase | Paquete | Subclase | Otros paquetes |
|---|---|---|---|---|
| `public` | ✓ | ✓ | ✓ | ✓ |
| `protected` | ✓ | ✓ | ✓ | — |
| (ninguno) | ✓ | ✓ | — | — |
| `private` | ✓ | — | — | — |

UML: `+` public, `-` private, `#` protected, `~` paquete; atributos y métodos estáticos subrayados; abstractos en cursiva.

## Paso de objetos a métodos
Se pasa por valor **la referencia**: el método trabaja sobre el mismo objeto (en el *heap*) y los cambios se ven fuera. Las variables locales y parámetros viven en la pila (*stack*).

## Composición (tiene-un)
Una clase tiene atributos que son objetos de otras: `RectanguloCom` tiene un `Punto` origen; `Examen` tiene una `Fecha` y una `Hora`; `Agenda` tiene un `CitaMedica[]`.

## Herencia (es-un)
```java
public class RectanguloHer extends ObjGeometrico {
    private double ancho, alto;
    public RectanguloHer(double x, double y, double ancho, double alto) {
        super(x, y);                       // constructor de la superclase, primera instrucción
        this.ancho = ancho; this.alto = alto;
    }
    @Override public String toString() { return super.toString() + " ancho=" + ancho; }
}
```
- Se heredan todos los miembros, pero los `private` no son visibles en la subclase (se accede con getters). `protected` sí.
- Todas las clases heredan de `Object` (`toString`, `equals`, `hashCode`, `getClass`).
- Herencia **simple**: una sola superclase.

## Clases abstractas e interfaces
- **Abstracta**: `abstract class`, no se instancia, tiene al menos un método `abstract` sin cuerpo (`public abstract void interpretar();`) que la primera subclase concreta debe implementar.
- **Interfaz**: `interface` con métodos abstractos (y `default`/`static`) y constantes (`static final`). Una clase la `implements`. Se pueden implementar varias: `class Cuadrado extends Figura implements Dibujable, Rotable`.
- `Comparable<T>`: un único método `int compareTo(T o)`; lo usa `Arrays.sort`.
- Una variable de tipo superclase o interfaz puede apuntar a cualquier subtipo (polimorfismo): `Instrumento i = new Piano(); i.interpretar();`

## Excepciones
```java
try {
    // código que puede fallar
} catch (ArithmeticException e) {      // de lo más específico...
    System.out.println(e.getMessage());
} catch (Exception e) {                // ...a lo más general (al revés, el segundo catch es inalcanzable)
    e.printStackTrace();
} finally {
    // se ejecuta siempre
}
```
- Jerarquía: `Throwable` → `Error` (graves, de la JVM, no se tratan) y `Exception` (las que trata el programa).
- **Comprobadas** (`IOException`, `FileNotFoundException`, `ParseException`…): el compilador obliga a capturarlas o declararlas con `throws`. **No comprobadas** (`RuntimeException` y derivadas): no hace falta, suelen ser errores de programación.
- Las habituales: `ArithmeticException` (división entera por 0), `ArrayIndexOutOfBoundsException`, `NullPointerException`, `NumberFormatException` (`Integer.parseInt("doce")`), `InputMismatchException` (`Scanner.nextInt()` con texto), `ClassCastException`, `IllegalArgumentException` (argumento no válido, la que se lanza al validar).
- Solo se ejecuta el primer `catch` que encaja. `finally` se ejecuta siempre, haya excepción o no (cerrar recursos).
- `throw` lanza una excepción; `throws` en la cabecera declara las que puede lanzar el método. Validar en el constructor/setter y lanzar `IllegalArgumentException` antes de asignar nada (ver [Sesión 09](../practicas/Sesion09.md)).
- **Excepción propia**:
```java
public class DemasiadoRapidoException extends Exception {
    public DemasiadoRapidoException(String msg) { super(msg); }
}
public void acelerar(int v) throws DemasiadoRapidoException {
    if (velocidad + v > limite) throw new DemasiadoRapidoException("Supera " + limite + " km/h");
    velocidad += v;
}
```
Otro ejemplo de los apuntes de excepciones: `EdadInvalidaException extends Exception`, lanzada por `setEdad` cuando la edad es negativa; quien llama a `setEdad` está obligado a usar `try-catch` (o a propagarla con `throws`) por ser comprobada.

## Ejercicios resueltos del tema
| # | Clases | Qué enseña |
|---|---|---|
| 1 | `Hora` | 3 constructores (2 y 3 `int`, copia), getters/setters, `toString` `hh:mm:ss`, `equals`, `compareTo`, `incrementaSegundo()` con cambio de minuto, hora y día (23:59:59 → 00:00:00) |
| 2 | `Bombilla` | atributo de clase `interruptorGeneralEncendido` + atributo de instancia; encendida solo si los dos lo están |
| 3 | `ArrayEnteros` | clase que envuelve un `int[]`: constructores, `setArray(valor)`, `get/setValorElemento` con control de rango, `equals`, `toString`; `compareTo` según `getRangoValores()` (máximo − mínimo) |
| 4 | `Examen`, `Fecha`, `Hora` | **composición**; el constructor de `Hora` valida con excepciones |
| 5 | `Vehiculo` → `Coche`, `Camion` (+ `Remolque`) | **herencia** + composición + `DemasiadoRapidoException` (límite 120, 100 con remolque) |
| 6 | `Instrumento` (abstracta) → `Clarinete`, `Guitarra`, `Piano`, `Tambor` | método abstracto `interpretar()`, `enum Nota {DO, RE, ...}`, array de notas con `anadirNota()` mientras haya hueco |
| 7 | `Publicacion` → `Libro`, `Revista`; interfaz `Prestable` | herencia + **interfaz** (`prestar()`, `devolver()`) solo en `Libro` |
