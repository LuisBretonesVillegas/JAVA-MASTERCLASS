# Sesión 08 · Object, clases, herencia y composición

La clase `Object` y sus métodos, y una agenda de citas médicas en tres versiones: clase con `Comparable` (v1), composición con array y baja lógica (v2) y herencia abstracta con polimorfismo (v3). Solo Java, con diagramas UML en PlantUML. Teoría asociada: [Tema 5](../teoria/Tema05.md). Es lo más parecido al **ejercicio 2 del examen**.

Paquetes `org.ip2027.sesion08`, `...sesion08.citas_v1`, `citas_v2`, `citas_v3`.

## FuncionalidadObject y FuncionalidadMiObjeto
Menú que muestra `toString`, `equals`, `hashCode`, `getClass` e `instanceof`:
- Con `Object` sin sobrescribir: `toString` → `java.lang.Object@4aa298b7`, `equals` compara referencias, cada objeto tiene su hash.
- `MiObjeto(String descripcion)` sobrescribe con `@Override` `toString` (`MiObjeto [descripcion=...]`), `equals` (misma descripción) y `hashCode` (coherente con `equals`). `getClass()` → `org.ip2027.sesion08.MiObjeto`.
- **Sobrescritura (override)**: misma firma que en la superclase, `@Override`. No confundir con **sobrecarga** (mismo nombre, distintos parámetros).

## v1 · CitaMedica + Comparable
```java
public class CitaMedica implements Comparable<CitaMedica> {
    private static int contadorCitas = 0;       // de clase: genera los ids
    private final int identificador;            // sin setter
    private String profesional, especialidad;
    private LocalDateTime fechaHora;

    public CitaMedica(String profesional, String especialidad, LocalDateTime fechaHora) {
        // validar datos...
        this.identificador = ++contadorCitas;   // 1, 2, 3...
        this.profesional = profesional; this.especialidad = especialidad; this.fechaHora = fechaHora;
    }
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return identificador == ((CitaMedica) o).identificador;
    }
    @Override public int hashCode() { return Integer.hashCode(identificador); }
    @Override public int compareTo(CitaMedica otra) {
        int c = fechaHora.compareTo(otra.fechaHora);
        return c != 0 ? c : identificador - otra.identificador;   // desempate por id
    }
}
```
- `LocalDateTime.of(2027, 2, 12, 10, 30)`.
- `==` compara referencias; `equals` aplica la regla de la clase (aquí el id). Dos citas con los mismos datos pero creadas por separado **no** son iguales (ids distintos).
- `DatosCitas.crearCitas()` (se da hecha) devuelve el array de prueba.

## v2 · Agenda con array (composición) y baja lógica
- `CitaMedica` añade `boolean activa = true` (`isActiva`, `setActiva`) y `toString` con `dd/MM/yyyy HH:mm`.
- `DatosCitas.crearCitas(int cantidad)`: array **lleno**, profesionales/especialidades aleatorios, días 8-12 de febrero de 2027, horas 9-13, minutos 0 o 30.
- `Agenda` tiene `private CitaMedica[] citas` creado en el constructor con `DatosCitas.crearCitas(cantidad)` (`cantidad > 0`). No se añaden ni se quitan citas.

| Método de `Agenda` | Qué hace |
|---|---|
| `CitaMedica buscarCita(int id)` | búsqueda secuencial; `null` si no está |
| `boolean eliminarCita(int id)` | **baja lógica**: `setActiva(false)`; avisa si no existe o ya estaba inactiva |
| `boolean modificarCita(int id, String prof, String esp, LocalDateTime fh)` | solo citas activas, con setters; el id no cambia |
| `void mostrarCitas()` | todas, en orden de inserción, con su estado |
| `void mostrarCitasEntre(LocalDateTime desde, LocalDateTime hasta)` | intervalo **inclusivo**: `!fh.isBefore(desde) && !fh.isAfter(hasta)` |

`AgendaApp`: la opción 1 crea la agenda una sola vez; cualquier otra opción antes avisa «Primero debes crear la agenda»; si `desde` es posterior a `hasta`, se vuelven a pedir ambos.

Baja lógica (soft delete): no se reorganiza el array, se conserva el historial y la baja es O(1); a cambio, al listar hay que distinguir activas e inactivas.

## v3 · Herencia y polimorfismo
```java
public abstract class CitaMedica {               // común: id, datos, activa, equals, hashCode
    public abstract void mostrarDetalles();
    public abstract String generarRecordatorio();
    public abstract String obtenerCanalAtencion();
}
public class CitaPresencial extends CitaMedica {   // + ubicacion
    public CitaPresencial(String p, String e, LocalDateTime fh, String ubicacion) { super(p, e, fh); this.ubicacion = ubicacion; }
    @Override public String generarRecordatorio() { return "... Se recomienda llegar a las " + formatear(getFechaHora().minusMinutes(15)); }
}
public class CitaTelemedicina extends CitaMedica { /* + plataforma; conectarse 5 min antes: minusMinutes(5) */ }
```
- El array sigue siendo `CitaMedica[]` y guarda objetos de los dos subtipos. Al recorrerlo, `cita.generarRecordatorio()` ejecuta la versión del tipo real (**ligadura dinámica**), sin preguntar con `instanceof`.
- `Agenda.mostrarRecordatoriosActivos()` solo para citas activas.
- Modificar conserva el subtipo y sus datos propios (ubicación/plataforma).

## UML y PlantUML
- Clase = caja con nombre / atributos / métodos; abstracta en *cursiva*.
- Visibilidad: `+` public, `-` private, `#` protected, `~` paquete.
- Relaciones: herencia `<|--` (es-un), realización de interfaz `<|..`, **composición** rombo relleno (`Agenda *-- CitaMedica`, 1 a 1..*), asociación con multiplicidad (`1`, `0..1`, `0..*`, `1..*`), dependencia `..>` (usa).
- PlantUML en Eclipse: *Help › Eclipse Marketplace* › PlantUML; vista *Window › Show View › PlantUML*; exportar a `diagramas/sesion08/*.svg|png`.

## Ejercicios extra (Liang)
10.9 The Course class (array dentro de una clase, como `Agenda`), 11.1 Triangle, 11.2 Person/Student/Employee (jerarquía, como las citas v3), 13.1 Triangle abstracta y 13.5 / 13.6 Comparable (como `CitaMedica.compareTo`). Lista completa por sesión en la [selección de ejercicios del libro](../../../Notes/Seleccion_Ejercicios_Libro_Java.md).
