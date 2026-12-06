package cronicas.combatientes;

import cronicas.mundo.Equipo;
import cronicas.objetos.Arma;
import cronicas.objetos.Inventario;
import cronicas.objetos.Objeto;
import java.util.List;

/** Personaje de un jugador. Crea su propio Inventario (composición) y puede pertenecer a un Equipo. */
public abstract class Personaje extends Combatiente {
    private Inventario inventario;   // null cuando el personaje es eliminado: "ya no existe"
    private Equipo equipo;           // asociación: puede ser null
    private Arma armaEquipada;

    protected Personaje(String nombre, int vidaMaxima, int nivel, int capacidadInventario) {
        super(nombre, vidaMaxima, nivel);
        this.inventario = new Inventario(capacidadInventario); // lo crea él mismo, no lo recibe
    }

    public boolean tieneInventario() { return inventario != null; }

    public Inventario getInventario() {
        if (inventario == null) throw new IllegalStateException(getNombre() + " fue eliminado: su inventario ya no existe");
        return inventario;
    }

    public Equipo getEquipo() { return equipo; }
    /** Lo invoca Equipo; no se debe llamar directamente. */
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    public void equipar(Arma arma) { this.armaEquipada = arma; }

    public void usarObjeto(Objeto objeto) { objeto.usar(this); }

    @Override
    protected int bonusDeEquipo() {
        return armaEquipada == null ? 0 : armaEquipada.getDanoBase();
    }

    /** Al morir, el inventario se destruye y sus objetos se devuelven para que caigan al suelo. */
    @Override
    public List<Objeto> soltarPertenencias() {
        if (inventario == null) return List.of();
        List<Objeto> objetos = inventario.vaciar();
        inventario = null;
        return objetos;
    }
}
