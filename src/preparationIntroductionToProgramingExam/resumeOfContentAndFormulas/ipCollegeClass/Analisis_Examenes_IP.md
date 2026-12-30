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
| **Excepciones**: `throw`, `try/catch`, **excepción propia** | 2/6 (las 2 de 25/26; en 26/27 están en la S09 y la S10) |
| Herencia (`CartaEspañola extends Carta`, `BarajaEspañola extends Baraja`) | 2/6 |
| Clase `final` con constantes `static final String[]` (FuenteDeDatos, PALOS_VALIDOS) | 3/6 |

### El patrón más importante
**El ejercicio 2 del examen es casi igual que la práctica de la sesión 10 de ese curso:**
- Curso 24/25: la sesión 10 fue `Baraja`, `Carta`, `CartaEspañola`, `CartaFrancesa`, `BarajasApp` → **examen de barajas**.
- Curso 25/26: la sesión 10 fue `Cancion`, `ListaDeReproduccion`, `FuenteDeDatos`, `MultimediaParser`, `ParseException` → **examen de canciones/álbumes**.

Igual con el ejercicio 1, que sale de las sesiones 04-06 (`MezclaLineal`, `Matrices`, `Estadistica`).
**La [Sesión 10](practicas/Sesion10.md) de IP2027 ya está publicada: es la práctica que hay que dominar.** Agenda de citas médicas con array incompleto, herencia y `CitaParser`.

## 4. Predicción para la convocatoria 26/27
Actualizada el 30/12/2026 con el curso completo: [Sesión 10](practicas/Sesion10.md), [Tema 6](teoria/Tema06.md), el ejemplo de array incompleto del 17 de diciembre, las chuletas y las normas del examen.
Las fechas anteriores fueron el 15 o 16 de enero (ordinario) y el 2 o 3 de febrero (extraordinario). La oficial de este curso confírmala en la web de la UAL.

### Resumen

| | Apuesta principal | Confianza | En qué se basa |
|---|---|---|---|
| Ejercicio 2, tema | **citas médicas y agenda** | alta | el tema de la S10 fue el del examen en los 2 cursos de los que hay S10, en las 4 convocatorias |
| Ejercicio 2, contenido | clase con `equals` y `Comparable` doble, `Agenda` con array y contador, ordenar a mano, `CitaParser` + `ParseException` | alta | todo ha caído ya y todo está en la S10 |
| Ejercicio 2, herencia | aparece `CitaPresencial` / `CitaTelemedicina` | media | cayó en 24/25 y no en 25/26, aunque su S10 también la tenía |
| Ejercicio 1 | menú + lectura validada + un algoritmo de array o matriz | muy alta | 6 de 6 |
| Ejercicio 1, algoritmo | sin favorito claro: ver la lista de candidatos | baja | hay muchos posibles y casi nunca se repiten |
| Python | no en el ejercicio 2 | alta | los profesores lo dicen por escrito |

Son pronósticos con 6 exámenes, no certezas. Sirven para ordenar el estudio, no para dejar temas fuera.

### Cómo convierten la Sesión 10 en examen

| | Sesión 10 | Ordinario | Extraordinario |
|---|---|---|---|
| **24/25** | `Carta` abstracta, `CartaEspañola`, `CartaFrancesa`, `Baraja`; barajar, ordenar y repartir | la parte **española**, y un método nuevo: `cortarBaraja` | la parte **francesa**: `barajar` y `ordenar` tal cual, y `compareTo` con el **criterio al revés** (número y luego palo) |
| **25/26** | `ElementoMultimedia` abstracta, `Cancion`, `Podcast`, `ListaDeReproduccion`, parser y `ParseException` | solo canciones, **sin herencia**; `compareTo` por duración y título (en la S10 era solo título); parser de una sola clase | **tema vecino**: álbumes que contienen canciones, con una línea anidada para el parser |
| **26/27** | `CitaMedica` abstracta, `CitaPresencial`, `CitaTelemedicina`, `Agenda` con array incompleto, `CitaParser` | ? | ? |

Lo que se repite:
1. **Recortan**: quitan el menú de la App, los setters y parte de la jerarquía. En papel no cabe la práctica entera.
2. **Cambian el criterio de `compareTo`** en 3 de 4 convocatorias. No memorices «fecha e identificador»: practica cualquier criterio doble, también descendente.
3. **Cambian el formato de la línea** del parser, o el número de campos.
4. **Añaden o adaptan un método** que no está en la práctica (`cortarBaraja`, la ficha del álbum).
5. En 25/26 la reproducción aleatoria de la S10 no cayó en el ejercicio 2, pero el **ejercicio 1 fue Fisher-Yates**: lo que la S10 tenga de algoritmo puede salir en el ejercicio 1.

### Ejercicio 2: qué preparar

**Imprescindible** (saberlo escribir en papel sin mirar):
1. `CitaMedica` con constructor que valida (`IllegalArgumentException`), `toString` con `dd/MM/yyyy HH:mm` y `equals`.
2. `implements Comparable` con criterio doble. Variantes: fecha y profesional; duración descendente y fecha; especialidad y fecha.
3. `Agenda` con `CitaMedica[]` y `contador`: `agregarCita` (llena, repetida) y **`eliminarCita` compactando**, que es lo nuevo de este curso.
4. `ordenarPorFecha` con inserción o burbuja, hasta `contador`.
5. `ParseException extends Exception` y `CitaParser.parse` con `split(";", -1)`, `LocalDateTime.parse` e `Integer.parseInt`.
6. App que recorre `FuenteDeDatos` con el `try-catch` **dentro** del bucle.

