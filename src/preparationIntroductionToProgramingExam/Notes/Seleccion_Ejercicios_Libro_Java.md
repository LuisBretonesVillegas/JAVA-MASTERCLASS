# Ejercicios recomendados de *Introduction to Java Programming and Data Structures* (Liang, 11.ª ed. Global)

Libro: Y. Daniel Liang, *Introduction to Java Programming and Data Structures*, 11.ª edición (Global Edition), Pearson.
Los números son los de los **Programming Exercises** al final de cada capítulo (edición *Global*;
algunos números difieren de la edición de EE. UU.). Los asteriscos `*` del libro indican la dificultad.

Prioridad: **Alta** = imprescindible (se parece a algo que ya ha caído) · **Media** = muy recomendable · **Baja** = si sobra tiempo

---

## Ejercicios extra por práctica de IP2027
Para reforzar cada sesión con el libro. ✔ = ya resuelto en `exercisesLiang/`.
Si un número no coincide con tu edición, búscalo por el título.

| Sesión | Qué se practica | Ejercicios de Liang |
|---|---|---|
| [01](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion01.md) | tipos, operadores, `Math` | 2.6 Sum the digits in an integer · 2.14 Health application: BMI · 4.1 Geometry: area of a pentagon |
| [02](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion02.md) | condicionales | 3.1 Algebra: solve quadratic equations · 3.4 Random month · 3.5 Find future dates |
| [03](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion03.md) | bucles, menú | 5.14 Compute the greatest common divisor · 5.18 Display four patterns using loops · rehaz cualquiera de los anteriores dentro de un menú `do-while` |
| [04](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion04.md) | arrays 1D | 7.3 ✔ · 7.9 ✔ · 7.10 ✔ · 7.12 ✔ · 7.15 ✔ · 7.19 ✔ · 7.31 ✔ · 7.11 Statistics: compute deviation (media y desviación, como `Estadistica`) |
| [05](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion05.md) | matrices | 8.1 ✔ · 8.2 Average the major diagonal · 8.5 Add two matrices · 8.6 Multiply two matrices |
| [06](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion06.md) | métodos estáticos | **cap. 6**: 6.2 Sum the digits · 6.3 Palindrome integer · 6.5 Sort three numbers · 6.18 Check password (lo mismo que `Password` de la S07, con métodos) · **8.10** Largest row and column y **8.13** Locate the smallest element (mínimos y máximos por fila, como `TablaDecision`) · 7.11 hecho con métodos (`Estadistica`) |
| [07](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion07.md) | librerías y primeras clases | 9.1 ✔ · 9.2 ✔ · 9.4 ✔ (`Random` con semilla, como `Dado`) · 9.7 ✔ · 10.1 ✔ · 9.6 Stopwatch (`currentTimeMillis`, como `Sistema`) · 10.3 MyInteger (wrappers) · repaso de la sección 4.4 del libro (`String` y `Character`) |
| [08](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion08.md) | `Object`, `Comparable`, composición, herencia | **10.9 The Course class** (array dentro de una clase, como `Agenda`) · **11.2** Person/Student/Employee (jerarquía, como las citas v3) · 11.1 Triangle · **13.1** Triangle abstracta · **13.5 / 13.6** Comparable (como `CitaMedica.compareTo`) |
| [09](../resumeOfContentAndFormulas/ipCollegeClass/practicas/Sesion09.md) | excepciones, ordenación (inserción, burbuja, selección) y búsqueda (lineal y binaria), también con `Comparable[]` | **12.1** NumberFormatException y **12.3** InputMismatchException (como `ValidacionEntrada` y la validación del menú de `BusquedaApp`) · **12.5** excepción propia (como `ElementoNoEncontradoException`) · 7.20 ✔ burbuja · **23.1** Generic bubble sort (= `ordenacionBurbuja(Comparable[])`) · 7.19 ✔ Sorted? (requisito de la binaria) · lee las secciones **7.10** (búsqueda lineal y binaria) y **7.11** (selección) y programa la binaria iterativa con `int[]` y con `Comparable[]` |
| 10 | herencia, clase abstracta, polimorfismo y parser con excepción propia | **13.1** Triangle abstracta (como `ElementoMultimedia`) · **11.1** y **11.2** (subclases con `super(...)` y `toString` sobrescrito, como `Cancion` y `Podcast`) · 11.3 Subclasses of Account · **13.5 / 13.6** `compareTo` en la clase base y en las subclases · **12.8 / 12.9** excepción propia en un parser (= `MultimediaParser` con `ParseException`) · 11.4 Maximum element hecho con un array de `ElementoMultimedia` (polimorfismo) |

