# Contenidos extra para el examen de IP

Complementa:
- `../resumeOfContentAndFormulas/udemyCourse/Resumen_Secciones05-09.md`
- `../resumeOfContentAndFormulas/ipCollegeClass/teoria/` y `practicas/` (teoría de los temas 01-06 y prácticas de las sesiones 01-10 de IP2027)
- `../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md`
- `../resumeOfContentAndFormulas/ipCollegeClass/contenidosPOOExamen/` (fichas de repaso de POO)
- `Seleccion_Ejercicios_Libro_Java.md` (ejercicios del libro de Liang)

---

## 1. Plan de estudio por fases
| Fase | Qué hacer | Material |
|---|---|---|
| 1 | Menú + lectura validada de memoria, sin mirar | `practicas/Sesion03.md` (esqueleto de menú) |
| 2 | Algoritmos 1D de las prácticas: array incompleto, moda y estadística, ordenar, binaria, invertir, máx/mín, mezcla lineal | `teoria/Tema06.md`, libro, cap. 7 |
| 3 | Matrices de las prácticas: multiplicar, suma de filas y columnas, diagonales, rotar, tabla de decisión | `practicas/Sesion05.md` y `Sesion06.md`, libro, cap. 8 |
| 4 | Clase modelo + `toString`/`equals`/`compareTo` | `practicas/Sesion08.md` (citas v1-v3), `practicas/Sesion09.md` (validación y ordenación de citas), `contenidosPOOExamen/01-02`, libro caps. 9, 11 y 13 |
| 5 | Parser con `split` + excepción propia + contenedor + inserción | `contenidosPOOExamen/03-06`, libro cap. 12 |
| 6 | Exámenes cronometrados (2 h) en papel, del más antiguo al más reciente | `../practiceExams/` |
| 7 | Rehacer la práctica de la **sesión 10 de IP2027** en papel | `practicas/Sesion10.md` y el Simulacro 6: lo más parecido al examen |

## 2. Errores típicos que restan puntos
- Inicializar el máximo o el mínimo a `0` en vez de a `v[0]` (te pasa en `section09/MinimumElement`).
- Recorrer hasta `array.length` en un array con contador (huecos `null` → `NullPointerException`).
- Cambiar un `int contador` dentro de un método y esperar que cambie en `main`: se pasa por valor, hay que devolverlo.
- Poner `catch (IllegalArgumentException)` antes que `catch (NumberFormatException)`: no compila.
- Dejar el `try-catch` fuera del bucle al cargar datos: la primera línea mala para todo.
- Comparar `String` con `==`.
- Olvidar `break` en un `switch` clásico.
- Hacer `nextInt()` seguido de `nextLine()` sin vaciar el buffer.
- No comprobar "primero ejecuta la opción 1" antes de las demás opciones del menú.
- En `split`, no escapar `|` o `.`.
- `compareTo` con `double` hecho con resta y *cast* a `int`.
- No copiar el formato exacto de `toString` del enunciado.
- `Random.nextInt(n)` da `0..n-1`; para `[a,b]` es `nextInt(b-a+1)+a`.

## 3. Chuleta de API permitida y habitual
```java
Math.random(), Math.sqrt, Math.pow, Math.abs, Math.max/min, Math.round
new Random().nextInt(n)
Integer.parseInt, Double.parseDouble, Integer.compare, Double.compare
String: length, charAt, equals, equalsIgnoreCase, compareTo, split, trim, substring,
        indexOf, contains, startsWith, toUpperCase, String.format, String.valueOf
StringBuilder: append, reverse, toString, insert, deleteCharAt
LocalDate.parse, LocalDate.now(), Period.between(a,b).getYears()
LocalDateTime.of(2027, 2, 12, 10, 30), LocalDateTime.parse(texto, formato), isBefore, isAfter, plusMinutes, minusMinutes
DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"), fecha.format(formato)
System.out.printf("%d %5.2f %-10s %n")
array.clone(), System.arraycopy(src, 0, dst, 0, n)
```

## 4. Simulacros
Simulacros completos con formato de examen, salida esperada, solución (plegada) y criterios de corrección, probados.
Empieza por el 6 y el 7, que salen de la Sesión 10:

- [Simulacro 6: ordinario en Java](../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md): `CodigosApp` (array incompleto) + citas médicas con `Agenda` y `CitaParser`. **El más parecido a la predicción.**
- [Simulacro 7: extraordinario en Java](../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md): columna de suma mayor y multiplicación de matrices + citas con herencia y polimorfismo.
- [Simulacro 1: convocatoria ordinaria](../practiceExams/Simulacro_01_Ordinario.md): `BuscadorApp` (validar orden, moda, búsqueda binaria) + biblioteca (`Libro`, `Comparable` doble, parser con `FormatoLibroException`, inserción).
- [Simulacro 2: convocatoria extraordinaria](../practiceExams/Simulacro_02_Extraordinario.md): `TemperaturasApp` (matriz de reales, medias por columna, desviación estándar) + liga de fútbol (`Comparable` triple, parser con `ResultadoInvalidoException`, burbuja).
- Simulacros [3](../practiceExams/Simulacro_03_Python_Ordinario.md), [4](../practiceExams/Simulacro_04_Python_Extraordinario.md) y [5](../practiceExams/Simulacro_05_Python_TablaDecision.md), en Python: basta con el ejercicio 1, porque la POO en Python no entra.

## 5. Orden de estudio
1. **Terminar las prácticas 08, 09 y 10.** Son entrega obligatoria y, a la vez, el ejercicio 2.
2. [Simulacro 6](../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md) en papel, 2 horas.
3. Ejercicio 2 del examen de enero de 2026 (canciones): es el más parecido.
4. [Simulacro 7](../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md), con herencia y matrices.
5. Un algoritmo de los [contenidos del examen](../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md) al día, sin mirar: 20 minutos cada uno.
6. [Simulacro 1](../practiceExams/Simulacro_01_Ordinario.md) y [2](../practiceExams/Simulacro_02_Extraordinario.md), con otros temas en el ejercicio 2.
7. Los dos últimos días: errores y escribir de memoria `equals`, `compareTo`, `eliminarCita` y `parse`.

## 6. Normas y requisitos para aprobar
- El examen es el 80 % de la nota y hay que sacar **al menos la mitad**. Las prácticas son el 20 %, hay que superarlas y la nota final debe llegar a 5.
- **Tercera entrega** (sesiones 07 a 10): un día cercano al examen, con la etiqueta (tag) de GitHub que diga el anuncio. Hay que **rellenar además un formulario de Google** antes de la hora límite.
- Si superas las prácticas y suspendes el examen, las prácticas se guardan para el extraordinario. Al revés, no.
- Lleva DNI o pasaporte. El móvil, apagado y en la mochila: usarlo es un cero y cuenta convocatoria.
- Si decides no presentarte, entrega el enunciado y los folios en los **primeros 15 minutos**.
