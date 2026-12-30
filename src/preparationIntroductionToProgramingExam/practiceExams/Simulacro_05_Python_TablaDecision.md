# Simulacro 5: tabla de decisión y tema nuevo en Python

**Introducción a la Programación, Simulacro en Python, Duración: 2 horas, Sin apuntes ni ordenador**

> **Aviso (30/12/2026):** los profesores han dejado claro que la POO en Python no se trabaja (guion de la Sesión 08 y chuleta oficial). Haz aquí solo el ejercicio 1; para el 2, usa los simulacros [6](Simulacro_06_Java_Sesion10_Ordinario.md) y [7](Simulacro_07_Java_Sesion10_Extraordinario.md), en Java.

Mismo esquema que el examen: **Ejercicio 1 (5 puntos): matrices** y **Ejercicio 2 (5 puntos): POO**.
Completa los simulacros [3](Simulacro_03_Python_Ordinario.md) y [4](Simulacro_04_Python_Extraordinario.md) con lo que quedaba de la [predicción para 26/27](../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md):
- Ejercicio 1: **tabla de decisión** (Laplace, Wald, optimista y Hurwicz, de la sesión 06), que nunca ha caído, y **columna de suma mayor** (la de filas cayó en el extraordinario 25/26).
- Ejercicio 2: el escenario 2 de la predicción, en el que **la sesión 10 cambia de tema**. Aquí es un inventario de una tienda, con **burbuja**, **búsqueda binaria** y **dos excepciones propias**, como la sesión 09.

**Normas**: nada de `numpy`, `sort`, `sorted`, `sum`, `max`, `min` ni diccionarios. Las matrices son listas de listas creadas con su tamaño.

> Hazlo primero en papel y cronometrado. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Una **tabla de decisión** tiene una fila por cada **alternativa** (A1, A2…) y una columna por cada **estado de la naturaleza** (E1, E2…). Cada celda es el beneficio de elegir esa alternativa si ocurre ese estado. Escribe **`tabla_decision_app.py`** con una función para cada tarea.

**1. (1 punto)** Muestra el menú y lee la opción. Las opciones 2 a 4 necesitan haber ejecutado antes la opción 1. Si se escribe algo que no es un entero, se avisa y se vuelve a pedir.
```
--- Menú principal ---
1. Introducir tabla de decisión
2. Criterios de Laplace, Wald y optimista
3. Criterio de Hurwicz
4. Estado más favorable
5. Salir
Elige una opción:
```

**2. (1 punto)** *Introducir la tabla.* Pide el número de alternativas y de estados (los dos entre **2 y 5**) y cada valor, que debe estar entre **-100 y 100**; si no, se vuelve a pedir esa celda. Después muestra la tabla con 6 caracteres por columna.
```
Elige una opción: 1
Número de alternativas (2-5): 3
Número de estados (2-5): 3
A1, E1: 150
El valor debe estar entre -100 y 100.
A1, E1: 80
A1, E2: 20
A1, E3: -30
A2, E1: 50
A2, E2: 40
A2, E3: 10
A3, E1: 100
A3, E2: -50
A3, E3: 2
        E1    E2    E3
A1      80    20   -30
A2      50    40    10
A3     100   -50     2
```

**3. (1 punto)** *Criterios clásicos.* Para cada alternativa calcula un valor y elige la alternativa con el **mayor** (si empatan, la primera):
- **Laplace**: la media de la fila (todos los estados igual de probables).
- **Wald (pesimista)**: el mínimo de la fila. Se elige el mejor de los peores casos (maximin).
- **Optimista**: el máximo de la fila (maximax).
```
Elige una opción: 2
Laplace: A1=23.33 A2=33.33 A3=17.33 -> elige A2
Wald (pesimista): A1=-30.00 A2=10.00 A3=-50.00 -> elige A2
Optimista: A1=80.00 A2=50.00 A3=100.00 -> elige A3
```

**4. (1 punto)** *Hurwicz.* Pide el coeficiente de optimismo **alfa**, un real entre 0 y 1 (si no, se vuelve a pedir). El valor de cada fila es `alfa * máximo + (1 - alfa) * mínimo`.
```
Elige una opción: 3
Coeficiente de optimismo alfa (0-1): 1.5
alfa debe estar entre 0 y 1.
Coeficiente de optimismo alfa (0-1): 0.3
Hurwicz (alfa=0.30): A1=3.00 A2=22.00 A3=-5.00 -> elige A2
```

**5. (1 punto)** *Estado más favorable.* Suma cada **columna** y muestra la de suma mayor.
```
Elige una opción: 4
E1: 230
E2: 10
E3: -18
Estado más favorable: E1 (suma 230)
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```python
def leer_entero(mensaje):
    while True:
        try:
            return int(input(mensaje))
        except ValueError:
            print("Debe introducir un número entero.")


