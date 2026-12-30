# Herencia y clases contenedoras

Cómo hacer una clase abstracta con sus subclases, y una clase que guarda un array de objetos, como `Agenda`.

## Herencia
```java
public abstract class CitaMedica {
    private LocalDateTime fechaHora;

    public CitaMedica(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    public LocalDateTime getFechaHora() { return fechaHora; }

    public abstract String generarRecordatorio();      // sin cuerpo: lo escribe cada subclase
}

public class CitaPresencial extends CitaMedica {
    private String ubicacion;

    public CitaPresencial(LocalDateTime fechaHora, String ubicacion) {
        super(fechaHora);                              // siempre la primera línea
        this.ubicacion = ubicacion;
    }
    @Override
    public String generarRecordatorio() {
        return "Llegue a las " + getFechaHora().minusMinutes(15) + " a " + ubicacion;
    }
}
```
Claves:
- `extends` = "es un"; `super(...)` debe ser la primera línea del constructor; `@Override`.
- `protected` permite que las subclases accedan al atributo.
- **Clase abstracta**: no se puede instanciar y puede tener métodos `abstract` sin cuerpo.
- **Interfaz** (`interface Prestable { void prestar(); }`): la clase hace `implements`. `Comparable` es una interfaz.
- **Polimorfismo**: `CitaMedica c = new CitaPresencial(...);` → al llamar a `c.generarRecordatorio()` se ejecuta el método del hijo.
- `instanceof` y *cast*: `if (c instanceof CitaPresencial p) { … }` (Java 16+) o `((CitaPresencial) c).getUbicacion()`.

## Composición: una `Agenda` tiene `CitaMedica[]`
"Parte-todo fuerte": el todo crea y guarda las partes en su interior.

## Clase contenedora: array + contador
```java
public class Agenda {
    private String nombre;
    private CitaMedica[] citas;
    private int contador;           // cuántas posiciones están ocupadas

    public Agenda(String nombre, int capacidadMaxima) {
        this.nombre = nombre;
        this.citas = new CitaMedica[capacidadMaxima];
        this.contador = 0;
    }

    public void agregarCita(CitaMedica c) {
        if (contador < citas.length) {
            citas[contador] = c;
            contador++;
        } else {
            System.out.println("Agenda llena");      // o lanzar una excepción
        }
    }

    public void mostrarCitas() {
        for (int i = 0; i < contador; i++)      // hasta contador, NO hasta length
            System.out.println(citas[i]);
    }

    public boolean contiene(CitaMedica c) {             // usa equals
        for (int i = 0; i < contador; i++)
            if (citas[i].equals(c)) return true;
        return false;
    }

    public void eliminar(int pos) {                  // desplazar a la izquierda
        for (int i = pos; i < contador - 1; i++) citas[i] = citas[i + 1];
        citas[--contador] = null;
    }
}
```

## Métodos de `Object` que conviene conocer
`toString()`, `equals(Object)`, `hashCode()` (si se sobrescribe `equals`, en teoría también `hashCode`), `getClass()`.
