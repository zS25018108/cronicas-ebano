package cronicas.combatientes;

/** Enemigo: pelea, pero NO tiene inventario ni equipo (por eso no hereda de Personaje). */
public abstract class Enemigo extends Combatiente {
    protected Enemigo(String nombre, int vidaMaxima, int nivel) {
        super(nombre, vidaMaxima, nivel);
    }
}
