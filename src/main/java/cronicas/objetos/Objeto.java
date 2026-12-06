package cronicas.objetos;

import cronicas.combatientes.Personaje;

/** Objeto genérico que puede guardarse en un inventario. Cada subtipo define cómo se usa. */
public abstract class Objeto {
    private final String nombre;
    private final int peso;

    protected Objeto(String nombre, int peso) {
        if (peso < 0) throw new IllegalArgumentException("El peso no puede ser negativo");
        this.nombre = nombre;
        this.peso = peso;
    }

    public String getNombre() { return nombre; }
    public int getPeso() { return peso; }

    /** Usa el objeto sobre un personaje (polimorfismo: cada subtipo hace algo distinto). */
    public abstract void usar(Personaje personaje);

    @Override
    public String toString() { return nombre + " (peso " + peso + ")"; }
}
