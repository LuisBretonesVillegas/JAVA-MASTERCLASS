# Tema 4 · Librerías básicas

Las clases de la biblioteca estándar: `String`, `StringBuffer`/`StringBuilder`, wrappers, `Math`, `BigInteger`/`BigDecimal`, `Arrays`, y en el anexo `System`, `Runtime`, fechas y `Random`. Práctica asociada: [Sesión 07](../practicas/Sesion07.md).

## String (inmutable, `java.lang`)
| Método | Devuelve |
|---|---|
| `equals(s)`, `equalsIgnoreCase(s)` | `true` si mismo contenido (`==` compara referencias) |
| `compareTo(s)` | `<0`, `0`, `>0` según orden alfabético |
| `startsWith(p)`, `endsWith(s)`, `contains(s)` | `boolean` |
| `length()`, `charAt(i)` | longitud, carácter en `i` |
| `concat(s)` / `+` | nuevo String |
| `substring(ini)`, `substring(ini, fin)` | de `ini` a `fin-1` |
| `toLowerCase()`, `toUpperCase()`, `trim()` | nuevo String |
| `indexOf(ch|s)`, `indexOf(ch|s, desde)`, `lastIndexOf(...)` | posición o `-1` |
| `replace(a, b)` | nuevo String |
| `String.valueOf(x)` | `x` como String (método de clase) |
| `split(sep)` | `String[]`; `split("\\s+")` para uno o más espacios; ojo con espacios tras comas |
| `String.format(fmt, ...)` | como `printf` pero devuelve el String |

## StringBuffer / StringBuilder (mutables)
`append(x)`, `insert(pos, x)`, `delete(ini, fin)`, `deleteCharAt(i)`, `replace(ini, fin, s)`, `reverse()`, `setCharAt(i, c)`, `toString()`. Capacidad inicial 16 (o la indicada, o longitud + 16). `StringBuffer` está sincronizado (varios hilos); `StringBuilder` no y es más rápido con un solo hilo. Para concatenar en bucles, siempre uno de estos.

## Wrappers
`int`→`Integer`, `double`→`Double`, `char`→`Character`, `byte`→`Byte`… Los numéricos heredan de `Number` e implementan `Comparable`. Autoboxing: `Integer x = 5;`.
- `Integer.parseInt("99")`, `Double.parseDouble("2.5")`, `Integer.valueOf(20)`, `Integer.MIN_VALUE` / `MAX_VALUE`, `x.intValue()`, `x.compareTo(y)`.
- `Character.isDigit`, `isLetter`, `isLetterOrDigit`, `isLowerCase`, `isUpperCase`, `toLowerCase`, `toUpperCase`.

## Math
Solo métodos y constantes de clase: `Math.PI`, `Math.E`, `sqrt`, `pow`, `abs`, `max`, `min`, `round`, `floor`, `ceil`, `random()`.

## BigInteger y BigDecimal (`java.math`)
Enteros de cualquier tamaño y reales de precisión arbitraria. Inmutables. Se crean con `new BigInteger("...")` y se opera con `add`, `subtract`, `multiply`, `divide`, `compareTo` (no con `+ - * / ==`). En `BigDecimal.divide` hay que indicar escala y redondeo. Ejemplo: factorial grande con `BigInteger`.

## Arrays (`java.util.Arrays`, métodos estáticos)
`sort(a)` (objetos: necesitan `Comparable`), `equals(a, b)` (elemento a elemento, usa `equals` en objetos), `fill(a, v)`, `toString(a)`, `binarySearch(a, k)` (**a ordenado**; negativo si no está), `copyOf(a, n)`, `copyOfRange(a, ini, fin)`.

## Anexo · System y Runtime
- `System.out`, `System.err`, `System.in`. No se instancia: todo es `static`.
- `currentTimeMillis()` (desde 1/1/1970), `nanoTime()` (para medir duraciones), `exit(0|1)`, `getProperty("java.version" | "os.name" | "user.dir" | "user.home" | "line.separator"...)`, `arraycopy(orig, ini, dest, iniDest, n)`.
- `Runtime.getRuntime()` (singleton): `totalMemory()`, `freeMemory()`, `maxMemory()` en bytes, `availableProcessors()`.

## Anexo · Fechas con java.time (Java 8+, la recomendada)
`java.util.Date`/`Calendar` es la API antigua (en `Calendar` enero es 0).
```java
LocalDate hoy = LocalDate.now();
LocalDate f = LocalDate.of(2004, 3, 6);
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
LocalDate leida = LocalDate.parse("09/08/2022", fmt);      // DateTimeParseException si no encaja
String texto = f.format(fmt);
f.getYear(); f.getMonthValue(); f.getDayOfMonth(); f.getDayOfWeek(); f.getDayOfYear();
f.plusDays(7).plusMonths(3); f.withYear(2027);             // devuelven fechas NUEVAS (inmutable)
f.isBefore(g); f.isAfter(g); f.isEqual(g);
ChronoUnit.DAYS.between(f, g);  ChronoUnit.YEARS.between(f, g);
Period.between(f, g).getYears();
```
`LocalTime` (hora), `LocalDateTime` (fecha y hora: `LocalDateTime.of(2027, 2, 12, 10, 30)`, patrón `"dd/MM/yyyy HH:mm"`), `Instant`, `Duration`.
Lectura validada: `do { try { f = LocalDate.parse(sc.nextLine(), fmt); ok = true; } catch (DateTimeParseException e) { ... } } while (!ok);`

## Anexo · Random (`java.util`)
`new Random()` o `new Random(semilla)` (misma semilla → misma secuencia). `nextInt(n)` en `[0, n)`, `nextDouble()` en `[0, 1)`, `nextBoolean()`, `nextGaussian()` (media 0, desviación 1).
- Dado regular: `random.nextInt(6) + 1`.
- Dado cargado: sacar `1..100` y restar las probabilidades acumuladas de cada cara hasta que el valor quede dentro.
- Dado gaussiano: los valores centrales salen más.
