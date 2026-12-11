# Análisis de los exámenes de IP (UAL), cursos 23/24 a 25/26

Exámenes analizados: 6 distintos, todos en `../../practiceExams/`.
Los PDF de `IP/EXAMENES` están repetidos (2023-ORD = 23/24 ord, 2024-EXTRA = 23/24 extra,
2025-ORD = 25/26 ord); se han usado las versiones oficiales de los repositorios del curso.

## 1. Estructura fija
- **Ejercicio 1 (5 puntos): arrays o matrices** dentro de un programa con **menú `do-while` + `switch`**.
- **Ejercicio 2 (5 puntos): POO** a partir de un **diagrama de clases** (a veces solo se describe en el texto).
- Siempre se programa a mano, en papel, sin `Arrays.sort` ni colecciones.

## 2. Tabla de exámenes

| Convocatoria | Ej. 1 (arrays) | Reparto | Ej. 2 (POO) | Reparto |
|---|---|---|---|---|
| Ord. 23/24 (16-ene-24) | `OrdenarApp`: leer 2 arrays **validando que estén ordenados** + **mezcla lineal** | 1 + 1,5 + 2,5 | Elecciones: `Provincia` (`toString`, `equals`), `Votacion` (`compareTo`), **parsear con `split`**, reparto mayoritario + **D'Hondt** usando `ordenacionInsercion(Comparable[])` | 1+1+1+1+2 |
| Extra. 23/24 (02-feb-24) | `MatricesApp` cuadrada: generar **aleatoria [-10,10]**, mostrar con `[ ]`, **traspuesta**, **triangular inferior** | 1×5 | Mesas electorales: `Ciudadano` (`compareTo` por apellido1, apellido2, nombre; `LocalDate`, `getEdad`), **parsear con separadores `# : ; ,`**, **sorteo aleatorio sin repetidos** | 1,5+1,5+2 |
| Ord. 24/25 (15-ene-25) | `MatrizApp` filas×columnas: leer **validando [0,10]**, contar pares/impares, **rotar 90° a la derecha** | 1+1+1+2 | Baraja: `Carta` (`toString`, `equals`), `CartaEspañola.compareTo` (palo y número), `BarajaEspañola` completa, **`cortarBaraja()`** (índice aleatorio, intercambiar bloques) | 1+1+1+2 |
| Extra. 24/25 (03-feb-25) | `NotasApp` `double[][]`: notas aleatorias con `printf`, **media por fila**, **las 2 mejores notas por columna** | 1+1+1+2 | Baraja francesa: `obtenerIndicePalo`, `compareTo` (número y palo), `BarajaFrancesa.crearBaraja` (52 cartas), **`barajar()` (Fisher-Yates)**, **`ordenar()` por inserción** | 1+1+1,5+1,5 |
| Ord. 25/26 (15-ene-26) | `AleatorizarApp`: leer array **validando [1,100]** + **Fisher-Yates** | 1 + 1,5 + 2,5 | Canciones: `Cancion` (constructor, `toString`, `equals`), **`Comparable`** (duración y título), `ListaDeReproduccion.agregarCancion` + **ordenar (inserción/burbuja)**, `CancionParser.parse` con **`ParseException`**, App con `try/catch` | 1+1,5+2,5 |
| Extra. 25/26 (03-feb-26) | `MatricesApp` N×N aleatoria [-10,10]: **diagonales principal y secundaria**, **fila de suma mayor** | 1+1+1+2 | Álbumes: `Album` (composición con `Cancion[]`, `toString` tipo ficha, `equals`), `Comparable` (año y título), **excepción propia `MiParseadoException extends Exception`**, `AlbumParser.parse` de formato anidado `ALBUM;…;CANCION;…` | 1,5+1+2,5 |

## 3. Patrones detectados

### Ejercicio 1 (arrays/matrices)
1. **Menú siempre (1 punto)**: `do { … switch … } while (opcion != SALIR)` con el control "primero ejecuta la opción 1".
2. **Lectura con validación (1-1,5 p)**: rango (`[0,10]`, `[1,100]`), tamaño positivo, orden ascendente.
   Patrón: `do { leer } while (fuera de rango)` o `i--` al detectar un error.
