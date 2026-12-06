package cronicas.objetos;

import cronicas.combatientes.Personaje;

/** Arma con daño base. Al usarla, el personaje la equipa y su daño se suma a sus ataques. */
public class Arma extends Objeto {
    private final int danoBase;

    public Arma(String nombre, int peso, int danoBase) {
        super(nombre, peso);
        this.danoBase = danoBase;
    }

    public int getDanoBase() { return danoBase; }

    @Override
    public void usar(Personaje personaje) {
        personaje.equipar(this);
    }
}
