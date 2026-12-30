# Simulacro 3: convocatoria ordinaria en Python

**Introducción a la Programación, Simulacro en Python, Duración: 2 horas, Sin apuntes ni ordenador**

> **Aviso (30/12/2026):** los profesores han dejado claro que la POO en Python no se trabaja (guion de la Sesión 08 y chuleta oficial). Haz aquí solo el ejercicio 1; para el 2, usa los simulacros [6](Simulacro_06_Java_Sesion10_Ordinario.md) y [7](Simulacro_07_Java_Sesion10_Extraordinario.md), en Java.

Mismo esquema que el examen de Java: **Ejercicio 1 (5 puntos): arrays** y **Ejercicio 2 (5 puntos): POO**.
Python es nuevo en IP2027 y no ha salido en ningún examen; este simulacro es para no ir a ciegas si aparece.
Se centra en lo que la [predicción para 26/27](../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md) ve más probable y aún no ha caído:
- Ejercicio 1: **estadística de un array con moda** (sesiones 04 y 06).
- Ejercicio 2: **citas médicas** (sesiones 08 y 09) con **parser y excepción propia**, el escenario 1 de la predicción.

**Normas**, como en el examen de Java: nada de `sort`, `sorted`, `sum`, `max`, `min`, `statistics`, `collections` ni diccionarios. Las listas se usan como arrays: se crean con su tamaño (`[0] * n`) y se recorren con índices o con `for`.

> Hazlo primero en papel y cronometrado. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Escribe un programa **`estadistica_app.py`** que trabaje con las notas enteras de un grupo de estudiantes, con una función para cada tarea.

**1. (1 punto)** Muestra el siguiente menú y lee la opción. Las opciones 2 y 3 solo se pueden ejecutar si antes se ha ejecutado la opción 1; si no, se muestra un error. Si se escribe algo que no es un número entero, se avisa y se vuelve a pedir, sin que el programa se detenga.
```
--- Menú principal ---
1. Lectura y validación de notas
2. Estadística básica
3. Moda
4. Salir
Elige una opción:
```

**2. (1 punto)** *Lectura y validación.* Pide el número de notas (mayor que 0) y cada nota, que debe ser un **entero entre 0 y 10**. Si una nota no es válida, se vuelve a pedir esa misma posición.
```
Elige una opción: 1
Introduce el número de notas: 0
El número de notas debe ser mayor que 0.
Introduce el número de notas: 6
Nota 1: 7
Nota 2: siete
Debe introducir un número entero.
Nota 2: 5
Nota 3: 12
La nota debe estar entre 0 y 10.
Nota 3: 8
Nota 4: 5
Nota 5: 7
Nota 6: 10
Notas leídas y validadas correctamente.
```

**3. (1 punto)** *Estadística básica.* Muestra la media, la **desviación típica** `√(Σ(x - media)² / n)` y la nota mínima y máxima, con dos decimales donde corresponda.
```
Elige una opción: 2
Media: 7.00
Desviación típica: 1.73
Mínimo: 5  Máximo: 10
```

**4. (2 puntos)** *Moda.* Muestra **todas** las modas (los valores que más se repiten), cada una una sola vez y en el orden en que aparecen por primera vez, y cuántas veces aparecen. Si ninguna nota se repite, no hay moda.
```
Elige una opción: 3
Moda: [7, 5] (aparece 2 veces)
```
Con las notas `3 4 5`:
```
Elige una opción: 3
No hay moda: todas las notas aparecen una sola vez.
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```python
import math


def leer_entero(mensaje):
    while True:
        try:
            return int(input(mensaje))
        except ValueError:
            print("Debe introducir un número entero.")


def leer_y_validar():
    tamano = leer_entero("Introduce el número de notas: ")
    while tamano <= 0:
        print("El número de notas debe ser mayor que 0.")
        tamano = leer_entero("Introduce el número de notas: ")
    notas = [0] * tamano
    i = 0
    while i < tamano:
        valor = leer_entero(f"Nota {i + 1}: ")
        if 0 <= valor <= 10:
            notas[i] = valor
            i += 1
        else:
            print("La nota debe estar entre 0 y 10.")
    print("Notas leídas y validadas correctamente.")
    return notas