3. **Algoritmo "estrella" (2-2,5 p)**: se alterna entre:
   - Array 1D: **mezcla lineal**, **Fisher-Yates**. Candidatos próximos: búsqueda binaria, eliminar duplicados, invertir, rotar k posiciones, moda.
   - Matriz: **traspuesta, triangular, rotar 90°, diagonales, suma de filas/columnas, 2 mejores por columna**. Candidatos: simétrica, matriz identidad, producto de matrices, máximo y su posición, rotar a la izquierda, espiral.
4. **Ordinario ⇒ suele ser array 1D; extraordinario ⇒ matriz.** Excepción: el ordinario 24/25 fue de matriz.
5. Aleatorios: `(int)(Math.random()*21) - 10` para `[-10,10]`; reales `Math.random()*10`.
6. `printf("%4d")`, `printf("%.2f")` para mostrar.

### Ejercicio 2 (POO)
Lo que **cae siempre**:
| Elemento | Veces (de 6) |
|---|---|
| Clase "modelo" con constructor + `toString()` | 6/6 |
| `equals(Object)` sobrescrito | 4/6 |
| `compareTo` / `implements Comparable` con **criterio doble** (A y, si empata, B) | 6/6 |
| **Parsear un `String` con `split`** y construir objetos (`Integer.parseInt`, `LocalDate.parse`) | 4/6 |
| Clase contenedora con **array de objetos + contador** (`agregar`, `mostrar`) | 5/6 |
| **Algoritmo sobre el array de objetos**: inserción, barajar (Fisher-Yates), cortar, sorteo aleatorio sin repetidos, D'Hondt | 6/6 |
| **Excepciones**: `throw`, `try/catch`, **excepción propia** | 2/6 (las 2 de 25/26, tendencia al alza) |
| Herencia (`CartaEspañola extends Carta`, `BarajaEspañola extends Baraja`) | 2/6 |
| Clase `final` con constantes `static final String[]` (FuenteDeDatos, PALOS_VALIDOS) | 3/6 |

### El patrón más importante
**El ejercicio 2 del examen es casi igual que la práctica de la sesión 10 de ese curso:**
- Curso 24/25: la sesión 10 fue `Baraja`, `Carta`, `CartaEspañola`, `CartaFrancesa`, `BarajasApp` → **examen de barajas**.
- Curso 25/26: la sesión 10 fue `Cancion`, `ListaDeReproduccion`, `FuenteDeDatos`, `MultimediaParser`, `ParseException` → **examen de canciones/álbumes**.

Igual con el ejercicio 1, que sale de las sesiones 04-06 (`MezclaLineal`, `Matrices`, `Estadistica`).
**Cuando la sesión 10 de IP2027 esté publicada, esa es la práctica que hay que dominar.**

## 4. Predicción para la convocatoria 26/27
Actualizada el 11/12/2026, con IP2027 hasta la [Sesión 09](practicas/Sesion09.md) y el [Tema 6](teoria/Tema06.md). La Sesión 10 aún no está publicada.
Fechas probables, por los años anteriores: ordinario hacia el 15 de enero de 2027 y extraordinario a principios de febrero.

### Ejercicio 2: el tema lo marcan las prácticas de POO del curso

| Curso | Prácticas de POO | Ejercicio 2 del examen |
|---|---|---|
| 24/25 | S10: `Baraja`, `Carta`, `CartaEspañola`, `CartaFrancesa` | barajas (ordinario y extraordinario) |
| 25/26 | S08: playlist con `Cancion`; S10: `Cancion`, `MultimediaParser`, `ParseException` | canciones y álbumes |
| 26/27 | S08 y S09: `CitaMedica`, `Agenda`, `CitaPresencial`, `CitaTelemedicina` | ¿citas médicas? (depende de la S10) |

Lo que cae pase lo que pase con la S10, porque ha caído siempre o casi siempre:
1. Clase modelo con constructor, `toString` y `equals`.
2. `Comparable` con criterio doble (A y, si empata, B).
3. Clase contenedora con array de objetos y contador (`agregar`, `buscar`, `mostrar`).
4. Un algoritmo sobre ese array: ordenar (inserción, burbuja o selección, como en la [Sesión 09](practicas/Sesion09.md)), barajar o sortear.
5. Parser con `split` y **excepción propia comprobada** (`extends Exception`), lanzada con `throw` y capturada en la App.

**Escenarios según la Sesión 10 de IP2027** (revisar en cuanto se publique):

