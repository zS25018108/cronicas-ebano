package cronicas.mundo;

import cronicas.combatientes.Personaje;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Equipo de hasta 3 personajes (agregación: los personajes existen sin el equipo).
 * Un personaje solo está en un equipo a la vez.
 */
public class Equipo {
    public static final int MAXIMO = 3;
    private final List<Personaje> miembros = new ArrayList<>();

    public void agregar(Personaje personaje) {
        if (miembros.contains(personaje)) return;
        if (miembros.size() >= MAXIMO) {
            throw new EquipoLlenoException("El equipo ya tiene " + MAXIMO + " personajes; se rechaza a " + personaje.getNombre());
        }
        Equipo anterior = personaje.getEquipo();
        if (anterior != null) anterior.miembros.remove(personaje); // cambia de equipo: deja el anterior
        miembros.add(personaje);
        personaje.setEquipo(this);
    }

    /** Disuelve el equipo: los personajes siguen existiendo, pero sin equipo. */
    public void disolver() {
        for (Personaje p : miembros) p.setEquipo(null);
        miembros.clear();
    }

    public List<Personaje> getMiembros() { return Collections.unmodifiableList(miembros); }

    public boolean estaVivo() {
        for (Personaje p : miembros) if (p.estaVivo()) return true;
        return false;
    }
}
