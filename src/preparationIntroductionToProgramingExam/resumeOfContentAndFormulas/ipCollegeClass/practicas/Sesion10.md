# Sesión 10 Array incompleto, polimorfismo y parseo de datos

La última práctica del curso y **la que más probabilidades tiene de convertirse en el ejercicio 2 del examen** (así fue en 24/25 y en 25/26). Junta la herencia de la [Sesión 08](Sesion08.md) (citas v3) con el `Comparable`, la ordenación y las validaciones de la [Sesión 09](Sesion09.md), y añade dos cosas nuevas: la agenda como **array incompleto** y el **parser con excepción comprobada**. Solo Java.

Paquete `org.ip2027.sesion10`: `Agenda`, `AgendaApp`, `CitaMedica`, `CitaPresencial`, `CitaTelemedicina`, `CitasApp`, `CitaParser`, `FuenteDeDatos` y `ParseException`.

> Entra en la **tercera entrega** (sesiones 07 a 10), que hay que superar para aprobar la asignatura.

## Qué cambia respecto a la Agenda de la sesión 08

| | Sesión 08 (v2, v3) | Sesión 10 |
|---|---|---|
| Array | lleno desde el constructor | **vacío**, capacidad `maxCitas` |
| Altas | no se permiten | `agregarCita` en la primera posición libre |
| Bajas | **lógica**: `activa = false` | **física**: se desplaza y se compacta |
| Recorridos | hasta `citas.length` | hasta **`contador`** |
| Repetidos | no se miran | no se añade una cita que ya esté |

## Array incompleto: array + contador
`contador` cumple dos papeles a la vez: cuántas citas hay y **cuál es la primera posición libre**. Entre `contador` y `length - 1` solo hay `null`.
```java
public class Agenda {
    private String nombre;
    private CitaMedica[] citas;
    private int contador;

    public Agenda(String nombre, int maxCitas) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("El nombre no puede estar vacío.");
        if (maxCitas <= 0) throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        this.nombre = nombre;
        this.citas = new CitaMedica[maxCitas];
        this.contador = 0;
    }
    public boolean agregarCita(CitaMedica cita) {
        if (contador == citas.length) return false;                              // llena
        for (int i = 0; i < contador; i++) if (citas[i].equals(cita)) return false;  // repetida
        citas[contador++] = cita;
        return true;
    }
    public CitaMedica buscarCita(int identificador) {
        for (int i = 0; i < contador; i++) if (citas[i].getIdentificador() == identificador) return citas[i];
        return null;
    }
}
```

**Eliminar compactando**
```java
public boolean eliminarCita(int identificador) {
    for (int i = 0; i < contador; i++) {
        if (citas[i].getIdentificador() == identificador) {
            for (int j = i; j < contador - 1; j++) citas[j] = citas[j + 1];   // desplazar a la izquierda
            citas[contador - 1] = null;                                       // limpiar la última ocupada
            contador--;
            return true;
        }
    }
    return false;
}
```
En papel, dibuja el array antes y después: `[101, 102, 103, 104, null]`, contador 4, al eliminar la 102 queda `[101, 103, 104, null, null]`, contador 3.

En clase se vio el mismo patrón con `SesionPresencial` y un array de `Persona` (`tema06/arrayincompleto`): `agregarAsistente`, `buscarAsistente` (devuelve la posición o `-1`) y `eliminarAsistente`.

**Ordenar y sumar**, siempre hasta `contador`:
```java
public void ordenarPorFecha() {                       // inserción, sin Arrays.sort()
    for (int i = 1; i < contador; i++) {
        CitaMedica aux = citas[i];
        int j = i - 1;
        while (j >= 0 && citas[j].compareTo(aux) > 0) { citas[j + 1] = citas[j]; j--; }
        citas[j + 1] = aux;
    }
}
public String obtenerDuracionTotal() {                // HH:mm
    int total = 0;
    for (int i = 0; i < contador; i++) total += citas[i].getDuracionMinutos();
    return String.format("%02d:%02d", total / 60, total % 60);
}
```

## Polimorfismo
`mostrarRecordatorios()` recorre `CitaMedica[]` y llama a `generarRecordatorio()` y `obtenerCanalAtencion()`: se ejecuta la versión de `CitaPresencial` (15 minutos antes) o de `CitaTelemedicina` (5 minutos antes) según el objeto real, sin `instanceof`.

