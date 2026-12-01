# Tema 3 · Subprogramas (métodos)

Definir e invocar métodos, paso de parámetros, ámbito, sobrecarga, recursión básica y refinamiento por pasos. Práctica asociada: [Sesión 06](../practicas/Sesion06.md).

Para qué: reducir complejidad (divide y vencerás), eliminar código duplicado, mejorar la legibilidad y reutilizar.

## Definición
```java
public static int sumaEnteros(int i1, int i2) {   // cabecera: modificadores tipo nombre(parámetros)
    int suma = 0;                                  // cuerpo
    for (int i = i1; i <= i2; i++) suma += i;
    return suma;
}
```
- `public`: accesible desde fuera; `static`: método de clase (se llama sin crear objetos).
- Tipo de retorno: cualquiera, o `void` si no devuelve nada.
- Nombres: `void` → verbo (`mostrarMenu`); con retorno → lo que devuelve (`esPrimo`, `calcularMedia`).
- Cada parámetro lleva su tipo: `(int a, b)` es un **error**.
- **Signatura** = nombre + tipos y orden de los parámetros. El tipo de retorno y los modificadores **no** forman parte.

## Invocación y `return`
- Con retorno, la llamada es un valor: `int m = max(3, 4);`, `System.out.println(max(3, 4));`
- `void`: sentencia suelta, `mostrarMenu();`
- `return` termina el método; puede haber varios; el tipo debe coincidir con el declarado.

## Ámbito
Una variable local solo existe en su bloque `{}`; al terminar el método desaparece. Dos métodos pueden usar el mismo nombre sin conflicto. Las variables `static` declaradas fuera de los métodos son visibles en toda la clase.

## Paso de parámetros
- Parámetros **reales** (en la llamada) ↔ **formales** (en la cabecera): mismo número, orden y tipo.
- Java pasa **siempre por valor**: se copia el valor.
  - Primitivos: el método recibe una copia; modificarla no afecta al original (un `swap(a, b)` de `int` no funciona).
  - Arrays y objetos: se copia la **referencia**, así que el método trabaja sobre el mismo array/objeto y **los cambios en sus elementos se ven fuera**. Por eso `leerTemperaturas(int[] t)` puede ser `void` y rellenar el array.
- Memoria: cada llamada reserva su espacio en la **pila** (stack) con parámetros y variables locales; se libera al volver (LIFO).

## Arrays en métodos
```java
public static double media(int[] v) { double s = 0; for (int i = 0; i < v.length; i++) s += v[i]; return s / v.length; }
public static int[] invertir(int[] v) {             // devolver un array = devolver su referencia
    int[] r = new int[v.length];
    for (int i = 0, j = v.length - 1; i < v.length; i++, j--) r[j] = v[i];
    return r;
}
public static int[][] leerMatriz(Scanner sc) { ... return m; }
public static void mostrar2D(int[][] m) { ... }
```

## Sobrecarga
Varios métodos con el **mismo nombre y distinta lista de parámetros** (número o tipo): `max(int,int)`, `max(double,double)`, `max(int,int,int)`. El compilador elige por la signatura. Cambiar solo el tipo de retorno **no** es sobrecarga.

## Recursión básica (se ve a fondo en 2º cuatrimestre)
Un método que se llama a sí mismo. Necesita un **caso base** (sin recursión) y un **caso general** que se acerque al base.
```java
public static long factorial(int n) { return n == 0 ? 1 : n * factorial(n - 1); }
public static long fibonacci(long n) { if (n == 0) return 0; if (n == 1) return 1; return fibonacci(n - 1) + fibonacci(n - 2); }
```
Fibonacci recursivo repite llamadas: es claro pero ineficiente; la versión iterativa es mejor.

## Abstracción y refinamiento por pasos
Separar el **uso** de un método de su **implementación** (encapsulamiento). Diseño descendente (top-down): dividir el problema en subproblemas. Ejemplo del calendario: `main` → `leerEntrada` + `printMes` → `printTituloMes` (`getNombreMes`) + `printCuerpoMes` (`getDiaInicio`, `getNumeroDeDiasDelMes` → `esBisiesto`). Se empieza con un esqueleto de métodos que devuelven valores de ejemplo y se van completando.

```java
public static boolean esBisiesto(int a) { return (a % 4 == 0 && a % 100 != 0) || a % 400 == 0; }
```
