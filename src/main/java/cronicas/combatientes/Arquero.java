package cronicas.combatientes;

/** Arquero: ataque = punteria + nivel; gasta 1 flecha; sin flechas, ataque 0. */
public class Arquero extends Personaje {
    private final int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int punteria, int flechas, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel, capacidadInventario);
        this.punteria = punteria;
        this.flechas = flechas;
    }

    public int getFlechas() { return flechas; }

    @Override
    public int calcularAtaque() {
        if (flechas <= 0) return 0;
        flechas--;
        return punteria + getNivel();
    }
}
