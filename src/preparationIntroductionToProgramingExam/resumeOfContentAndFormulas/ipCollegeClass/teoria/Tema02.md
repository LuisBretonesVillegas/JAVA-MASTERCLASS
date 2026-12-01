# Tema 2 · Introducción a los arrays

Arrays unidimensionales y bidimensionales: declaración, creación, recorrido y referencias. Prácticas asociadas: [Sesión 04](../practicas/Sesion04.md) y [05](../practicas/Sesion05.md).

## Arrays unidimensionales
- Colección **homogénea** (un solo tipo), **estática** (tamaño fijo al crearla) y de **acceso directo** por índice `0..length-1`.
- Declarar: `int[] v;` · crear: `v = new int[10];` · las dos: `int[] v = new int[10];` · con valores: `int[] v = {4, 5, 9};`
- Al crearlo se inicializa a `0`, `0.0`, `false`, `'\u0000'` o `null`.
- `v.length` es un atributo (sin paréntesis). Salirse del rango lanza `ArrayIndexOutOfBoundsException`.
- No se puede usar sin crearlo: `int[] v; v[0] = 1;` no compila.

## Referencias
Una variable array guarda la **referencia** (dirección) del array, no los datos.
```java
int[] a = {2, 3, 1}, b;
b = a;              // copia la referencia: a y b son EL MISMO array
b[0] = 99;          // a[0] también vale 99
int[] c = new int[a.length];
for (int i = 0; i < a.length; i++) c[i] = a[i];   // copia real, elemento a elemento
```
`a == b` compara referencias; para comparar contenido, `Arrays.equals(a, b)`.

## Patrones típicos
Rellenar, sumar, media, máximo/mínimo (inicializar con `v[0]`), contar, buscar (devolver posición o `-1`), invertir, desplazar, aleatorios `Math.random()`.

## Arrays bidimensionales
- `int[][] m = new int[filas][cols];` o `int[][] m = {{4,5,9},{10,14,25},{7,8,15}};`
- Acceso `m[i][j]` (fila, columna). `m.length` = filas, `m[i].length` = columnas de la fila `i`.
- Es un array de arrays: las filas pueden tener distinta longitud (**array desigual**): `t[0] = new int[5]; t[1] = new int[4]; ...`
- Recorrido: dos `for` anidados, el externo por filas y el interno por columnas (para recorrer por columnas, al revés).

## Ejercicios propuestos del tema (con solución)
1. Array de 10 con su índice, luego todo a 5, luego potencias de 2.
2. 10 `double` aleatorios en `[0, 2]` con un decimal; buscar `1.5` y dar su posición o `-1`.
3. `boolean[9]`: pares a `true`, impares a `false`; contar los `true` recorriendo del final al principio.
4. Matriz 3×4 rellena por filas con 0, 1, 2…; luego por columnas.
5. Matriz 3×2 de aleatorios `[0,1)`; comprobar que la suma está entre 0 y el número de elementos.
6. Matriz 3×4 de aleatorios en `[-3.0, 3.0]` con un decimal, y otra a partir de sus valores.
