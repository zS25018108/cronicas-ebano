package cronicas.objetos;

import cronicas.combatientes.Personaje;

/** Poción que restaura vida y se consume (se elimina del inventario) al usarse. */
public class Pocion extends Objeto {
    private final int vidaRestaurada;

    public Pocion(String nombre, int peso, int vidaRestaurada) {
        super(nombre, peso);
        this.vidaRestaurada = vidaRestaurada;
    }

    public int getVidaRestaurada() { return vidaRestaurada; }

    @Override
    public void usar(Personaje personaje) {
        personaje.curar(vidaRestaurada);          // nunca excede la vida máxima
        personaje.getInventario().quitar(this);   // se consume
    }
}