def calcular_media(notas):
    suma = 0
    for n in notas:
        suma += n
    return suma / len(notas)


def calcular_desviacion(notas, media):
    suma = 0
    for n in notas:
        suma += (n - media) ** 2
    return math.sqrt(suma / len(notas))


def calcular_minimo_maximo(notas):
    minimo = maximo = notas[0]
    for n in notas[1:]:
        if n < minimo:
            minimo = n
        if n > maximo:
            maximo = n
    return minimo, maximo


def calcular_moda(notas):
    # frecuencia máxima
    max_frec = 0
    for x in notas:
        frec = 0
        for y in notas:
            if x == y:
                frec += 1
        if frec > max_frec:
            max_frec = frec
    if max_frec == 1:
        return None
    # valores distintos con esa frecuencia, sin repetir
    modas = []
    for i in range(len(notas)):
        x = notas[i]
        repetido = False
        for j in range(i):
            if notas[j] == x:
                repetido = True
        if not repetido:
            frec = 0
            for y in notas:
                if y == x:
                    frec += 1
            if frec == max_frec:
                modas.append(x)
    return modas, max_frec


def main():
    notas = None
    opcion = -1
    while opcion != 4:
        print("--- Menú principal ---")
        print("1. Lectura y validación de notas")
        print("2. Estadística básica")
        print("3. Moda")
        print("4. Salir")
        opcion = leer_entero("Elige una opción: ")
        if opcion == 1:
            notas = leer_y_validar()
        elif opcion in (2, 3) and notas is None:
            print("Primero debes ejecutar la opción 1.")
        elif opcion == 2:
            media = calcular_media(notas)
            minimo, maximo = calcular_minimo_maximo(notas)
            print(f"Media: {media:.2f}")
            print(f"Desviación típica: {calcular_desviacion(notas, media):.2f}")
            print(f"Mínimo: {minimo}  Máximo: {maximo}")
        elif opcion == 3:
            resultado = calcular_moda(notas)
            if resultado is None:
                print("No hay moda: todas las notas aparecen una sola vez.")
            else:
                modas, frec = resultado
                print(f"Moda: {modas} (aparece {frec} veces)")
        elif opcion == 4:
            print("¡Hasta luego!")
        else:
            print("Opción no válida.")


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 1.1: bucle del menú hasta la opción de salir, control de «primero la opción 1» y `try/except ValueError` al leer.
- 1.2: tamaño mayor que 0, rango `[0, 10]` y **repetir la misma posición** (el índice solo avanza si el dato es válido).
- 1.3: recorridos propios para suma, mínimo y máximo; la desviación usa la media ya calculada.
- 1.4: primero la frecuencia máxima; después, cada valor distinto con esa frecuencia, **sin repetir modas**; caso «sin moda» cuando la frecuencia máxima es 1.

</details>

---

## Ejercicio 2 (5 puntos)

Una clínica guarda sus citas en líneas de texto. Implementa en un módulo **`citas.py`** las clases del diagrama.

```
CitaMedica                                  FormatoCitaError(Exception)
---------------------------------------
- _contador: int  (de clase)                CitaParser
- _identificador: int                       ----------------------------------
- _profesional: str                         + parse(linea: str): CitaMedica   (static)
- _especialidad: str                          lanza FormatoCitaError
- _fecha_hora: datetime
---------------------------------------     Agenda  ◆── 0..* CitaMedica
+ __init__(profesional, especialidad,       ----------------------------------
           fecha_hora)                      - _citas: list   (tamaño fijo)
+ get_identificador(): int                  - _num_citas: int
+ get_fecha_hora(): datetime                + __init__(capacidad: int)
+ __str__(): str                            + agregar(cita): bool
+ __eq__(otra): bool                        + ordenar()
+ compare_to(otra): int                     + mostrar()
```