---

## Bloque A: ejercicio 1 del examen (arrays y matrices)

### Capítulo 7: Single-Dimensional Arrays
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| 7.3 | Count occurrence of numbers | array de contadores (moda, cifrado César) | Alta |
| 7.9 / 7.10 | Find the (index of the) largest element | máximo y su posición | Alta |
| 7.12 | Reverse an array | invertir **en el mismo array** | Alta |
| 7.15 | Eliminate duplicates | candidato fuerte para el ej. 1 | Alta |
| **7.19** | Sorted? | **validar que un array está ordenado** (ord. 23/24) | Alta |
| 7.20 | Descending Bubble Sort | burbuja a mano | Alta |
| **7.31** | Merge two sorted lists | **mezcla lineal** (ord. 23/24) | Alta |
| **§7.5** | Random shuffling (Fisher-Yates) | **aleatorizar un array** (ord. 25/26, 2,5 puntos); no tiene número de ejercicio: está en la sección *Processing Arrays* | Alta |
| 7.13 | Random number selector | aleatorio excluyendo valores (sorteo sin repetidos) | Media |
| 7.17 | Sort students | ordenar dos arrays en paralelo (preparación para arrays de objetos) | Media |
| 7.21 | Normalizing integers | recorrer con fórmula | Media |
| 7.32 | Partition of a list | intercambios en un array | Media |
| 7.6 | The Sieve of Eratosthenes | array de booleanos | Baja |
| 7.23 | Game: locker puzzle | bucles + array de booleanos | Baja |

Lee también la **sección 7.10 (Searching Arrays)**, con búsqueda lineal y binaria, y la **7.11 (Sorting Arrays)**, con selección. Son el tema 06 (*Ordenación y búsqueda*) y la sesión 09.

### Capítulo 8: Multidimensional Arrays
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| **8.1** | Sum elements row by row | **suma por filas o columnas** (extra. 25/26) | Alta |
| **8.2** | Average the major diagonal | **diagonales** (extra. 25/26) | Alta |
| 8.5 | Algebra: add two matrices | suma de matrices | Alta |
| 8.6 | Algebra: multiply two matrices | producto (sesión 05) | Alta |
| **8.10** | Largest row and column | **fila o columna máxima** con matriz aleatoria | Alta |
| 8.13 | Locate the smallest element | posición `[i][j]` del mínimo | Alta |
| 8.3 | Sort students on grades | notas en una matriz (extra. 24/25) | Media |
| 8.14 | Explore matrix | filas, columnas y diagonales con todos los valores iguales | Media |
| 8.16 | Sort two-dimensional array | ordenar filas por su primer elemento | Media |
| 8.26 / 8.27 | Row sorting / Column sorting | ordenar dentro de una matriz | Media |
| 8.28 / 8.29 | (Strictly) identical arrays | comparar matrices | Media |
| 8.35 | Largest block | reto: submatriz máxima | Baja |
| 8.9 | Game: tic-tac-toe | diagonales + menú | Baja |

**Extras que no vienen en el libro pero conviene programar:** traspuesta, triangular inferior/superior,
rotar 90° (derecha e izquierda), matriz simétrica, recorrido en espiral.

---

## Bloque B: ejercicio 2 del examen (POO)

### Capítulo 9: Objects and Classes
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| 9.1 | The Rectangle class | clase completa con constructor y getters | Alta |
| 9.2 | The Stock class | atributos y métodos de cálculo | Media |
| 9.7 | The Account class | `LocalDate`/`Date`, validaciones | Media |
| 9.4 | Use the Random class | `Random` con semilla | Baja |

### Capítulo 10: Object-Oriented Thinking
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| **10.9** | The Course class | **clase contenedora array + contador** (`addStudent`, `dropStudent`) | Alta |
| 10.1 | The Time class | varios constructores, `toString` | Media |
| 10.3 | The MyInteger class | métodos `static` y de instancia, `equals` | Media |
| 10.4 | The MyPoint class | distancia entre objetos | Media |
| 10.13 | MyRectangle2D class | métodos que reciben otro objeto (`contains`, `overlaps`) | Baja |
| 10.26 | New string split method | **entender `split` por dentro** | Media |

