package cronicas.mundo;

import cronicas.combatientes.Combatiente;
import cronicas.combatientes.Enemigo;
import cronicas.combatientes.Personaje;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Mazmorra: combate por rondas entre un Equipo y una lista de Enemigos y guarda el historial. */
public class Mazmorra {
    private final Equipo equipo;
    private final List<Enemigo> enemigos;
    private final Suelo suelo = new Suelo();
    private final List<RegistroCombate> historial = new ArrayList<>();
    private int ronda = 0;

    public Mazmorra(Equipo equipo, List<Enemigo> enemigos) {
        this.equipo = equipo;
        this.enemigos = new ArrayList<>(enemigos);
    }

    public Suelo getSuelo() { return suelo; }
    public int getRonda() { return ronda; }

    /** Historial como lista de solo lectura. */
    public List<RegistroCombate> getHistorial() { return Collections.unmodifiableList(historial); }

    public boolean haTerminado() {
        return !equipo.estaVivo() || todosMuertos(enemigos);
    }

    /** Ejecuta una ronda: primero atacan los personajes y luego los enemigos vivos. */
    public void ejecutarRonda() {
        if (haTerminado()) return;
        ronda++;
        for (Personaje p : new ArrayList<>(equipo.getMiembros())) {
            if (p.estaVivo()) atacarYRegistrar(p, primerVivo(enemigos));
        }
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) atacarYRegistrar(e, primerVivo(equipo.getMiembros()));
        }
    }

    /** Ejecuta rondas hasta terminar (con tope de seguridad) y disuelve el equipo. */
    public void ejecutar() {
        int tope = 1000;
        while (!haTerminado() && tope-- > 0) ejecutarRonda();
        finalizar();
    }

    /** Disuelve el equipo sin eliminar a los personajes. */
    public void finalizar() { equipo.disolver(); }

    // Todo vía Combatiente: no hay instanceof ni casting (polimorfismo).
    private void atacarYRegistrar(Combatiente atacante, Combatiente objetivo) {
        if (objetivo == null) return;
        int dano = atacante.atacar(objetivo);
        historial.add(new RegistroCombate(ronda, atacante.getNombre(), objetivo.getNombre(), dano));
        if (!objetivo.estaVivo()) suelo.depositar(objetivo.soltarPertenencias());
    }

    private static Combatiente primerVivo(List<? extends Combatiente> lista) {
        for (Combatiente c : lista) if (c.estaVivo()) return c;
        return null;
    }

    private static boolean todosMuertos(List<? extends Combatiente> lista) {
        return primerVivo(lista) == null;
    }
}
