# Sesión 03 · Bucles y esqueleto de menú

Iteración con `for`, `while` y `do-while`, bucles anidados y el **menú con `do-while` + `switch`**, que aparece en todos los exámenes. Teoría asociada: [Tema 1](../teoria/Tema01.md) (estructuras repetitivas).

| Programa | Qué practica |
|---|---|
| `DibujarFiguras` | **menú `do-while` + `switch`**, bucles anidados (cuadrado sólido/hueco, triángulo, ASCII art) |
| `Euclides` | MCD: `while (b != 0) { r = a % b; a = b; b = r; }` |
| `FibonacciTerminoN`, `FibonacciHastaLimite` | `a, b → b, a+b` |
| `Primos` | primo si no tiene divisores en `2..√n` |

## Esqueleto de menú (aparece en TODOS los exámenes)
```java
Scanner sc = new Scanner(System.in);
int[] datos = null;
boolean leido = false;
int opcion;
do {
    System.out.println("1. Leer y validar\n2. Operación\n3. Salir");
    System.out.print("Elige una opción: ");
    opcion = sc.nextInt();
    switch (opcion) {
        case 1 -> { datos = leer(sc); leido = true; }
        case 2 -> { if (leido) operar(datos); else System.out.println("Primero la opción 1."); }
        case 3 -> System.out.println("Saliendo...");
        default -> System.out.println("Opción no válida");
    }
} while (opcion != 3);
sc.close();
```

## Figuras con bucles anidados
```java
// cuadrado hueco de lado n
for (int i = 0; i < n; i++) {
    for (int j = 0; j < n; j++)
        System.out.print(i == 0 || i == n - 1 || j == 0 || j == n - 1 ? "* " : "  ");
    System.out.println();
}
// triángulo rectángulo: el bucle interno depende de i
for (int i = 1; i <= n; i++) { for (int j = 1; j <= i; j++) System.out.print("* "); System.out.println(); }
```