| Si la S10... | Entonces el ejercicio 2 probablemente sea... | Qué practicar |
|---|---|---|
| sigue con las citas médicas (p. ej., `CitaParser` y `ParseException`) | citas médicas: `CitaMedica` con `equals` por id, `compareTo` por `fechaHora` e id, `Agenda` con `CitaMedica[]`, ordenar, parsear `"CITA;profesional;especialidad;2027-02-12T10:30"` con `LocalDateTime.parse` | rehacer las citas v1 a v3 y la S09 en papel, más un parser propio |
| cambia de tema (como las barajas en 24/25) | **el tema de la S10**: su modelo, su contenedor y su algoritmo, con nombres o datos cambiados | rehacer la S10 entera en papel, sin mirar, en menos de 1 hora |
| mezcla herencia y parser (como la S10 de 25/26) | clase abstracta con 2 subclases, polimorfismo y parser que crea el subtipo según el prefijo de la línea | `abstract`, `super(...)`, `@Override`, `instanceof` y un `switch` sobre el prefijo |

Lo que **no** hay que dar por hecho: que el tema sea seguro (solo hay dos años de precedente) ni que caiga herencia (2 de 6). Si la S10 introduce algo nuevo (interfaces propias, `static final` con datos de prueba, otro algoritmo como sorteo o reparto), cuenta con que aparezca en el examen.

### Ejercicio 1: algoritmos practicados que aún no han caído
Las sesiones 04 a 06 de IP2027 son iguales que las de los dos cursos anteriores, y de ahí salieron todos los ejercicios 1.
Ya han caído: mezcla lineal, traspuesta y triangular, rotar 90°, media por fila y 2 mejores por columna, Fisher-Yates, diagonales y fila de suma mayor.

Candidatos, de más a menos probable:
1. **Estadística de un array**: media, varianza, desviación típica y **moda** ([Sesiones 04](practicas/Sesion04.md) y [06](practicas/Sesion06.md)).
2. **Multiplicación de matrices**, suma y producto por escalar ([Sesiones 05](practicas/Sesion05.md) y 06, Tema 6).
3. **Suma de columnas** o columna de suma mayor, y **matriz simétrica** (Tema 6).
4. **Tabla de decisión**: Laplace, Wald, optimista y Hurwicz (Sesión 06; nunca ha caído).
5. Arrays 1D: invertir, máximo y mínimo, leer validando el orden ascendente, búsqueda binaria u ordenar un `int[]` (Sesión 09).

Tendencia: ordinario con array 1D, extraordinario con matriz (5 de 6). Apuesta: ordinario con **estadística y moda** o **invertir o buscar**; extraordinario con **multiplicación de matrices**, **simétrica** o **tabla de decisión**.

### Python: la gran incógnita
- Python **es nuevo en IP2027**: ni IP2025 ni IP2026 tenían ningún `.py`, y este curso las prácticas 01 a 07 tienen versión en Python. Por eso ninguno de los 6 exámenes lo trae, y **no sirven para saber si caerá**.
- La presentación lo llama lenguaje «secundario» (Java es el principal) y el examen es «teoría + ejercicios de programación», sin decir el lenguaje.
- Lo más probable: el examen sigue en Java. Si Python aparece, lo esperable es algo pequeño: traducir o leer un algoritmo corto, o un apartado de un ejercicio, no los 5 puntos.
- Preparación barata, por si acaso: escribir en Python, en papel, los algoritmos de las sesiones 03 a 06 (bucles, listas, matrices como listas de listas, funciones con `def`) y una clase sencilla con `__init__` y `__str__`. Mira las versiones `.py` de tus prácticas 01 a 07.
- Para practicar: [Simulacro 3 (ordinario)](../../practiceExams/Simulacro_03_Python_Ordinario.md) y [Simulacro 4 (extraordinario)](../../practiceExams/Simulacro_04_Python_Extraordinario.md) y [Simulacro 5 (tabla de decisión y tema nuevo)](../../practiceExams/Simulacro_05_Python_TablaDecision.md), en Python y con los candidatos más probables de cada ejercicio.
- Pregunta al profesor si el examen tendrá Python: es la forma más fiable de salir de dudas.

## 5. ¿Hacen falta más exámenes?
Con 6 exámenes de 3 cursos el patrón es estable. Serían útiles:
- Exámenes **22/23 o anteriores** (para ver si la herencia o las interfaces propias pesan más).
- Exámenes **parciales o de evaluación continua** de IP2027, si los hay.
- El **enunciado de la sesión 10 de IP2027** en cuanto se publique (es el mejor indicador; con él se elige el escenario de la sección 4).
