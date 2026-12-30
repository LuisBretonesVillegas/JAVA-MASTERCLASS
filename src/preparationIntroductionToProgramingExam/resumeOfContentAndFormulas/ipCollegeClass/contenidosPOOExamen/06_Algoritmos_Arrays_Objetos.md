# 6. Algoritmos que se piden sobre arrays (de enteros o de objetos)

Solo los algoritmos que están en las **prácticas de este curso**. El apartado de más puntos (2 a 2,5) de cada ejercicio suele ser uno de ellos.

## Ordenación por inserción (sesiones 09 y 10)
```java
for (int i = 1; i < n; i++) {
    CitaMedica aux = v[i];
    int j = i - 1;
    while (j >= 0 && v[j].compareTo(aux) > 0) { v[j + 1] = v[j]; j--; }
    v[j + 1] = aux;
}
```

## Burbuja (sesión 09)
```java
for (int i = 0; i < n - 1; i++)
    for (int j = 0; j < n - 1 - i; j++)
        if (v[j].compareTo(v[j + 1]) > 0) { var t = v[j]; v[j] = v[j + 1]; v[j + 1] = t; }
```

## Selección (sesión 09)
```java
for (int i = 0; i < n - 1; i++) {
    int min = i;
    for (int j = i + 1; j < n; j++) if (v[j] < v[min]) min = j;
    int t = v[i]; v[i] = v[min]; v[min] = t;
}
```

## Array incompleto: eliminar compactando (sesión 10)
```java
for (int i = 0; i < contador; i++) {
    if (v[i].getIdentificador() == id) {
        for (int j = i; j < contador - 1; j++) v[j] = v[j + 1];
        v[contador - 1] = null;
        contador--;
        return true;
    }
}
return false;
```

## Moda (sesiones 04 y 06)
```java
int moda = v[0], maxVeces = 0;
for (int i = 0; i < v.length; i++) {
    int veces = 0;
    for (int j = 0; j < v.length; j++) if (v[j] == v[i]) veces++;
    if (veces > maxVeces) { maxVeces = veces; moda = v[i]; }
}
// maxVeces == 1: no hay moda
```

## Mezcla lineal de 2 arrays ordenados (sesión 04)
```java
int[] r = new int[a.length + b.length];
int i = 0, j = 0, k = 0;
while (i < a.length && j < b.length) r[k++] = (a[i] <= b[j]) ? a[i++] : b[j++];
while (i < a.length) r[k++] = a[i++];
while (j < b.length) r[k++] = b[j++];
```

## Búsqueda binaria (sesión 09)
```java
static int binaria(int[] v, int x) {           // v ORDENADO
    int ini = 0, fin = v.length - 1;
    while (ini <= fin) {
        int mid = (ini + fin) / 2;
        if (v[mid] == x) return mid;
        if (v[mid] < x) ini = mid + 1; else fin = mid - 1;
    }
    return -1;
}
// Con objetos: v[mid].compareTo(clave) en lugar de < y ==
```

## Matrices (sesiones 05 y 06)
```java
// multiplicación: a[0].length == b.length
for (int i = 0; i < a.length; i++)
    for (int j = 0; j < b[0].length; j++)
        for (int k = 0; k < b.length; k++) c[i][j] += a[i][k] * b[k][j];

// suma de columnas
int[] suma = new int[m[0].length];
for (int j = 0; j < m[0].length; j++)
    for (int i = 0; i < m.length; i++) suma[j] += m[i][j];

// rotar 90 grados: r es nueva, de columnas x filas
r[cols - 1 - j][i] = m[i][j];     // izquierda
r[j][filas - 1 - i] = m[i][j];    // derecha
```
