package cronicas.combatientes;

/** Orco: ataque = 8 + 2 × nivel. */
public class Orco extends Enemigo {
    public Orco(String nombre, int vidaMaxima, int nivel) { super(nombre, vidaMaxima, nivel); }

    @Override
    public int calcularAtaque() { return 8 + 2 * getNivel(); }
}
