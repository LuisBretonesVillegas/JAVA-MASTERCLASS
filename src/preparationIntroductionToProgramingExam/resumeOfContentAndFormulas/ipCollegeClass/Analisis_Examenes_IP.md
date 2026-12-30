# Qué entra en el examen de IP 26/27

Actualizado el 30/12/2026 con el curso completo: las 10 sesiones de prácticas, los 6 temas, las chuletas y las normas del examen.

**Regla de esta página:** solo aparece lo que está en las **prácticas de este curso**. Es una predicción a partir de 6 exámenes, no una certeza: úsala para decidir por dónde empezar.

## 1. Cómo será

| | Puntos | Qué es | Confianza |
|---|---|---|---|
| **Ejercicio 1** | 5 | programa con menú sobre un **array o una matriz** | muy alta (6 de 6 exámenes) |
| **Ejercicio 2** | 5 | **POO** a partir de un diagrama de clases: **citas médicas y agenda** | alta (el tema de la Sesión 10 cayó en las 4 últimas convocatorias) |

En papel, en Java, sin `Arrays.sort` ni colecciones. Antes, el ordinario fue el 15 o 16 de enero y el extraordinario el 2 o 3 de febrero; la fecha de este año, confírmala en la web de la UAL.

## 2. Ejercicio 1: arrays y matrices

### Lo que cae siempre (unos 2,5 puntos)
1. **Menú** (1 punto): `do { switch } while (opcion != SALIR)`, con el aviso «primero ejecuta la opción 1». [Sesión 03](practicas/Sesion03.md).
2. **Lectura o generación con validación** (1 a 1,5 puntos): tamaño positivo, valores en un rango u orden ascendente. `do { leer } while (fuera de rango)`, o `i--` para repetir la posición.
3. Aleatorios: `(int) (Math.random() * 21) - 10` para `[-10, 10]`. Mostrar con `printf("%5d")` o `printf("%.2f")`.

### Candidatos estrella (2 a 2,5 puntos)
En prácticas este año y **todavía no han caído** en un ejercicio 1:

| Candidato | Dónde | Por qué |
|---|---|---|
| **Array incompleto**: añadir, buscar y eliminar compactando | [Sesión 10](practicas/Sesion10.md) | la novedad del curso; con enteros sale un ejercicio 1 completo |
| **Moda y estadística**: media, varianza, desviación | [Sesiones 04](practicas/Sesion04.md) y [06](practicas/Sesion06.md) | dos sesiones dedicadas a ello |
| **Ordenar a mano**: burbuja, inserción o selección | [Sesión 09](practicas/Sesion09.md) | solo ha caído con objetos |
| **Búsqueda binaria** | [Sesión 09](practicas/Sesion09.md) | encaja con «leer validando el orden» |
| **Multiplicar matrices**, sumarlas o por un escalar | [Sesiones 05](practicas/Sesion05.md) y [06](practicas/Sesion06.md) | dos sesiones dedicadas a ello |
| **Suma de columnas** y columna mayor | [Sesión 06](practicas/Sesion06.md) | la de filas cayó en febrero de 2026 |
| **Tabla de decisión**: Laplace, Wald, optimista, Hurwicz | [Sesión 06](practicas/Sesion06.md) | mínimos, máximos y medias por fila |
| **Invertir** un array, mayor y menor | [Sesión 04](practicas/Sesion04.md) | cortos: más probable como apartado de 1 punto |
| **Rotar 90° a la izquierda** | [Sesión 06](practicas/Sesion06.md) | a la derecha cayó en enero de 2025 |

### También en prácticas, pero ya han caído
Menos probables, aunque entran: **mezcla lineal** (S04), **rotar a la derecha** (S06), **diagonales** y **suma de filas** (S06).

## 3. Ejercicio 2: citas médicas y agenda

