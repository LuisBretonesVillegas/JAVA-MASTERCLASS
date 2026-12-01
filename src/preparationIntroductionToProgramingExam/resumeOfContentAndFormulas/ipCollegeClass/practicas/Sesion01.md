# Sesión 01 · Tipos, operadores, E/S y Math

Primera práctica: estructura de un programa Java, lectura con `Scanner`, operadores aritméticos y la clase `Math`. Teoría asociada: [Tema 1](../teoria/Tema01.md).

Código: proyecto `IP2027`, paquete `org.ip2027.sesion01` (y su versión Python en `src/main/python`).

| Programa | Qué practica | Fórmula |
|---|---|---|
| `HolaMundo` | estructura de una clase con `main` | — |
| `Circunferencia` | `Math.PI`, `Math.pow` | longitud `2πr`, área `πr²` |
| `Distancia` | `Math.sqrt` | `√((x2-x1)²+(y2-y1)²)` |
| `CalculadoraPPI` | densidad de píxeles | `ppi = √(ancho²+alto²) / pulgadas` |
| `EnteroAleatorio` | `Math.random()` | entero en `[min,max]`: `(int)(Math.random()*(max-min+1)) + min` |
| `DescomposicionMonedas` | `/` y `%` en cascada; array de constantes `VALORES` | `n = cant / v; cant %= v;` |
| `Relacion1Ej02/03` | ejercicios de la relación 1 | — |

## Lo que hay que tener claro
- División entera vs. real: `7 / 2` es `3`; `7 / 2.0` es `3.5`. En cuanto un operando es `double`, la operación es real.
- `%` da el resto; sirve para cifras (`n % 10`), paridad (`n % 2 == 0`) y descomposiciones.
- No hay operador potencia: `Math.pow(x, a)`.
- Dividir un entero entre 0 lanza `ArithmeticException`; un `double` entre 0 da `Infinity` o `NaN`.
- Tras `nextInt()` / `nextDouble()` queda el salto de línea en el buffer: un `nextLine()` extra antes de leer texto.
