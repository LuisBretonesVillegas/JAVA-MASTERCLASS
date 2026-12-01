# Tema 1 · Fundamentos de programación

Algoritmos, tipos primitivos, variables, expresiones, entrada/salida y estructuras de control. Prácticas asociadas: [Sesión 01](../practicas/Sesion01.md), [02](../practicas/Sesion02.md) y [03](../practicas/Sesion03.md).

Evaluación de la asignatura (Tema 0): **20 % prácticas + 80 % examen teórico-práctico**. Hay que sacar al menos el 50 % del examen y un 5 en la nota final. Si apruebas las prácticas y suspendes el examen, la nota de prácticas se guarda para la extraordinaria; al revés, no.

## Algoritmo y programa
- **Algoritmo**: secuencia ordenada de pasos bien definidos que resuelve un problema. Debe ser correcto, preciso, repetible (genérico), finito y eficiente (tiempo y memoria).
- **Programa**: implementación de un algoritmo en un lenguaje de programación (código fuente → compilador → bytecode → JVM).

## Identificadores y variables
- Una variable tiene tipo y nombre. El identificador empieza por letra, `_` o `$`; no por número; sin espacios ni guiones; distingue mayúsculas.
- Convenciones: variables y métodos en `camelCase`, clases en `PascalCase`, constantes `final` en `MAYUSCULAS`.

## Tipos primitivos (8)
| Tipo | Tamaño | Notas |
|---|---|---|
| `byte`, `short`, `int`, `long` | 1, 2, 4, 8 bytes | desbordamiento circular: `127 + 1` en `byte` es `-128` |
| `float`, `double` | 4, 8 bytes | `0.0/0` → `NaN`, `1.0/0` → `Infinity` |
| `char` | 2 bytes | comillas simples, secuencias de escape `\n`, `\t`, `\\` |
| `boolean` | — | `true` / `false` |

`String` **no** es primitivo: es una clase.

## Operadores y expresiones
- Si los dos operandos son enteros, la operación es entera (`/` trunca). Si uno es real, es real.
- `%` resto. Sin operador potencia: `Math.pow`. Entero entre 0 → `ArithmeticException: / by zero`.
- Casting: `(int) 3.9` es `3`; promoción automática de `int` a `double`.
- Precedencia: `()` > `* / %` > `+ -` > relacionales > `&&` > `||`.

## Entrada por consola (`Scanner`)
`nextInt()`, `nextLong()`, `nextDouble()`, `next()` (una palabra), `nextLine()` (línea completa). Cerrar con `close()`.

## Estructuras de control
Teorema de Böhm-Jacopini: cualquier programa se escribe con **secuencia, selección e iteración** (sin `goto`). Cada estructura tiene una entrada y una salida.
- Selección: `if`, `if-else`, `if-else if`, `switch` (clásico con `break` o moderno con `->`), operador ternario `c ? a : b`.
- Iteración: `while` (0 o más veces), `do-while` (al menos una; el menú), `for` (número conocido de vueltas).
- `break` sale del bucle; `continue` salta a la siguiente vuelta.

## printf
`%d` entero, `%f` / `%.2f` real, `%s` cadena, `%c` carácter, `%n` salto, `%5d` ancho, `%-10s` izquierda, `%05d` ceros.
