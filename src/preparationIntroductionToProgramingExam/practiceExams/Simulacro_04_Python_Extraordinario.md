# Simulacro 4: convocatoria extraordinaria en Python

**Introducción a la Programación, Simulacro en Python, Duración: 2 horas, Sin apuntes ni ordenador**

> **Aviso (30/12/2026):** los profesores han dejado claro que la POO en Python no se trabaja (guion de la Sesión 08 y chuleta oficial). Haz aquí solo el ejercicio 1; para el 2, usa los simulacros [6](Simulacro_06_Java_Sesion10_Ordinario.md) y [7](Simulacro_07_Java_Sesion10_Extraordinario.md), en Java.

Mismo esquema que el examen de Java: **Ejercicio 1 (5 puntos): matrices** y **Ejercicio 2 (5 puntos): POO**.
Se centra en lo que la [predicción para 26/27](../resumeOfContentAndFormulas/ipCollegeClass/Analisis_Examenes_IP.md) ve más probable para un extraordinario y aún no ha caído:
- Ejercicio 1: **multiplicación de matrices** y **matriz simétrica** (sesiones 05 y 06, Tema 6).
- Ejercicio 2: **citas médicas con herencia**, clase abstracta, polimorfismo y un **parser que crea el subtipo según la línea** (escenario 3 de la predicción, como la sesión 10 de 25/26).

**Normas**: nada de `numpy`, `sort`, `sorted`, `sum`, `max`, `min` ni diccionarios. Las matrices son listas de listas creadas con su tamaño.

> Hazlo primero en papel y cronometrado. Las soluciones están al final de cada ejercicio, plegadas.

---

## Ejercicio 1 (5 puntos)

Escribe un programa **`matrices_app.py`** que trabaje con dos matrices cuadradas **A** y **B** de tamaño N×N, con una función para cada tarea.

**1. (1 punto)** Muestra el menú y lee la opción. Las opciones 2 y 3 necesitan haber ejecutado antes la opción 1. Si se escribe algo que no es un entero, se avisa y se vuelve a pedir.
```
--- Menú principal ---
1. Generar matrices A y B
2. Producto A x B
3. Simetría de A
4. Salir
Elige una opción:
```

**2. (1 punto)** *Generar.* Pide N, que debe estar entre **2 y 6** (si no, se vuelve a pedir). Crea A y B con números **aleatorios en [-5, 5]** y muéstralas con 5 caracteres por número (`f"{valor:5d}"`). Los números de los ejemplos son aleatorios: los tuyos serán otros.
```
Elige una opción: 1
Tamaño N de las matrices (2-6): 8
N debe estar entre 2 y 6.
Tamaño N de las matrices (2-6): 3
Matriz A:
    4   -1   -3
   -2    1    4
    4    4    1
Matriz B:
    3   -3   -1
    1   -5    5
    0   -2    0
```

**3. (1,5 puntos)** *Producto.* Calcula y muestra C = A × B, con `C[i][j] = Σk A[i][k] * B[k][j]`. Escribe la función para que sirva también con matrices no cuadradas (A de n×m y B de m×p).
```
Elige una opción: 2
A x B:
   11   -1   -9
   -5   -7    7
   16  -34   16
```

**4. (1,5 puntos)** *Simetría.* Una matriz es simétrica si `m[i][j] == m[j][i]` para todo i, j. Comprueba si A lo es **recorriendo solo la parte de encima de la diagonal** y parando en cuanto falle. Si no lo es, construye `S = A + Aᵀ` (`S[i][j] = A[i][j] + A[j][i]`), muéstrala y comprueba con la misma función que S sí es simétrica.
```
Elige una opción: 3
A no es simétrica.
S = A + A^T:
    8   -3    1
   -3    2    8
    1    8    2
¿S es simétrica? Sí
```

<details>
<summary>Ver solución del ejercicio 1</summary>