### Imprescindible
Lo que tienes que saber escribir en papel sin mirar:
1. **`CitaMedica`**: constructor que valida con `IllegalArgumentException`, identificador autoincremental `static`, `toString` con `dd/MM/yyyy HH:mm` y `equals`. [Sesión 08](practicas/Sesion08.md) y [09](practicas/Sesion09.md).
2. **`Comparable` con criterio doble**: fecha e identificador en las prácticas, pero en el examen suelen cambiarlo. Practica también fecha y profesional, y duración descendente y fecha.
3. **`Agenda`** con `CitaMedica[]` y `contador`: `agregarCita` (llena o repetida), `buscarCita` y **`eliminarCita` compactando**. [Sesión 10](practicas/Sesion10.md).
4. **`ordenarPorFecha`** con inserción o burbuja, siempre hasta `contador`.
5. **`ParseException` y `CitaParser.parse`**: `split(";", -1)`, `LocalDateTime.parse`, `Integer.parseInt` y todo error convertido en `ParseException`.
6. **App** que recorre `FuenteDeDatos` con el `try-catch` **dentro** del bucle.

### Muy recomendable
- **Herencia**: `CitaMedica` abstracta, `CitaPresencial` y `CitaTelemedicina` con `super(...)`, y `generarRecordatorio()` polimórfico. Confianza media: estaba en las S10 de los dos cursos anteriores y cayó en uno.
- Otros métodos de la agenda que están en las prácticas:

| Método | Idea | Sesión |
|---|---|---|
| `obtenerDuracionTotal` en `HH:mm` | `total / 60`, `total % 60`, `%02d` | 10 |
| `mostrarCitasEntre(desde, hasta)` | `!f.isBefore(desde) && !f.isAfter(hasta)` | 08 |
| `modificarCita` | buscar y usar los setters, que validan | 08 y 09 |
| baja lógica | `setActiva(false)` en vez de borrar | 08 |
| `mostrarRecordatorios` | llamar al método abstracto, sin `instanceof` | 08 y 10 |

### Cómo suelen cambiar la práctica para el examen
| Curso | Sesión 10 | Lo que cayó |
|---|---|---|
| 24/25 | barajas española y francesa | barajas, con otro criterio en `compareTo` y un método que no estaba en la práctica |
| 25/26 | lista de canciones y podcasts, con parser | canciones **sin herencia**, otro criterio en `compareTo` y otro formato de línea; en febrero, álbumes de canciones |

Para el tuyo: espera **menos clases** que en la Sesión 10, **otro criterio de orden** y **otra línea de texto** para el parser. Lee el enunciado, no lo escribas de memoria.

## 4. Python y teoría
- **Python en el ejercicio 2: no.** El guion de la Sesión 08 dice que no se modelan clases en Python, y la chuleta oficial marca esa parte «solo como referencia».
- **Python en el ejercicio 1: poco probable.** Las sesiones 01 a 07 son bilingües, pero ningún examen publicado lo trae.
- **Preguntas de teoría: no han caído** en ninguno de los 6. Por si acaso, repasa sobrecarga y sobrescritura, `==` y `equals`, excepciones comprobadas y no comprobadas, y baja lógica o física.

## 5. Orden de estudio
1. **Terminar las prácticas 08, 09 y 10.** Son entrega obligatoria y, a la vez, el ejercicio 2.
2. [Simulacro 6](../../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md) en papel, 2 horas.
3. Ejercicio 2 del examen de enero de 2026 (canciones): es el más parecido.
4. [Simulacro 7](../../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md), con herencia y matrices.
5. Un candidato estrella al día, sin mirar: 20 minutos cada uno.
6. [Simulacro 1](../../practiceExams/Simulacro_01_Ordinario.md) y [2](../../practiceExams/Simulacro_02_Extraordinario.md), con otros temas en el ejercicio 2.
7. Los dos últimos días: errores y escribir de memoria `equals`, `compareTo`, `eliminarCita` y `parse`.

## 6. Normas y requisitos para aprobar
- El examen es el 80 % de la nota y hay que sacar **al menos la mitad**. Las prácticas son el 20 %, hay que superarlas y la nota final debe llegar a 5.
- **Tercera entrega** (sesiones 07 a 10): un día cercano al examen, con la etiqueta (tag) de GitHub que diga el anuncio. Hay que **rellenar además un formulario de Google** antes de la hora límite.
- Si superas las prácticas y suspendes el examen, las prácticas se guardan para el extraordinario. Al revés, no.
- Lleva DNI o pasaporte. El móvil, apagado y en la mochila: usarlo es un cero y cuenta convocatoria.
- Si decides no presentarte, entrega el enunciado y los folios en los **primeros 15 minutos**.
