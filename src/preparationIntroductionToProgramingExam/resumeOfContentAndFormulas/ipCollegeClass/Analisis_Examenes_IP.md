# Contenidos del examen: predicción y puntos

Dos ejercicios de **5 puntos** cada uno, en papel y en Java. Solo aparece lo que está en las prácticas de este curso.

**Mi predicción:** el ejercicio 2 será la **agenda de citas médicas** de la Sesión 10, con algún cambio. El ejercicio 1, un **menú con un array o una matriz**; ahí el algoritmo concreto es más difícil de acertar.

Los puntos son orientativos, según los exámenes anteriores.

## Ejercicio 1: arrays y matrices (5 puntos)

| Parte | Puntos | ¿Cae? |
|---|---|---|
| Menú con `do-while` y `switch` | 1 | seguro |
| Leer o generar los datos, validándolos | 1 a 1,5 | seguro |
| Uno o dos algoritmos de la tabla de abajo | 2,5 a 3 | seguro, pero no se sabe cuáles |

| Algoritmo | Probabilidad | Estudiar |
|---|---|---|
| Array con contador: añadir, buscar y eliminar | **alta** | [Sesión 10](practicas/Sesion10.md) |
| Moda, media, varianza y desviación | **alta** | [Sesión 06](practicas/Sesion06.md) |
| Multiplicar matrices | **alta** | [Sesión 05](practicas/Sesion05.md) |
| Ordenar: burbuja, inserción o selección | **alta** | [Sesión 09](practicas/Sesion09.md) |
| Búsqueda binaria | media | [Sesión 09](practicas/Sesion09.md) |
| Suma de columnas y columna mayor | media | [Sesión 06](practicas/Sesion06.md) |
| Tabla de decisión | media | [Sesión 06](practicas/Sesion06.md) |
| Invertir, mayor y menor | media | [Sesión 04](practicas/Sesion04.md) |
| Rotar 90° a la izquierda | media | [Sesión 06](practicas/Sesion06.md) |
| Mezcla lineal, diagonales, suma de filas, rotar a la derecha | baja: ya cayeron | [Sesiones 04](practicas/Sesion04.md) y [06](practicas/Sesion06.md) |

## Ejercicio 2: agenda de citas médicas (5 puntos)

| Parte | Puntos | Probabilidad | Estudiar |
|---|---|---|---|
| `CitaMedica`: constructor, `toString` y `equals` | 1 a 1,5 | **muy alta** | [Clase modelo](contenidosPOOExamen/01_Clase_toString_equals.md) |
| `compareTo` con dos criterios | 1 a 1,5 | **muy alta** | [Comparable](contenidosPOOExamen/02_Comparable_compareTo.md) |
| `Agenda`: agregar, eliminar y ordenar citas | 2,5 junto con las dos siguientes | **muy alta** | [Contenedores](contenidosPOOExamen/05_Herencia_Composicion_Contenedores.md) y [algoritmos](contenidosPOOExamen/06_Algoritmos_Arrays_Objetos.md) |
| `CitaParser` y `ParseException` | (incluido arriba) | **alta** | [Parsear](contenidosPOOExamen/03_Parseo_split.md) y [excepciones](contenidosPOOExamen/04_Excepciones.md) |
| App que carga los datos con `try-catch` | (incluido arriba) | **alta** | [Sesión 10](practicas/Sesion10.md) |
| `CitaPresencial` y `CitaTelemedicina` | 1 a 1,5, si cae | media | [Herencia](contenidosPOOExamen/05_Herencia_Composicion_Contenedores.md) |

**Lo que suelen cambiar:** el orden de `compareTo`, cuándo son iguales dos objetos y el formato de la línea de texto. Léelo bien en el enunciado.

## Qué estudiar primero

| Orden | Qué | Cubre |
|---|---|---|
| 1 | [Sesión 10](practicas/Sesion10.md) entera, en papel | casi todo el ejercicio 2, y el array con contador del 1 |
| 2 | Menú y lectura validada, de memoria ([Sesión 03](practicas/Sesion03.md)) | 2 a 2,5 puntos seguros |
| 3 | Los 4 algoritmos de probabilidad alta | lo más probable del resto del ejercicio 1 |
| 4 | [Simulacro 6](../../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md), en 2 horas | un examen completo |
| 5 | Herencia y los algoritmos de probabilidad media | lo que falta |
| 6 | [Simulacro 7](../../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md) | matrices y herencia |
