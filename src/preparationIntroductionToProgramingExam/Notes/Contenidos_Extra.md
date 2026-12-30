# Contenidos extra para el examen de IP

Complementa:
- `../resumeOfContentAndFormulas/udemyCourse/Resumen_Secciones05-09.md`
- `../resumeOfContentAndFormulas/ipCollegeClass/teoria/` y `practicas/` (teoría de los temas 01-06 y prácticas de las sesiones 01-10 de IP2027)
- `../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md`
- `../resumeOfContentAndFormulas/ipCollegeClass/contenidosPOOExamen/` (temas de POO del examen y dónde se ven en IP2027)
- `Seleccion_Ejercicios_Libro_Java.md` (ejercicios del libro de Liang)

---

## 1. Plan de estudio por fases
| Fase | Qué hacer | Material |
|---|---|---|
| 1 | Menú + lectura validada de memoria, sin mirar | `practicas/Sesion03.md` (esqueleto de menú) |
| 2 | Algoritmos 1D: invertir, máx/mín, duplicados, mezcla lineal, Fisher-Yates, binaria | `teoria/Tema06.md`, libro, cap. 7 |
| 3 | Matrices: traspuesta, triangulares, diagonales, rotar, suma de filas/columnas, 2 mejores | libro, cap. 8 |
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
- Traspuesta: calcularla y después **mostrar la original** (le pasa a la solución oficial del extra. 23/24, `mostrarMatriz(matriz)`).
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
- [Simulacro 7: extraordinario en Java](../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md): simétrica y producto de matrices + citas con herencia y polimorfismo.
- [Simulacro 1: convocatoria ordinaria](../practiceExams/Simulacro_01_Ordinario.md): `BuscadorApp` (validar orden, eliminar duplicados, búsqueda binaria) + biblioteca (`Libro`, `Comparable` doble, parser con `FormatoLibroException`, inserción).
- [Simulacro 2: convocatoria extraordinaria](../practiceExams/Simulacro_02_Extraordinario.md): `TemperaturasApp` (matriz de reales, medias por columna, rachas) + liga de fútbol (`Comparable` triple, parser con `ResultadoInvalidoException`, burbuja).
- Simulacros [3](../practiceExams/Simulacro_03_Python_Ordinario.md), [4](../practiceExams/Simulacro_04_Python_Extraordinario.md) y [5](../practiceExams/Simulacro_05_Python_TablaDecision.md), en Python: basta con el ejercicio 1, porque la POO en Python no entra.
