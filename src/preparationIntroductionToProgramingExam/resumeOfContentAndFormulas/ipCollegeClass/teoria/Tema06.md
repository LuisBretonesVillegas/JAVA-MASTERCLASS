# Tema 6 Ordenación y búsqueda

Arrays de objetos, operaciones avanzadas con arrays y matrices, los algoritmos de ordenación directos (burbuja, inserción, selección) y las búsquedas lineal y binaria, también sobre arrays de `Comparable`. Práctica asociada: [Sesión 09](../practicas/Sesion09.md).

## Arrays de objetos
El array guarda **referencias**; hay que crear cada objeto.
```java
Fraccion[] fracciones = new Fraccion[3];         // 3 referencias a null
fracciones[0] = new Fraccion(8, 9);
Fraccion[] otra = {new Fraccion(8, 9), new Fraccion(11, -22), new Fraccion(1, 3)};
Complejo[][] c = {{new Complejo(2.5, 5.5), new Complejo(-3.5, 1)}, {new Complejo(1.5, 7.5), new Complejo(1, 5)}};
fracciones[0].getDenominador();  c[1][0].conjugado();
```
Clases de ejemplo del tema: `Fraccion` (`sumar`, `restar`, `multiplicar`, `dividir`, `simplificar` con el MCD, `compareTo` por valor decimal) y `Complejo` (`sumar`, `conjugado`).

## Array incompleto (visto en clase el 17 de diciembre)
Un array de capacidad fija que se llena poco a poco, con un `contador` de posiciones ocupadas. Ejemplo de clase: `SesionPresencial` con `Persona[] asistentes`.

| Operación | Cómo |
|---|---|
| añadir | si `contador < v.length`: `v[contador] = x; contador++;` |
| buscar | `for` hasta `contador`; posición o `-1` |
| eliminar | encontrar `i`; `for (int j = i; j < contador - 1; j++) v[j] = v[j + 1];` y `contador--` |
| recorrer, ordenar | siempre hasta `contador`, nunca hasta `v.length` |

Con objetos, conviene además poner `v[contador - 1] = null` antes de restar (el ejemplo de clase no lo hace; la [Sesión 10](../practicas/Sesion10.md) sí lo pide).

## Operaciones avanzadas
- Media de un subarray `a[inf..sup]`, lanzando `RuntimeException` si los índices no son válidos (`inf < 0 || sup >= a.length || inf > sup`).
- Barajar una matriz: intercambiar cada `m[i][j]` con una posición aleatoria.
- **Matriz simétrica**: `m[i][j] == m[j][i]`. Basta recorrer la triangular superior (`j` desde `i + 1`) y parar en cuanto falle:
```java
public static boolean esSimetrica(int[][] m) {
    boolean simetrica = true;
    for (int i = 0; simetrica && i < m.length - 1; i++)
        for (int j = i + 1; simetrica && j < m.length; j++)
            if (m[i][j] != m[j][i]) simetrica = false;
    return simetrica;
}
```
- Producto de matrices: `C[i][j] = Σk A[i][k] × B[k][j]`, lanzando excepción si las dimensiones no encajan.

## Ordenación
Interna (arrays en memoria) o externa (ficheros). Directos `O(n²)`: burbuja, inserción, selección. Avanzados `O(n log n)`: quicksort, mergesort.

**Burbuja**: compara vecinos y los intercambia; en cada pasada el mayor queda al final.
- Mejora 1: en la pasada `i` basta comparar hasta `length - i` (el final ya está colocado).
- Mejora 2: con un `boolean cambiado`, si una pasada no intercambia nada, el array ya está ordenado y se para.
```java
boolean cambiado = true;
for (int i = 1; cambiado && i < a.length; i++) {
    cambiado = false;
    for (int j = 0; j < a.length - i; j++)
        if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; cambiado = true; }
}
```
**Inserción**: cada elemento se inserta en la parte ya ordenada, desplazando a la derecha los mayores.
```java
for (int i = 1; i < a.length; i++) {
    int aux = a[i], j;
    for (j = i - 1; j >= 0 && aux < a[j]; j--) a[j + 1] = a[j];
    a[j + 1] = aux;
}
```
**Selección**: busca el mínimo de lo que queda y lo intercambia con la posición `i` (solo si no está ya ahí).

| Algoritmo | Estable | Peor caso | Caso medio |
|---|---|---|---|
| Inserción | sí | O(n²) | O(n²) |
| Selección | no | O(n²) | O(n²) |
| Burbuja | sí | O(n²) | O(n²) |
| Mergesort | sí | O(n log n) | O(n log n) |
| Quicksort | no | O(n²) | O(n log n) |

**Estable**: dos elementos con la misma clave conservan su orden original (importante al ordenar por un campo cuando ya estaban ordenados por otro).

## Ordenar objetos: Comparable
Los wrappers (`Integer`, `Double`, `Character`…), `String` y las clases propias que implementan `Comparable` se ordenan con el mismo algoritmo genérico, cambiando `<` por `compareTo`:
```java
public static void seleccion(Comparable[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        int min = i;
        for (int j = i + 1; j < a.length; j++) if (a[j].compareTo(a[min]) < 0) min = j;
        Comparable t = a[i]; a[i] = a[min]; a[min] = t;
    }
}
```
`obj1.compareTo(obj2)` `< 0` si `obj1` va antes, `> 0` si va después, `0` si son iguales a efectos de orden. Conviene que sea **consistente con `equals`**: `compareTo` devuelve 0 si y solo si `equals` es `true`.

## Búsqueda
**Lineal o secuencial**: recorre hasta encontrar la clave; devuelve la posición o `-1`. No necesita orden. `O(n)`.

**Binaria o dicotómica**: el array **tiene que estar ordenado**. Compara con el central y descarta la mitad. `O(log n)`.
```java
public static int busquedaBinaria(int[] a, int clave) {
    int primero = 0, ultimo = a.length - 1;
    while (ultimo >= primero) {
        int central = (primero + ultimo) / 2;
        if (clave < a[central]) ultimo = central - 1;        // subarray izquierdo
        else if (clave > a[central]) primero = central + 1;  // subarray derecho
        else return central;
    }
    return -1;
}
```
Versión genérica: `Comparable[] array, Comparable clave` y `clave.compareTo(array[central])`. En la lineal genérica se puede comparar con `compareTo(...) == 0` o con `equals` (si son consistentes, da igual).