def leer_real(mensaje):
    while True:
        try:
            return float(input(mensaje))
        except ValueError:
            print("Debe introducir un número.")


def leer_tabla():
    filas = leer_entero("Número de alternativas (2-5): ")
    while filas < 2 or filas > 5:
        print("Debe estar entre 2 y 5.")
        filas = leer_entero("Número de alternativas (2-5): ")
    columnas = leer_entero("Número de estados (2-5): ")
    while columnas < 2 or columnas > 5:
        print("Debe estar entre 2 y 5.")
        columnas = leer_entero("Número de estados (2-5): ")
    tabla = [[0] * columnas for _ in range(filas)]
    for i in range(filas):
        for j in range(columnas):
            valor = leer_entero(f"A{i + 1}, E{j + 1}: ")
            while valor < -100 or valor > 100:
                print("El valor debe estar entre -100 y 100.")
                valor = leer_entero(f"A{i + 1}, E{j + 1}: ")
            tabla[i][j] = valor
    return tabla


def mostrar_tabla(tabla):
    cabecera = "    "
    for j in range(len(tabla[0])):
        cabecera += f"{'E' + str(j + 1):>6}"
    print(cabecera)
    for i in range(len(tabla)):
        linea = f"A{i + 1}  "
        for valor in tabla[i]:
            linea += f"{valor:6d}"
        print(linea)


def minimo_fila(fila):
    m = fila[0]
    for v in fila:
        if v < m:
            m = v
    return m


def maximo_fila(fila):
    m = fila[0]
    for v in fila:
        if v > m:
            m = v
    return m


def media_fila(fila):
    suma = 0
    for v in fila:
        suma += v
    return suma / len(fila)


def mejor(valores):
    """Índice del mayor valor (el primero si hay empate)."""
    pos = 0
    for i in range(1, len(valores)):
        if valores[i] > valores[pos]:
            pos = i
    return pos


def aplicar_criterio(nombre, valores):
    print(f"{nombre}: ", end="")
    for i in range(len(valores)):
        print(f"A{i + 1}={valores[i]:.2f} ", end="")
    print(f"-> elige A{mejor(valores) + 1}")


def criterios_clasicos(tabla):
    n = len(tabla)
    laplace, wald, optimista = [0.0] * n, [0.0] * n, [0.0] * n
    for i in range(n):
        laplace[i] = media_fila(tabla[i])
        wald[i] = minimo_fila(tabla[i])
        optimista[i] = maximo_fila(tabla[i])
    aplicar_criterio("Laplace", laplace)
    aplicar_criterio("Wald (pesimista)", wald)
    aplicar_criterio("Optimista", optimista)


def criterio_hurwicz(tabla, alfa):
    valores = [0.0] * len(tabla)
    for i in range(len(tabla)):
        valores[i] = alfa * maximo_fila(tabla[i]) + (1 - alfa) * minimo_fila(tabla[i])
    aplicar_criterio(f"Hurwicz (alfa={alfa:.2f})", valores)


def columna_suma_mayor(tabla):
    mejor_col, mejor_suma = 0, None
    for j in range(len(tabla[0])):
        suma = 0
        for i in range(len(tabla)):
            suma += tabla[i][j]
        print(f"E{j + 1}: {suma}")
        if mejor_suma is None or suma > mejor_suma:
            mejor_col, mejor_suma = j, suma
    print(f"Estado más favorable: E{mejor_col + 1} (suma {mejor_suma})")


def main():
    tabla = None
    opcion = -1
    while opcion != 5:
        print("--- Menú principal ---")
        print("1. Introducir tabla de decisión")
        print("2. Criterios de Laplace, Wald y optimista")
        print("3. Criterio de Hurwicz")
        print("4. Estado más favorable")
        print("5. Salir")
        opcion = leer_entero("Elige una opción: ")
        if opcion == 1:
            tabla = leer_tabla()
            mostrar_tabla(tabla)
        elif opcion in (2, 3, 4) and tabla is None:
            print("Primero debes ejecutar la opción 1.")
        elif opcion == 2:
            criterios_clasicos(tabla)
        elif opcion == 3:
            alfa = leer_real("Coeficiente de optimismo alfa (0-1): ")
            while alfa < 0 or alfa > 1:
                print("alfa debe estar entre 0 y 1.")
                alfa = leer_real("Coeficiente de optimismo alfa (0-1): ")
            criterio_hurwicz(tabla, alfa)
        elif opcion == 4:
            columna_suma_mayor(tabla)
        elif opcion == 5:
            print("¡Hasta luego!")
        else:
            print("Opción no válida.")


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 1.1: menú, control de «primero la opción 1» y lectura con `try/except ValueError`; para alfa, `float`.
- 1.2: validar dimensiones y valores, repetir la misma celda y crear la matriz con `[[0] * columnas for _ in range(filas)]`.
- 1.3: funciones propias de mínimo, máximo y media de una fila, y una sola función que elige el índice del mayor.
- 1.4: validar alfa en `[0, 1]` y aplicar la fórmula con el máximo y el mínimo de cada fila.
- 1.5: recorrer por columnas (el bucle de `j` fuera y el de `i` dentro) y guardar la columna de suma mayor.