**Muy recomendable**: clase abstracta y dos subclases con `super(...)`, `generarRecordatorio()` polimórfico, parser que elige el subtipo e identificador autoincremental `static`.

**Métodos nuevos que podrían pedir sobre la agenda** (el equivalente a `cortarBaraja`):

| Método | Idea |
|---|---|
| citas entre dos fechas, ambas incluidas | `!f.isBefore(desde) && !f.isAfter(hasta)` (S08) |
| duración total en `HH:mm` | `total / 60`, `total % 60`, `%02d` (S10) |
| contar o listar por especialidad o profesional | un recorrido con `equals` |
| insertar manteniendo el orden | buscar la posición y desplazar a la **derecha** |
| ¿se solapan dos citas? | empieza A antes de que acabe B, y B antes de que acabe A: `fechaHora.plusMinutes(duracion)` |
| agenda por días | tema vecino con composición, como los álbumes de 25/26 |

### Ejercicio 1: candidatos
Ya han caído: mezcla lineal, traspuesta y triangular, rotar 90°, media por fila y 2 mejores por columna, Fisher-Yates, diagonales y fila de suma mayor.

| Candidato | Por qué | Dónde |
|---|---|---|
| **Array incompleto de enteros**: añadir, buscar y eliminar compactando | es la novedad del curso: da título a la S10 y se vio en clase el 17 de diciembre | [Sesión 10](practicas/Sesion10.md) |
| **Estadística y moda** | en prácticas todos los años y nunca ha caído | [Sesiones 04](practicas/Sesion04.md) y [06](practicas/Sesion06.md) |
| **Ordenar un `int[]` y búsqueda binaria** | Tema 6 y S09; en el ejercicio 1 no ha caído nunca | [Sesión 09](practicas/Sesion09.md) |
| **Producto de matrices y simétrica** | las dos están resueltas en las diapositivas del Tema 6 | [Tema 6](teoria/Tema06.md) |
| **Columna de suma mayor**, máximo y su posición | la pareja natural de la fila de suma mayor de 25/26 | [Sesión 05](practicas/Sesion05.md) |
| **Tabla de decisión** | práctica completa que nunca ha caído, pero larga para 5 puntos | [Sesión 06](practicas/Sesion06.md) |

Ordinario o extraordinario no decide mucho: los extraordinarios fueron de matriz las 3 veces, y los ordinarios de array 1D 2 de 3. Prepara los dos.

### Python: ya no es una incógnita
- **Ejercicio 2: no.** El guion de la Sesión 08 (apartado 6.1) dice que «a partir de esta sesión no continuaremos con el modelado de clases y objetos en Python», y la chuleta oficial marca la POO de Python como «Solo como referencia. La POO no se ha trabajado en Python».
- **Ejercicio 1: poco probable, no descartado.** Las prácticas 01 a 07 sí son bilingües y la chuleta repartida tiene una cara de cada lenguaje, pero ningún examen publicado lo trae y las sesiones 08 a 10 son solo Java.
- Qué hacer: dedica el tiempo a Java. De los simulacros en Python ([3](../../practiceExams/Simulacro_03_Python_Ordinario.md), [4](../../practiceExams/Simulacro_04_Python_Extraordinario.md) y [5](../../practiceExams/Simulacro_05_Python_TablaDecision.md)) haz solo el **ejercicio 1**, o hazlo en Java.
- Una pregunta al profesor lo aclara del todo.

### Lo teórico
La presentación habla de «teoría + ejercicios de programación», pero los 6 exámenes son solo de programar. Por si añaden alguna pregunta corta, repasa: sobrecarga y sobrescritura, `==` y `equals`, excepciones comprobadas y no comprobadas, clase abstracta e interfaz, estabilidad y coste de los algoritmos de ordenación, y baja lógica o física.

### Orden de estudio hasta el examen
1. **Terminar las prácticas 08, 09 y 10.** Son entrega obligatoria y, a la vez, el ejercicio 2.
2. [Simulacro 6](../../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md) en papel, 2 horas. Repite los apartados que falles.
3. Los exámenes reales de 25/26 y 24/25, que son los que más se parecen.
4. [Simulacro 7](../../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md), con herencia y matrices.
5. Los candidatos del ejercicio 1, uno al día, sin mirar: 20 minutos cada uno.
6. Los dos últimos días, solo repasar errores y escribir de memoria `equals`, `compareTo`, `eliminarCita` y `parse`.

## 5. Reglas del examen y requisitos para aprobar
Según la presentación de la asignatura y la chuleta de normas:
- Examen **en papel**, 80 % de la nota; hay que sacar **al menos la mitad**. Las prácticas son el 20 %, hay que superarlas y la nota final debe llegar a 5.
- **Tercera entrega** (sesiones 07 a 10): la fecha se anuncia y es un día cercano al examen. Lleva una etiqueta (tag) de GitHub con el código del anuncio y hay que **rellenar un formulario de Google** antes de la hora límite.
- Si superas las prácticas y suspendes el examen, las prácticas se guardan para el extraordinario. Al revés, no: la nota del examen no se guarda.
- Lleva DNI o pasaporte. El móvil, apagado y en la mochila: usarlo es un cero y cuenta convocatoria.
- Si decides no presentarte, entrega el enunciado y los folios en los **primeros 15 minutos**.
- El examen corregido se publica en el repositorio de estudiantes.

## 6. ¿Hacen falta más exámenes?
No. Los profesores han publicado un PDF con los resueltos de 2024, 2025 y 2026, y son los mismos 6 analizados aquí. Solo aportaría algo la S10 del curso 23/24, para saber si el patrón ya se cumplía entonces.