**1. (1,5 puntos)** Implementa `CitaMedica`.
- El identificador lo genera un **contador de clase** (1, 2, 3…), y solo se gasta si la cita es válida.
- El constructor lanza `ValueError` si el profesional o la especialidad están vacíos (o solo tienen espacios) o si la fecha es `None`.
- `__str__` devuelve `Cita 1 [12/02/2027 10:30] Dra. Ruiz (Cardiología)`.
- Dos citas son iguales (`__eq__`) si tienen el mismo identificador.

**2. (1 punto)** Implementa `compare_to(otra)`, que devuelve un número negativo, cero o positivo: primero ordena por **fecha y hora** y, si coinciden, por **identificador**. Añade `__lt__` usando `compare_to`.

**3. (2,5 puntos)** Implementa:
- `FormatoCitaError`, excepción propia que hereda de `Exception`.
- `CitaParser.parse(linea)`, método estático, para líneas con el formato `"CITA;profesional;especialidad;AAAA-MM-DD HH:MM"`. Lanza `FormatoCitaError` si no hay 4 campos o la etiqueta no es `CITA`, si la fecha no es válida (usa `datetime.strptime` con `"%Y-%m-%d %H:%M"`) o si el constructor rechaza los datos.
- `Agenda` con una lista de **tamaño fijo** y un contador. `agregar` devuelve `False` si está llena o si la cita ya está (usa `==`). `ordenar` usa el algoritmo de **inserción** con `compare_to`.
- Un `main` que procese esta lista. Las líneas erróneas se informan y **el programa sigue** con las demás. Después muestra la agenda, la ordena y la vuelve a mostrar.

```python
DATOS = [
    "CITA;Dra. Ruiz;Cardiología;2027-02-12 10:30",
    "CITA;Dr. Pérez;Traumatología;2027-02-10 09:00",
    "CITA;Dra. Gómez;;2027-02-11 12:00",
    "CITA;Dr. Sanz;Dermatología;2027-02-12 10:30",
    "VISITA;Dr. López;Pediatría;2027-02-09 08:30",
    "CITA;Dra. Ruiz;Cardiología;2027-02-31 11:00",
    "CITA;Dr. Pérez;Traumatología;2027-02-09 13:00",
]
```
Salida esperada:
```
Línea ignorada -> La especialidad no puede estar vacía.
Línea ignorada -> formato incorrecto: VISITA;Dr. López;Pediatría;2027-02-09 08:30
Línea ignorada -> fecha no válida: 2027-02-31 11:00
--- Citas cargadas ---
Cita 1 [12/02/2027 10:30] Dra. Ruiz (Cardiología)
Cita 2 [10/02/2027 09:00] Dr. Pérez (Traumatología)
Cita 3 [12/02/2027 10:30] Dr. Sanz (Dermatología)
Cita 4 [09/02/2027 13:00] Dr. Pérez (Traumatología)
--- Citas ordenadas ---
Cita 4 [09/02/2027 13:00] Dr. Pérez (Traumatología)
Cita 2 [10/02/2027 09:00] Dr. Pérez (Traumatología)
Cita 1 [12/02/2027 10:30] Dra. Ruiz (Cardiología)
Cita 3 [12/02/2027 10:30] Dr. Sanz (Dermatología)
```

<details>
<summary>Ver solución del ejercicio 2</summary>