</details>

---

## Ejercicio 2 (5 puntos)

Una tienda guarda su inventario en líneas de texto. Implementa en **`inventario.py`** las clases del diagrama.

```
Producto                                   FormatoProductoError(Exception)
-------------------------------------      ProductoNoEncontradoError(Exception)
- _codigo: int
- _nombre: str                             ProductoParser
- _precio: float                           + parse(linea): Producto   (static)
- _stock: int
-------------------------------------      Inventario ◆── 0..* Producto
+ __init__(codigo, nombre, precio, stock)  ----------------------------------
+ get_codigo(), get_stock()                - _productos: list (tamaño fijo)
+ __str__(), __eq__(otro)                  - _num_productos: int
+ compare_to(otro): int                    + agregar(p): bool, ordenar(),
                                             buscar(codigo): Producto, mostrar()
```

**1. (1,5 puntos)** Implementa `Producto`.
- El constructor lanza `ValueError` si el código no es positivo, si el nombre está vacío o si el precio o el stock son negativos.
- `__str__` devuelve `[305] Teclado mecánico: 59.90 euros (12 uds.)`.
- Dos productos son iguales (`__eq__`) si tienen el mismo código.

**2. (1 punto)** Implementa `compare_to(otro)`, que ordena por **código** de menor a mayor, y `__lt__` usándolo.

**3. (2,5 puntos)** Implementa:
- Las dos excepciones propias.
- `ProductoParser.parse(linea)` para `"PRODUCTO;codigo;nombre;precio;stock"`. Lanza `FormatoProductoError` si no hay 5 campos o la etiqueta no es `PRODUCTO`, si un número no se puede convertir o si el constructor rechaza los datos.
- `Inventario`: `agregar` devuelve `False` si está lleno o el producto ya está; `ordenar` usa **burbuja con parada temprana** (si una pasada no intercambia nada, termina); `buscar(codigo)` usa **búsqueda binaria** y lanza `ProductoNoEncontradoError` si no lo encuentra.
- Un `main` que cargue esta lista, informe de las líneas erróneas y de los repetidos, ordene, muestre el inventario y busque los códigos 305 y 200, capturando la excepción si no existe.

```python
DATOS = [
    "PRODUCTO;305;Teclado mecánico;59.90;12",
    "PRODUCTO;112;Ratón inalámbrico;19.95;40",
    "PRODUCTO;478;Monitor 27;229.00;5",
    "PRODUCTO;112;Ratón con cable;9.99;30",
    "ARTICULO;200;Alfombrilla;4.50;100",
    "PRODUCTO;251;Webcam HD;doce;8",
    "PRODUCTO;150;Auriculares;34.50;-3",
    "PRODUCTO;089;Cable USB-C;6.75;200",
]
```
Salida esperada:
```
Repetido o inventario lleno: PRODUCTO;112;Ratón con cable;9.99;30
Línea ignorada -> formato incorrecto: ARTICULO;200;Alfombrilla;4.50;100
Línea ignorada -> número no válido en: PRODUCTO;251;Webcam HD;doce;8
Línea ignorada -> el precio y el stock no pueden ser negativos. (PRODUCTO;150;Auriculares;34.50;-3)
--- Inventario ordenado por código ---
[89] Cable USB-C: 6.75 euros (200 uds.)
[112] Ratón inalámbrico: 19.95 euros (40 uds.)
[305] Teclado mecánico: 59.90 euros (12 uds.)
[478] Monitor 27: 229.00 euros (5 uds.)
Buscar 305 -> [305] Teclado mecánico: 59.90 euros (12 uds.)
Buscar 200 -> no existe ningún producto con código 200
```
Fíjate en que `int("089")` da 89, y en que el segundo producto con código 112 no se añade porque `__eq__` compara códigos.

<details>
<summary>Ver solución del ejercicio 2</summary>