```python
import random


def leer_entero(mensaje):
    while True:
        try:
            return int(input(mensaje))
        except ValueError:
            print("Debe introducir un número entero.")


def generar_matriz(n, minimo, maximo):
    m = [[0] * n for _ in range(n)]
    for i in range(n):
        for j in range(n):
            m[i][j] = random.randint(minimo, maximo)
    return m


def mostrar_matriz(titulo, m):
    print(titulo)
    for fila in m:
        linea = ""
        for valor in fila:
            linea += f"{valor:5d}"
        print(linea)


def multiplicar(a, b):
    n = len(a)
    c = [[0] * len(b[0]) for _ in range(n)]
    for i in range(n):
        for j in range(len(b[0])):
            for k in range(len(b)):
                c[i][j] += a[i][k] * b[k][j]
    return c


def es_simetrica(m):
    for i in range(len(m) - 1):
        for j in range(i + 1, len(m)):
            if m[i][j] != m[j][i]:
                return False
    return True


def simetrizar(m):
    n = len(m)
    s = [[0] * n for _ in range(n)]
    for i in range(n):
        for j in range(n):
            s[i][j] = m[i][j] + m[j][i]
    return s


def main():
    a = b = None
    opcion = -1
    while opcion != 4:
        print("--- Menú principal ---")
        print("1. Generar matrices A y B")
        print("2. Producto A x B")
        print("3. Simetría de A")
        print("4. Salir")
        opcion = leer_entero("Elige una opción: ")
        if opcion == 1:
            n = leer_entero("Tamaño N de las matrices (2-6): ")
            while n < 2 or n > 6:
                print("N debe estar entre 2 y 6.")
                n = leer_entero("Tamaño N de las matrices (2-6): ")
            a = generar_matriz(n, -5, 5)
            b = generar_matriz(n, -5, 5)
            mostrar_matriz("Matriz A:", a)
            mostrar_matriz("Matriz B:", b)
        elif opcion in (2, 3) and a is None:
            print("Primero debes ejecutar la opción 1.")
        elif opcion == 2:
            mostrar_matriz("A x B:", multiplicar(a, b))
        elif opcion == 3:
            if es_simetrica(a):
                print("A es simétrica.")
            else:
                print("A no es simétrica.")
                s = simetrizar(a)
                mostrar_matriz("S = A + A^T:", s)
                print("¿S es simétrica?", "Sí" if es_simetrica(s) else "No")
        elif opcion == 4:
            print("¡Hasta luego!")
        else:
            print("Opción no válida.")


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 1.1: menú, control de «primero la opción 1» y lectura con `try/except ValueError`.
- 1.2: validar N en `[2, 6]`, `random.randint(-5, 5)` (incluye los extremos) y crear cada fila nueva: `[[0] * n for _ in range(n)]`, **no** `[[0] * n] * n`, que repite la misma fila.
- 1.3: triple bucle y dimensiones correctas: `len(a)` filas, `len(b[0])` columnas y `len(b)` sumandos.
- 1.4: `j` empieza en `i + 1`, se para al primer fallo y se reutiliza la función para S.

</details>

---

## Ejercicio 2 (5 puntos)

La clínica tiene citas **presenciales** y de **telemedicina**. Implementa en un módulo **`citas_herencia.py`** las clases del diagrama.

```
          CitaMedica (abstracta, ABC)
          -------------------------------------
          - _contador: int (de clase)
          - _identificador, _profesional,
            _especialidad, _fecha_hora
          -------------------------------------
          + __init__(profesional, especialidad, fecha_hora)
          + get_fecha_hora(), get_profesional()
          + obtener_canal(): str          {abstracto}
          + generar_recordatorio(): str   {abstracto}
          + __str__(), __eq__(otra), compare_to(otra)
                  ▲                         ▲
                  |                         |
   CitaPresencial                      CitaTelemedicina
   - _ubicacion: str                   - _plataforma: str

   CitaInvalidaError(Exception)     CitaParser: + parse(linea) (static)
   Agenda ◆── 0..* CitaMedica: _citas (tamaño fijo), _num_citas,
          agregar(cita), ordenar(), mostrar(), mostrar_recordatorios(dia)
```

**1. (1,5 puntos)** Implementa la clase abstracta `CitaMedica` (`from abc import ABC, abstractmethod`).
- Id con contador de clase. El constructor lanza `ValueError` si el profesional o la especialidad están vacíos.
- `__str__` devuelve `#1 12/02/2027 10:30 Dra. Ruiz (Cardiología) [Online: Teams]`: lo que va entre corchetes lo da `obtener_canal()`, que es **abstracto**.
- `__eq__` compara identificadores.
- `compare_to` ordena por **fecha y hora** y, si coinciden, por **nombre del profesional** (orden alfabético de cadenas).

**2. (1 punto)** Implementa las dos subclases, llamando al constructor de la superclase con `super().__init__(...)`:
- `CitaPresencial`: el canal es `Presencial: <ubicación>` y el recordatorio pide **llegar 15 minutos antes**: `Cita con Dr. Pérez en Consulta 4. Llega a las 08:45.`
- `CitaTelemedicina`: el canal es `Online: <plataforma>` y el recordatorio pide **conectarse 5 minutos antes**: `Videollamada con Dra. Ruiz por Teams. Conéctate a las 10:25.`
- Usa `timedelta(minutes=...)` para restar los minutos.

