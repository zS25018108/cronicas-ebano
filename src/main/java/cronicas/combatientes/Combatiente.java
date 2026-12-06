package cronicas.combatientes;

import cronicas.objetos.Objeto;
import java.util.Collections;
import java.util.List;

/**
 * Superclase abstracta de todo lo que pelea (Personaje y Enemigo).
 * Criterio de herencia: relación "es un" + estado y comportamiento comunes
 * (nombre, vida, nivel, recibir daño, atacar). Lo que cambia es CÓMO se calcula el ataque.
 */
public abstract class Combatiente {
    private final String nombre;
    private int vidaActual;
    private final int vidaMaxima;
    private final int nivel;

    protected Combatiente(String nombre, int vidaMaxima, int nivel) {
        if (vidaMaxima <= 0) throw new IllegalArgumentException("La vida máxima debe ser positiva");
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public String getNombre() { return nombre; }
    public int getVidaActual() { return vidaActual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getNivel() { return nivel; }

    /** Cada subtipo define su fórmula de ataque (método abstracto). */
    public abstract int calcularAtaque();

    /** La vida nunca baja de 0. */
    public void recibirDano(int dano) {
        if (dano < 0) throw new IllegalArgumentException("El daño no puede ser negativo");
        vidaActual = Math.max(0, vidaActual - dano);
    }

    /** La vida nunca supera la vida máxima. */
    public void curar(int cantidad) {
        if (cantidad < 0) throw new IllegalArgumentException("La curación no puede ser negativa");
        vidaActual = Math.min(vidaMaxima, vidaActual + cantidad);
    }

    public boolean estaVivo() { return vidaActual > 0; }

    /** Daño extra por equipo; por defecto ninguno (Personaje lo redefine con su arma). */
    protected int bonusDeEquipo() { return 0; }

    /**
     * Sobrecarga 1: ataca sin bonus. Devuelve el daño causado.
     * Si el ataque base es 0 (sin maná/flechas) no hay ataque.
     */
    public int atacar(Combatiente objetivo) {
        return atacar(objetivo, 0);
    }

    /** Sobrecarga 2: ataca con un bonus extra (p. ej. un crítico). Devuelve el daño causado. */
    public int atacar(Combatiente objetivo, int bonus) {
        int base = calcularAtaque();
        if (base == 0) return 0;
        int dano = base + bonusDeEquipo() + bonus;
        objetivo.recibirDano(dano);
        return dano;
    }

    /** Lo que suelta al ser eliminado. Por defecto nada; Personaje suelta su inventario. */
    public List<Objeto> soltarPertenencias() { return Collections.emptyList(); }

    @Override
    public String toString() { return nombre + " [" + vidaActual + "/" + vidaMaxima + "]"; }
}
