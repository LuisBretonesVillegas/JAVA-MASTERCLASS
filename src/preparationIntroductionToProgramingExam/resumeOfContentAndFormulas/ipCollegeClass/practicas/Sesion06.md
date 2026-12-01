# Sesión 06 · Subprogramas: métodos estáticos

Se rehacen Estadística (S04), Matrices y PixelArt (S05) **partidos en métodos estáticos**, y se añade TablaDecision. Después, cada ejercicio se pasa a funciones de Python. Teoría asociada: [Tema 3](../teoria/Tema03.md).

Paquete `org.ip2027.sesion06` (Python: `src/main/python/org/ip2027/sesion06`, nombres en `snake_case`).

## Estadistica (mejorada)
Menú: cargar aleatorios · cargar manual · visualizar · operaciones · salir. Datos aleatorios en `[-10.0, 10.0]` con **una cifra decimal**.

| Firma obligatoria | Qué hace |
|---|---|
| `int leerEnteroPositivoPorTeclado()` | repite hasta leer un entero `> 0` |
| `double[] cargarDatosAleatorios(int tamano, double minimo, double maximo)` | |
| `double[] cargarDatosManualmente(int tamano)` | |
| `void visualizarDatos(double[] datos)` | |
| `double calcularMedia(double[] datos)` | |
| `double calcularVarianza(double[] datos, double media)` | `Σ(x-media)²/n` |
| `double calcularDesviacionEstandar(double[] datos, double media)` | `√varianza` |
| `double[] calcularModa(double[] datos)` | **todas** las modas, array del tamaño justo; `null` si todo aparece una vez |
| `double calcularMinimo / calcularMaximo(double[] datos)` | |

```java
// aleatorio con una cifra decimal en [min, max]
double x = Math.round((min + Math.random() * (max - min)) * 10) / 10.0;
```
Moda: contar apariciones de cada valor, quedarse con la frecuencia máxima; si es 1 → `null`; si no, contar cuántos valores distintos la alcanzan, crear el array de ese tamaño y rellenarlo sin repetir.

## Matrices (mejorada)
Cada operación pide tamaño y rellena con enteros aleatorios `1..10`.

| Firma | Nota |
|---|---|
| `int[][] productoPorEscalar(int[][] m, int escalar)` | |
| `int[][] sumaMatrices(int[][] a, int[][] b)` | mismas dimensiones |
| `int[][] multiplicacionMatrices(int[][] a, int[][] b)` | `a[0].length == b.length` |
| `int[] sumaFilas(int[][] m)` | vector de tamaño `m.length` |
| `int[] sumaColumnas(int[][] m)` | vector de tamaño `m[0].length` |
| `int[][] extraerDiagonalesMatriz(int[][] m)` | matriz `2×n`: fila 0 `m[i][i]`, fila 1 `m[i][n-1-i]`; solo cuadradas |
| `void imprimirMatriz(String titulo, int[] v)` / `(String titulo, int[][] m)` | **sobrecarga** |

## TablaDecision (nueva)
Filas = cursos de acción, columnas = estados de la naturaleza. `double[][] tabla` + `String[] cursosAccion` + `String[] estadosNaturaleza`.

| Método | Criterio para cada fila | Se elige |
|---|---|---|
| Laplace | media de la fila (probabilidades iguales) | la mayor |
| Pesimista (Wald) | mínimo de la fila | el mayor de los mínimos (maximin) |
| Optimista | máximo de la fila | el mayor de los máximos (maximax) |
| Hurwicz | `α·max + (1-α)·min`, con `0 ≤ α ≤ 1` | el mayor |

Ejemplo de la práctica (A: 10 8 6, B: 8 7 9, C: 7 9 12): Laplace → C (9,33); Wald → B (7); optimista → C (12); Hurwicz α=0,6 → C (10).
Ojo con el `Locale`: con `es_ES`, `nextDouble()` espera coma decimal (`0,6`).

## PixelArt (mejorada)
| Firma | Qué hace |
|---|---|
| `int[][] rellenarEmoji()` | devuelve la matriz de colores |
| `void mostrarEmoji(int[][] m)` | pinta con ANSI |
| `int[][] rotarIzquierda(int[][] m)` | **nueva** matriz `cols×filas`: `r[cols-1-j][i] = m[i][j]` |
| `int[][] rotarDerecha(int[][] m)` | **nueva** matriz `cols×filas`: `r[j][filas-1-i] = m[i][j]` |
| `void abrillantar(int[][] m)` | **modifica** `m`: 40-47 → 100-107 (`+60`) |
| `void oscurecer(int[][] m)` | **modifica** `m`: 100-107 → 40-47 (`-60`) |

Las rotaciones devuelven una matriz nueva; abrillantar y oscurecer son `void` porque cambian el array recibido (se pasa la referencia).

## Paso a Python
- `def calcular_media(datos):` sin tipos ni `static`; bloques por indentación.
- Matriz = lista de listas, **cada fila creada por separado**: `for i in range(filas): m.append([0] * cols)` (no `[[0]*cols]*filas`, que comparte la fila).
- Color ANSI sin salto: `print(..., end="")`, y `print()` al final de la fila.

## Ejercicios extra (Liang)
Capítulo 6: 6.2 Sum the digits, 6.3 Palindrome integer, 6.5 Sort three numbers, 6.18 Check password. Para TablaDecision, 8.10 Largest row and column y 8.13 Locate the smallest element. Rehaz 7.11 (Statistics) partido en métodos. Lista completa por sesión en la [selección de ejercicios del libro](../../../Notes/Seleccion_Ejercicios_Libro_Java.md).
