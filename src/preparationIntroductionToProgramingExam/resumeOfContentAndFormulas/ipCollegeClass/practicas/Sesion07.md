# Sesión 07 · Biblioteca estándar e introducción a POO

Primeras clases propias (atributos privados, constructor, métodos de instancia) completando plantillas, usando `System`, `Runtime`, `String`, `StringBuffer`, wrappers, `java.time` y `Random`. Teoría asociada: [Tema 4](../teoria/Tema04.md) y el inicio del [Tema 5](../teoria/Tema05.md).

Paquete `org.ip2027.sesion07`. Cada clase del dominio tiene su `App` con el `main`.

| Clase · App | Concepto POO | Librería |
|---|---|---|
| — · `Sistema` | solo `main`, uso estático | `System`, `Runtime` |
| `Poema` · `StringsApp` | primera clase: atributo privado inmutable, consultores | `String` |
| — · `StringVSStringBuffer` | medir rendimiento | `String` vs `StringBuffer`, `nanoTime` |
| `BloqueCaracteres` · `EnvoltoriosApp` | array de objetos | `Integer`, `Double`, `Character`, Unicode |
| `Persona` · `FechasApp` | atributo de tipo objeto (`LocalDate`) | `java.time` |
| `Dado` · `SimulacionDadosApp` | **estado mutable**, varios objetos independientes | `Random` |
| `Password` · `ValidadorPasswordApp` | métodos booleanos cohesivos | `Character.isXxx` |

## Sistema
`System.currentTimeMillis()`, `System.nanoTime()`, `System.getProperty("java.version" | "os.name" | "user.dir")`, `System.err.println(...)` (sale en rojo), `Runtime.getRuntime().availableProcessors()`, `totalMemory()` / `freeMemory()` (bytes → `/ (1024.0*1024)` para MB) y `System.exit(1)` al final.

## Poema (String)
| Método | Implementación |
|---|---|
| `primeraPalabra()` | `texto.split(" ")[0]` (o `substring(0, indexOf(' '))`) |
| `ultimaPalabra()` | `texto.substring(texto.lastIndexOf(' ') + 1)` |
| `contiene(c)` | `texto.contains(c)` |
| `contarApariciones(c)` | bucle con `indexOf(c, desde)` avanzando `pos + c.length()` |
| `primeraPosicion / ultimaPosicion(c)` | `indexOf` / `lastIndexOf` |
| `primerosCaracteres(n)` | `substring(0, n)` |
| `reemplazar(o, d)` | `replace(o, d)` (devuelve otro String, el original no cambia) |
| `enMayusculas()`, `longitud()` | `toUpperCase()`, `length()` |
| `primerCaracter / ultimoCaracter()` | `charAt(0)`, `charAt(length()-1)` |

## String vs StringBuffer
1000 concatenaciones: con `+` cada vuelta crea un String nuevo (inmutable); con `StringBuffer.append()` se modifica el mismo búfer → órdenes de magnitud más rápido. `StringBuffer` está sincronizado; `StringBuilder` es igual sin sincronizar.

## BloqueCaracteres (wrappers + Unicode)
Atributos `nombre`, `codigoInicio`, `codigoFin`. `mostrarCaracteres()` recorre los códigos e imprime `Character.toString(codigo)` con salto cada 16; `cantidadCaracteres()` = `fin - inicio + 1`; `contiene(c)` = `c >= inicio && c <= fin`. Se trabaja con `int` porque los emojis (128512…) no caben en un `char`.
Bloques: ASCII 32-126, matemáticos 8704-8959, caja 9472-9599, emojis 128512-128591, guardados en `BloqueCaracteres[]`.
Wrappers: `Integer.MIN_VALUE/MAX_VALUE`, `Integer.valueOf`, `Integer.parseInt`, `Math.round(d)`, `d.intValue()`, `Character.toUpperCase`.

## Persona (java.time)
```java
private LocalDate fechaNacimiento;
public int calcularEdad()            { return Period.between(fechaNacimiento, LocalDate.now()).getYears(); }
public int edadEnFecha(LocalDate f)  { return Period.between(fechaNacimiento, f).getYears(); }
public LocalDate proximoCumpleanos() {
    LocalDate hoy = LocalDate.now(), c = fechaNacimiento.withYear(hoy.getYear());
    return c.isBefore(hoy) ? c.plusYears(1) : c;          // si ya pasó, el año que viene
}
public long diasHastaCumpleanos()    { return ChronoUnit.DAYS.between(LocalDate.now(), proximoCumpleanos()); }
public DayOfWeek diaSemanaCumpleanos(){ return proximoCumpleanos().getDayOfWeek(); }
public boolean cumpleanosEnFinDeSemana() { DayOfWeek d = diaSemanaCumpleanos(); return d == DayOfWeek.SATURDAY || d == DayOfWeek.SUNDAY; }
public long diasVividos()            { return ChronoUnit.DAYS.between(fechaNacimiento, LocalDate.now()); }
```
Leer: `LocalDate.parse(texto, DateTimeFormatter.ofPattern("dd/MM/yyyy"))`.

## Dado (estado mutable)
```java
public int lanzar() { valorActual = random.nextInt(numeroCaras) + 1; return valorActual; }
```
Simulación: 1000 tiradas, `int[] frec = new int[6]; frec[d.lanzar() - 1]++;` y porcentaje `frec[i] * 100.0 / 1000`.

## Password
`longitudValida()` (`>= 8`), `tieneMayusculas()`, `tieneMinusculas()`, `tieneNumeros()` (recorren con `charAt` y `Character.isUpperCase/isLowerCase/isDigit`), y `esValida()` = la conjunción de las cuatro. La app imprime `[OK]` / `[X]` por requisito y las reglas que fallan.

## Paso a Python
Clase con `class`, constructor `__init__(self, ...)`, atributos en `self._atributo` (privado por convención). Equivalencias: `chr(codigo)`, `datetime.strptime(t, "%d/%m/%Y").date()`, `(hoy - nac).days`, `random.randint(1, caras)` (incluye ambos extremos). `StringVSStringBuffer` no se hace en Python.

## Ejercicios extra (Liang)
Ya resueltos: 9.1 Rectangle, 9.2 Stock, 9.4 Random con semilla, 9.7 Account, 10.1 Time. Nuevos: 9.6 Stopwatch (como `Sistema`) y 10.3 MyInteger (wrappers). Lista completa por sesión en la [selección de ejercicios del libro](../../../Notes/Seleccion_Ejercicios_Libro_Java.md).
