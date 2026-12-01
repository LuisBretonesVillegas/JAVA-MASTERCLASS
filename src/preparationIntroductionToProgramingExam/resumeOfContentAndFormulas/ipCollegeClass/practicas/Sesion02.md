# Sesión 02 · Condicionales

Selección con `if / else if / else` y `switch`, conversiones entre tipos y argumentos de `main`. Teoría asociada: [Tema 1](../teoria/Tema01.md) (estructuras selectivas).

| Programa | Qué practica |
|---|---|
| `BuenosDias` | `if / else if` por franjas horarias |
| `DiasSemana` | `switch` |
| `ConversionesNumericas` | *casting*, `Integer.parseInt`, `Integer.toBinaryString` |
| `EcuacionSegundoGrado(Argumentos)` | discriminante `Δ = b²-4ac`, `x = (-b ± √Δ)/2a`; leer `args[]` |
| `ImpuestoIRPF` | tramos con `if` encadenados |
| `ValentinaNova` | `switch` con `String`, `printf("%6.2f€%n")`, descuentos acumulables, `nextLine()` para vaciar el buffer |

## Lo que hay que tener claro
- Ecuación de 2º grado: `Δ < 0` sin soluciones reales, `Δ == 0` una doble, `Δ > 0` dos. Si `a == 0` no es de 2º grado.
- `switch` moderno: `case 1 -> ...;` no necesita `break`. Con el clásico `case 1: ...` sin `break` se cae al siguiente.
- Cadenas con `equals`, nunca con `==`.
- Formato: `%d` enteros, `%.2f` reales con 2 decimales, `%s` texto, `%n` salto de línea, `%-10s` alineado a la izquierda.
