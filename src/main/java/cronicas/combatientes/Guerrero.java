package cronicas.combatientes;

/** Guerrero: ataque = fuerza + 2 × nivel. */
public class Guerrero extends Personaje {
    private final int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int fuerza, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.fuerza = fuerza;
    }

    @Override
    public int calcularAtaque() { return fuerza + 2 * getNivel(); }
}
