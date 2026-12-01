# Sesión 04 · Arrays unidimensionales

Leer, validar, recorrer y transformar arrays de una dimensión. Es la base del ejercicio 1 del examen. Teoría asociada: [Tema 2](../teoria/Tema02.md).

| Programa | Qué practica |
|---|---|
| `ArrayUnidimensional` | menú; leer **validando el orden ascendente**; invertir; mayor y menor |
| `Estadistica` | cargar datos aleatorios o manuales; submenú; media, varianza, desviación, moda |
| `MezclaLineal` | **mezcla lineal de dos arrays ordenados** (salió en el examen ordinario 23/24) |

## Fórmulas estadísticas
```
media      = Σx / n
varianza   = Σ(x - media)² / n
desviación = √varianza
moda       = valor con más repeticiones (array de contadores o doble bucle)
```

## Patrones
```java
// máximo: se inicializa con v[0], nunca con 0
int max = v[0];
for (int i = 1; i < v.length; i++) if (v[i] > max) max = v[i];

// invertir en el sitio
for (int i = 0, j = v.length - 1; i < j; i++, j--) { int t = v[i]; v[i] = v[j]; v[j] = t; }

// mezcla lineal de a y b ordenados
int i = 0, j = 0, k = 0; int[] c = new int[a.length + b.length];
while (i < a.length && j < b.length) c[k++] = a[i] <= b[j] ? a[i++] : b[j++];
while (i < a.length) c[k++] = a[i++];
while (j < b.length) c[k++] = b[j++];
```