Lee también las **secciones 10.10-10.11**: `String`, `StringBuilder`, `split` y expresiones regulares.

### Capítulo 11: Inheritance and Polymorphism
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| **11.1** | The Triangle class | `extends GeometricObject`, `toString` | Alta |
| **11.2** | Person, Student, Employee, Faculty, Staff | jerarquía y `toString` sobrescrito | Alta |
| 11.3 | Subclasses of Account | `super(...)` y métodos sobrescritos | Media |
| 11.4 | Maximum element in ArrayList | (hazlo con un array de objetos en vez de `ArrayList`) | Media |

Lee la sección **"The Object's equals Method"** (cap. 11, justo después de 11.10 *Casting Objects*): la plantilla que piden en el examen.

### Capítulo 12: Exception Handling
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| **12.1** | NumberFormatException | `try/catch` con `Integer.parseInt` | Alta |
| 12.3 | InputMismatchException | validar lectura con `Scanner` | Alta |
| 12.2 | ArrayIndexOutOfBoundsException | capturar índices fuera de rango | Media |
| **12.5** | IllegalTriangleException | **excepción propia** lanzada en el constructor | Alta |
| 12.4 | IllegalArgumentException | `throw` en un setter | Media |
| **12.8 / 12.9** | HexFormatException / BinaryFormatException | **excepción propia en un "parser"** (= `MiParseadoException`) | Alta |
| 12.7 / 12.10 | Checked Exception / Fraction | excepción *checked* + clase `Fraccion` (vista en el tema 06) | Media |

### Capítulo 13: Abstract Classes and Interfaces
| Ej. | Título | Por qué | Prioridad |
|---|---|---|---|
| **13.5** | Enable GeometricObject comparable | **`implements Comparable` + `compareTo`** | Alta |
| **13.6** | The ComparableCircle class | `compareTo` en una subclase | Alta |
| Enable Circle / Rectangle comparable | (mismo bloque de ejercicios) | `compareTo` + `equals` coherentes | Alta |
| 13.1 | Triangle class (abstract) | clase abstracta | Media |
| 13.7 | The Colorable interface | interfaz propia | Media |
| 13.17 | Math: The Complex class | clase `Complejo` (tema 06) | Media |
| 13.22 | The ComparableSquare class | `Comparable` | Baja |
| Octagon / Sum the areas | (mismo bloque) | `Comparable` + `Cloneable` + polimorfismo | Baja |

### Capítulo 23: Sorting (solo la teoría)
- **23.2 Insertion Sort** y **23.3 Bubble Sort**: son los dos algoritmos que se piden en el examen (ord. 25/26: ordenar `Cancion[]` con `compareTo` por inserción o burbuja). La sesión 09 añade **selección** (sección 7.11).
- Ejercicio **23.1 (Generic bubble sort)**: burbuja con `Comparable[]`. (Alta) Hazlo también con inserción y selección: son los `ordenacionX(Comparable[])` de la sesión 09.

---

## Plan mínimo si vas con poco tiempo (≈ 20 ejercicios)
`7.12, 7.15, 7.19, 7.31, Fisher-Yates (§7.5), 8.1, 8.2, 8.10, 8.13, 9.1, 10.9, 11.1, 11.2, 12.1, 12.5, 12.8, 13.1, 13.5, 13.6, 23.1`
(13.1 y la binaria con `Comparable[]` entran por las sesiones 09 y 10)
y además los 6 exámenes de `practiceExams` **cronometrados (2 h)**.

## Cómo practicarlos para que se parezcan al examen
1. Mete los ejercicios de los capítulos 7-8 dentro de un **menú `do-while` + `switch`** con la opción "primero lee los datos".
2. En los de los capítulos 9-13, añade siempre `toString`, `equals` y `compareTo` con **criterio doble**, aunque el ejercicio no lo pida.
3. Para cada clase, crea un `FuenteDeDatos` con `String[]` tipo `"TIPO;campo1;campo2"` y un **parser con excepción propia**.
4. No uses `ArrayList` ni `Arrays.sort`: usa **array + contador** y la **inserción programada a mano**.