**3. (2,5 puntos)** Implementa:
- `CitaInvalidaError`, excepción propia.
- `CitaParser.parse(linea)` para líneas `"TIPO;profesional;especialidad;AAAA-MM-DD HH:MM;extra"`. Según el TIPO crea una `CitaPresencial` (`PRESENCIAL`, extra = ubicación) o una `CitaTelemedicina` (`TELE`, extra = plataforma). Lanza `CitaInvalidaError` si no hay 5 campos, si la fecha no es válida, si el tipo es desconocido o si el constructor rechaza los datos.
- `Agenda`, que ordena con el algoritmo de **selección** usando `compare_to`. `mostrar_recordatorios(dia)` muestra el recordatorio de las citas de ese día **sin preguntar de qué tipo es cada una** (polimorfismo).
- Un `main` que cargue esta lista, informe de las líneas erróneas, ordene, muestre la agenda y los recordatorios del 12/02/2027.

```python
DATOS = [
    "TELE;Dra. Ruiz;Cardiología;2027-02-12 10:30;Teams",
    "PRESENCIAL;Dr. Pérez;Traumatología;2027-02-12 09:00;Consulta 4",
    "PRESENCIAL;Dr. Sanz;Dermatología;2027-02-12 10:30;Consulta 1",
    "DOMICILIO;Dra. Gómez;Pediatría;2027-02-11 12:00;Calle Mayor 3",
    "TELE;Dr. López;Neurología;2027-02-11 17:00",
    "TELE;Dra. Martín;Psicología;12/02/2027 16:00;Zoom",
    "PRESENCIAL;Dra. Ruiz;Cardiología;2027-02-11 08:30;Consulta 2",
]
```
Salida esperada:
```
Línea ignorada -> tipo de cita desconocido: DOMICILIO
Línea ignorada -> se esperaban 5 campos: TELE;Dr. López;Neurología;2027-02-11 17:00
Línea ignorada -> fecha no válida: 12/02/2027 16:00
--- Agenda ordenada ---
#4 11/02/2027 08:30 Dra. Ruiz (Cardiología) [Presencial: Consulta 2]
#2 12/02/2027 09:00 Dr. Pérez (Traumatología) [Presencial: Consulta 4]
#3 12/02/2027 10:30 Dr. Sanz (Dermatología) [Presencial: Consulta 1]
#1 12/02/2027 10:30 Dra. Ruiz (Cardiología) [Online: Teams]
--- Recordatorios del 12/02/2027 ---
Cita con Dr. Pérez en Consulta 4. Llega a las 08:45.
Cita con Dr. Sanz en Consulta 1. Llega a las 10:15.
Videollamada con Dra. Ruiz por Teams. Conéctate a las 10:25.
```
Fíjate en dos detalles: las líneas erróneas no gastan identificador (la última cita es la #4), y a la misma hora `Dr. Sanz` va antes que `Dra. Ruiz` porque en la comparación de cadenas el espacio va antes que la `a`.

<details>
<summary>Ver solución del ejercicio 2</summary>

```python
from abc import ABC, abstractmethod
from datetime import datetime, timedelta

FORMATO_ENTRADA = "%Y-%m-%d %H:%M"
FORMATO_SALIDA = "%d/%m/%Y %H:%M"


class CitaMedica(ABC):
    _contador = 0

    def __init__(self, profesional, especialidad, fecha_hora):
        if profesional.strip() == "" or especialidad.strip() == "":
            raise ValueError("profesional y especialidad son obligatorios.")
        CitaMedica._contador += 1
        self._identificador = CitaMedica._contador
        self._profesional = profesional.strip()
        self._especialidad = especialidad.strip()
        self._fecha_hora = fecha_hora

    def get_fecha_hora(self):
        return self._fecha_hora

    def get_profesional(self):
        return self._profesional

    @abstractmethod
    def obtener_canal(self):
        pass

    @abstractmethod
    def generar_recordatorio(self):
        pass

    def __str__(self):
        return (f"#{self._identificador} {self._fecha_hora.strftime(FORMATO_SALIDA)} "
                f"{self._profesional} ({self._especialidad}) [{self.obtener_canal()}]")

    def __eq__(self, otra):
        return isinstance(otra, CitaMedica) and self._identificador == otra._identificador

    def compare_to(self, otra):
        if self._fecha_hora != otra._fecha_hora:
            return -1 if self._fecha_hora < otra._fecha_hora else 1
        if self._profesional < otra._profesional:      # desempate alfabético
            return -1
        if self._profesional > otra._profesional:
            return 1
        return 0


class CitaPresencial(CitaMedica):

    def __init__(self, profesional, especialidad, fecha_hora, ubicacion):
        super().__init__(profesional, especialidad, fecha_hora)
        self._ubicacion = ubicacion

    def obtener_canal(self):
        return "Presencial: " + self._ubicacion

    def generar_recordatorio(self):
        llegada = self.get_fecha_hora() - timedelta(minutes=15)
        return (f"Cita con {self.get_profesional()} en {self._ubicacion}. "
                f"Llega a las {llegada.strftime('%H:%M')}.")


class CitaTelemedicina(CitaMedica):

    def __init__(self, profesional, especialidad, fecha_hora, plataforma):
        super().__init__(profesional, especialidad, fecha_hora)
        self._plataforma = plataforma

    def obtener_canal(self):
        return "Online: " + self._plataforma

    def generar_recordatorio(self):
        conexion = self.get_fecha_hora() - timedelta(minutes=5)
        return (f"Videollamada con {self.get_profesional()} por {self._plataforma}. "
                f"Conéctate a las {conexion.strftime('%H:%M')}.")


class CitaInvalidaError(Exception):
    pass


class CitaParser:

    @staticmethod
    def parse(linea):
        partes = linea.split(";")
        if len(partes) != 5:
            raise CitaInvalidaError(f"se esperaban 5 campos: {linea}")
        tipo, profesional, especialidad, texto_fecha, extra = partes
        try:
            fecha_hora = datetime.strptime(texto_fecha, FORMATO_ENTRADA)
        except ValueError:
            raise CitaInvalidaError(f"fecha no válida: {texto_fecha}")
        try:
            if tipo == "PRESENCIAL":
                return CitaPresencial(profesional, especialidad, fecha_hora, extra)
            if tipo == "TELE":
                return CitaTelemedicina(profesional, especialidad, fecha_hora, extra)
        except ValueError as e:
            raise CitaInvalidaError(str(e))
        raise CitaInvalidaError(f"tipo de cita desconocido: {tipo}")


class Agenda:

    def __init__(self, capacidad):
        self._citas = [None] * capacidad
        self._num_citas = 0

    def agregar(self, cita):
        if self._num_citas == len(self._citas):
            return False
        self._citas[self._num_citas] = cita
        self._num_citas += 1
        return True

    def ordenar(self):                 # selección
        for i in range(self._num_citas - 1):
            minimo = i
            for j in range(i + 1, self._num_citas):
                if self._citas[j].compare_to(self._citas[minimo]) < 0:
                    minimo = j
            if minimo != i:
                self._citas[i], self._citas[minimo] = self._citas[minimo], self._citas[i]

    def mostrar(self):
        for i in range(self._num_citas):
            print(self._citas[i])

    def mostrar_recordatorios(self, dia):
        for i in range(self._num_citas):
            if self._citas[i].get_fecha_hora().date() == dia:
                print(self._citas[i].generar_recordatorio())     # polimorfismo


DATOS = [
    "TELE;Dra. Ruiz;Cardiología;2027-02-12 10:30;Teams",
    "PRESENCIAL;Dr. Pérez;Traumatología;2027-02-12 09:00;Consulta 4",
    "PRESENCIAL;Dr. Sanz;Dermatología;2027-02-12 10:30;Consulta 1",
    "DOMICILIO;Dra. Gómez;Pediatría;2027-02-11 12:00;Calle Mayor 3",
    "TELE;Dr. López;Neurología;2027-02-11 17:00",
    "TELE;Dra. Martín;Psicología;12/02/2027 16:00;Zoom",
    "PRESENCIAL;Dra. Ruiz;Cardiología;2027-02-11 08:30;Consulta 2",
]


def main():
    agenda = Agenda(10)
    for linea in DATOS:
        try:
            agenda.agregar(CitaParser.parse(linea))
        except CitaInvalidaError as e:
            print("Línea ignorada ->", e)
    agenda.ordenar()
    print("--- Agenda ordenada ---")
    agenda.mostrar()
    print("--- Recordatorios del 12/02/2027 ---")
    agenda.mostrar_recordatorios(datetime(2027, 2, 12).date())


if __name__ == "__main__":
    main()
```

**Criterios de corrección orientativos**
- 2.1: `class CitaMedica(ABC)` con `@abstractmethod`; `__str__` llama al método abstracto (lo resuelve cada subclase); `compare_to` con criterio doble.
- 2.2: `super().__init__(...)` en las dos subclases, `timedelta` y `strftime("%H:%M")`.
- 2.3: el parser **elige la subclase** según el prefijo, la excepción propia envuelve los `ValueError`, selección correcta y polimorfismo en `mostrar_recordatorios` (sin `isinstance`).

**Equivalencias con Java**: `ABC` + `@abstractmethod` es `abstract`, `super().__init__(...)` es `super(...)`, `timedelta(minutes=15)` es `minusMinutes(15)`.

</details>