## Parser y excepción comprobada
Formato: `"TIPO;PROFESIONAL;ESPECIALIDAD;FECHA_HORA;DURACION;DATO_ESPECIFICO"`, 6 campos.
```java
public class ParseException extends Exception {                 // comprobada: obliga a try-catch o throws
    public ParseException(String message) { super(message); }
}

public final class CitaParser {
    private CitaParser() { }                                    // clase de utilidad: no se instancia

    public static CitaMedica parse(String lineaDeDatos) throws ParseException {
        if (lineaDeDatos == null || lineaDeDatos.isEmpty()) throw new ParseException("Línea vacía.");
        String[] campos = lineaDeDatos.split(";", -1);          // -1: conserva los campos vacíos del final
        if (campos.length != 6)
            throw new ParseException("Número de campos incorrecto. Se esperaban 6, se encontraron " + campos.length + ".");
        LocalDateTime fechaHora;
        int duracion;
        try {
            fechaHora = LocalDateTime.parse(campos[3], CitaMedica.FORMATO_FECHA_HORA);
        } catch (DateTimeParseException e) {
            throw new ParseException("Formato de fecha y hora inválido: '" + campos[3] + "'.");
        }
        try {
            duracion = Integer.parseInt(campos[4]);
        } catch (NumberFormatException e) {
            throw new ParseException("Error de formato numérico en la duración: '" + campos[4] + "'.");
        }
        try {
            if (campos[0].equalsIgnoreCase("PRESENCIAL"))
                return new CitaPresencial(campos[1], campos[2], fechaHora, duracion, campos[5]);
            if (campos[0].equalsIgnoreCase("TELEMEDICINA"))
                return new CitaTelemedicina(campos[1], campos[2], fechaHora, duracion, campos[5]);
        } catch (IllegalArgumentException e) {                  // validaciones de los constructores
            throw new ParseException("Datos de cita no válidos: " + e.getMessage());
        }
        throw new ParseException("Tipo de cita desconocido: '" + campos[0] + "'.");
    }
}
```
La idea es **traducir**: tres excepciones distintas (`DateTimeParseException`, `NumberFormatException`, `IllegalArgumentException`) salen todas como una sola `ParseException` con un mensaje útil.

**Cargar sin que un error lo pare todo**: el `try-catch` va dentro del bucle.
```java
String[] lineas = FuenteDeDatos.DATOS_CITAS;
for (int i = 0; i < lineas.length; i++) {
    try {
        CitaMedica cita = CitaParser.parse(lineas[i]);
        if (agenda.agregarCita(cita)) System.out.println("Cita añadida a la agenda: #" + cita.getIdentificador());
    } catch (ParseException e) {
        System.out.println("ADVERTENCIA: No se pudo cargar la línea " + (i + 1) + ". Razón: " + e.getMessage());
    }
}
```

## Los 7 errores de `FuenteDeDatos`
| Línea | Qué falla | Quién lo detecta |
|---|---|---|
| 9 | duración `veinte` | `Integer.parseInt` |
| 10 | tipo `DOMICILIO` | el último `throw` |
| 11 y 15 | faltan campos | `campos.length != 6` |
| 12 | duración `-15` | validación del constructor |
| 13 | fecha `2027-99-99 10:00` | `LocalDateTime.parse` |
| 14 | profesional en blanco | validación del constructor (`trim().isEmpty()`) |

## AgendaApp
Menú: añadir presencial, añadir telemedicina, mostrar, ordenar, recordatorios, eliminar (enseña la cita con `toString()` y pide confirmación `s/n`) y cargar datos iniciales. Si la agenda está llena, avisa **antes** de pedir los datos.

## Detalles que confunden
- El enunciado pide no añadir citas repetidas, pero si `equals` compara el identificador autoincremental, dos citas creadas por separado **nunca** son iguales. Para detectar duplicados de verdad hay que comparar los datos (por ejemplo, profesional y fecha). En el examen, lee bien qué dice de `equals`.
- `NumberFormatException` es subclase de `IllegalArgumentException`: si están en el mismo `try`, la específica va primero, o no compila.
- `java.text.ParseException` existe en Java. Aquí se usa la **propia**: no importes la otra.

## Para practicar
- [Simulacro 6](../../../practiceExams/Simulacro_06_Java_Sesion10_Ordinario.md): esta sesión en formato de examen ordinario.
- [Simulacro 7](../../../practiceExams/Simulacro_07_Java_Sesion10_Extraordinario.md): con herencia y polimorfismo.
- Liang: 10.9 The Course class (array dentro de una clase, añadiendo el método para eliminar), 12.5 IllegalTriangleException y 12.8 / 12.9 HexFormatException y BinaryFormatException. Lista completa en la [selección de ejercicios del libro](../../../Notes/Seleccion_Ejercicios_Libro_Java.md).
