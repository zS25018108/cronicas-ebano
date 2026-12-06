package cronicas.combatientes;

/** Mago: ataque = 2 × poderMagico + nivel; gasta 10 de maná por hechizo; sin maná suficiente, ataque 0. */
public class Mago extends Personaje {
    public static final int COSTO_HECHIZO = 10;
    private final int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, int poderMagico, int mana, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    public int getMana() { return mana; }

    /** Calcular el ataque consume maná (lanzar el hechizo). */
    @Override
    public int calcularAtaque() {
        if (mana < COSTO_HECHIZO) return 0;
        mana -= COSTO_HECHIZO;
        return 2 * poderMagico + getNivel();
    }
}