```python
from datetime import datetime

FORMATO_ENTRADA = "%Y-%m-%d %H:%M"
FORMATO_SALIDA = "%d/%m/%Y %H:%M"


class CitaMedica:
    _contador = 0                      # atributo de clase: genera los identificadores

    def __init__(self, profesional, especialidad, fecha_hora):
        if profesional is None or profesional.strip() == "":
            raise ValueError("El profesional no puede estar vacío.")
        if especialidad is None or especialidad.strip() == "":
            raise ValueError("La especialidad no puede estar vacía.")
        if fecha_hora is None:
            raise ValueError("La fecha y hora no puede ser nula.")
        CitaMedica._contador += 1      # después de validar: si falla, no se gasta un id
        self._identificador = CitaMedica._contador
        self._profesional = profesional.strip()
        self._especialidad = especialidad.strip()
        self._fecha_hora = fecha_hora

    def get_identificador(self):
        return self._identificador

    def get_fecha_hora(self):
        return self._fecha_hora

    def __str__(self):
        return (f"Cita {self._identificador} [{self._fecha_hora.strftime(FORMATO_SALIDA)}] "
                f"{self._profesional} ({self._especialidad})")

    def __eq__(self, otra):
        if self is otra:
            return True
        if not isinstance(otra, CitaMedica):
            return False
        return self._identificador == otra._identificador

    def compare_to(self, otra):
        if self._fecha_hora < otra._fecha_hora:
            return -1
        if self._fecha_hora > otra._fecha_hora:
            return 1
        return self._identificador - otra._identificador     # desempate por id

    def __lt__(self, otra):
        return self.compare_to(otra) < 0


class FormatoCitaError(Exception):
    pass


class CitaParser:

    @staticmethod
    def parse(linea):
        partes = linea.split(";")
        if len(partes) != 4 or partes[0] != "CITA":
            raise FormatoCitaError(f"formato incorrecto: {linea}")
        try:
            fecha_hora = datetime.strptime(partes[3].strip(), FORMATO_ENTRADA)
        except ValueError:
            raise FormatoCitaError(f"fecha no válida: {partes[3]}")
        try:
            return CitaMedica(partes[1], partes[2], fecha_hora)
        except ValueError as e:          # lo que lanza el constructor al validar
            raise FormatoCitaError(str(e))


class Agenda:

    def __init__(self, capacidad):
        self._citas = [None] * capacidad
        self._num_citas = 0

    def agregar(self, cita):
        if self._num_citas == len(self._citas):
            return False
        for i in range(self._num_citas):
            if self._citas[i] == cita:
                return False
        self._citas[self._num_citas] = cita
        self._num_citas += 1
        return True

    def ordenar(self):                 # inserción
        for i in range(1, self._num_citas):
            actual = self._citas[i]
            j = i - 1
            while j >= 0 and self._citas[j].compare_to(actual) > 0:
                self._citas[j + 1] = self._citas[j]
                j -= 1
            self._citas[j + 1] = actual

    def mostrar(self):
        for i in range(self._num_citas):
            print(self._citas[i])


DATOS = [
    "CITA;Dra. Ruiz;Cardiología;2027-02-12 10:30",
    "CITA;Dr. Pérez;Traumatología;2027-02-10 09:00",
    "CITA;Dra. Gómez;;2027-02-11 12:00",
    "CITA;Dr. Sanz;Dermatología;2027-02-12 10:30",
    "VISITA;Dr. López;Pediatría;2027-02-09 08:30",
    "CITA;Dra. Ruiz;Cardiología;2027-02-31 11:00",
    "CITA;Dr. Pérez;Traumatología;2027-02-09 13:00",
]


def main():
    agenda = Agenda(10)
    for linea in DATOS:
        try:
            agenda.agregar(CitaParser.parse(linea))
        except FormatoCitaError as e:
            print("Línea ignorada ->", e)
    print("--- Citas cargadas ---")
    agenda.mostrar()
    agenda.ordenar()
    print("--- Citas ordenadas ---")
    agenda.mostrar()


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 2.1: contador de clase (`CitaMedica._contador`), validar **antes** de dar el id, `__str__` con `strftime("%d/%m/%Y %H:%M")`, `__eq__` con `isinstance`.
- 2.2: criterio doble y el desempate por id; `compare_to` devuelve un entero, no un booleano.
- 2.3: `class FormatoCitaError(Exception)`, `split(";")`, comprobar longitud y etiqueta, convertir el `ValueError` de `strptime` y del constructor en la excepción propia, inserción correcta y el `try/except` **dentro** del bucle del `main`.

**Equivalencias con Java**: `ValueError` hace de `IllegalArgumentException`, `raise` de `throw`, `try/except` de `try/catch`, `__str__` de `toString`, `__eq__` de `equals`, y `compare_to` (o `__lt__`) de `Comparable`.

</details>
