# Sesión 05 Arrays bidimensionales (matrices)

Operaciones con matrices, recorridos con dos bucles anidados y colores ANSI en consola. Teoría asociada: [Tema 2](../teoria/Tema02.md).

| Programa | Qué practica |
|---|---|
| `Matrices` | producto por escalar, suma, **multiplicación** (A es N×M, B es M×P) |
| `CifradoCesarConArrays` | matriz de alfabetos; desplazamiento normalizado `((c + d) % 26 + 26) % 26` |
| `PixelArt` | recorrer una matriz y pintar con códigos ANSI |

## Fórmulas de matrices
```
suma:           C[i][j] = A[i][j] + B[i][j]
producto:       C[i][j] = Σk A[i][k] * B[k][j]      (columnas de A == filas de B)
escalar:        C[i][j] = k * A[i][j]
diag. princ.:   M[i][i]                              (sesión 06)
diag. secund.:  M[i][n-1-i]
rotar 90° izq:  R[cols-1-j][i]  = M[i][j]
rotar 90° dcha: R[j][filas-1-i] = M[i][j]   (R tiene columnas×filas)
```

## Recordatorio
- `m.length` es el número de filas y `m[0].length` el de columnas (o `m[i].length` si es desigual).
- ANSI: fondo `"\033[" + color + "m  "` con colores 40-47 (normales) y 100-107 (brillantes); reset con `"\033[0m"`.