```python
class Producto:

    def __init__(self, codigo, nombre, precio, stock):
        if codigo <= 0:
            raise ValueError("el código debe ser positivo.")
        if nombre.strip() == "":
            raise ValueError("el nombre no puede estar vacío.")
        if precio < 0 or stock < 0:
            raise ValueError("el precio y el stock no pueden ser negativos.")
        self._codigo = codigo
        self._nombre = nombre.strip()
        self._precio = precio
        self._stock = stock

    def get_codigo(self):
        return self._codigo

    def get_stock(self):
        return self._stock

    def __str__(self):
        return f"[{self._codigo}] {self._nombre}: {self._precio:.2f} euros ({self._stock} uds.)"

    def __eq__(self, otro):
        return isinstance(otro, Producto) and self._codigo == otro._codigo

    def compare_to(self, otro):
        return self._codigo - otro._codigo

    def __lt__(self, otro):
        return self.compare_to(otro) < 0


class FormatoProductoError(Exception):
    pass


class ProductoNoEncontradoError(Exception):
    pass


class ProductoParser:

    @staticmethod
    def parse(linea):
        partes = linea.split(";")
        if len(partes) != 5 or partes[0] != "PRODUCTO":
            raise FormatoProductoError(f"formato incorrecto: {linea}")
        try:
            codigo, precio, stock = int(partes[1]), float(partes[3]), int(partes[4])
        except ValueError:
            raise FormatoProductoError(f"número no válido en: {linea}")
        try:
            return Producto(codigo, partes[2], precio, stock)
        except ValueError as e:          # lo que lanza el constructor al validar
            raise FormatoProductoError(f"{e} ({linea})")


class Inventario:

    def __init__(self, capacidad):
        self._productos = [None] * capacidad
        self._num_productos = 0

    def agregar(self, producto):
        if self._num_productos == len(self._productos):
            return False
        for i in range(self._num_productos):
            if self._productos[i] == producto:
                return False
        self._productos[self._num_productos] = producto
        self._num_productos += 1
        return True

    def ordenar(self):                 # burbuja con parada temprana
        cambiado = True
        pasada = 1
        while cambiado and pasada < self._num_productos:
            cambiado = False
            for j in range(self._num_productos - pasada):
                if self._productos[j].compare_to(self._productos[j + 1]) > 0:
                    self._productos[j], self._productos[j + 1] = self._productos[j + 1], self._productos[j]
                    cambiado = True
            pasada += 1

    def buscar(self, codigo):          # búsqueda binaria: el inventario debe estar ordenado
        primero, ultimo = 0, self._num_productos - 1
        while primero <= ultimo:
            central = (primero + ultimo) // 2
            actual = self._productos[central].get_codigo()
            if actual == codigo:
                return self._productos[central]
            if codigo < actual:
                ultimo = central - 1
            else:
                primero = central + 1
        raise ProductoNoEncontradoError(f"no existe ningún producto con código {codigo}")

    def mostrar(self):
        for i in range(self._num_productos):
            print(self._productos[i])


DATOS = [
    "PRODUCTO;305;Teclado mecánico;59.90;12",
    "PRODUCTO;112;Ratón inalámbrico;19.95;40",
    "PRODUCTO;478;Monitor 27;229.00;5",
    "PRODUCTO;112;Ratón con cable;9.99;30",
    "ARTICULO;200;Alfombrilla;4.50;100",
    "PRODUCTO;251;Webcam HD;doce;8",
    "PRODUCTO;150;Auriculares;34.50;-3",
    "PRODUCTO;089;Cable USB-C;6.75;200",
]


def main():
    inventario = Inventario(10)
    for linea in DATOS:
        try:
            if not inventario.agregar(ProductoParser.parse(linea)):
                print("Repetido o inventario lleno:", linea)
        except FormatoProductoError as e:
            print("Línea ignorada ->", e)
    inventario.ordenar()
    print("--- Inventario ordenado por código ---")
    inventario.mostrar()
    for codigo in (305, 200):
        try:
            print("Buscar", codigo, "->", inventario.buscar(codigo))
        except ProductoNoEncontradoError as e:
            print("Buscar", codigo, "->", e)


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 2.1: validaciones con `raise ValueError`, `__str__` con `:.2f` y `__eq__` por código.
- 2.2: `compare_to` devuelve un entero (la resta de códigos vale).
- 2.3: separar el fallo de conversión del fallo de validación, burbuja con la bandera `cambiado` y el límite `num_productos - pasada`, binaria con `//` y la búsqueda **después** de ordenar; `try/except` dentro del bucle y alrededor de cada búsqueda.

**Equivalencias con Java**: es la sesión 09 (`Ordenacion`, `Busqueda` y `ElementoNoEncontradoException`) aplicada a un tema nuevo. Si la sesión 10 de IP2027 cambia de tema, el ejercicio 2 del examen tendrá esta forma: modelo + contenedor + algoritmo + parser con excepción.

</details>
