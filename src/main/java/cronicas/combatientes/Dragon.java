package cronicas.combatientes;

/** Dragón: ataque = 20 + 3 × nivel (siempre mayor que el del Orco del mismo nivel). */
public class Dragon extends Enemigo {
    public Dragon(String nombre, int vidaMaxima, int nivel) { super(nombre, vidaMaxima, nivel); }

    @Override
    public int calcularAtaque() { return 20 + 3 * getNivel(); }
}
