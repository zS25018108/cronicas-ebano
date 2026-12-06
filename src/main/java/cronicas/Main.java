package cronicas;

import cronicas.combatientes.*;
import cronicas.mundo.*;
import cronicas.objetos.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        titulo("1. Personajes, objetos e inventarios");
        Guerrero guerrero = new Guerrero("Aragorn", 80, 3, 15, 20);
        Mago mago = new Mago("Gandalf", 60, 3, 12, 50, 5);
        Arquero arquero = new Arquero("Legolas", 70, 3, 14, 10, 15);

        Arma espada = new Arma("Espada de hierro", 8, 5);
        Pocion pocionA = new Pocion("Poción menor A", 1, 20);
        Pocion pocionB = new Pocion("Poción menor B", 1, 20);
        guerrero.getInventario().agregar(List.of(espada, pocionA, pocionB)); // sobrecarga con lista
        mago.getInventario().agregar(new Arma("Báculo", 2, 3));              // sobrecarga con objeto
        arquero.getInventario().agregar(new Arma("Arco largo", 4, 4));
        System.out.println("Inventario de " + guerrero.getNombre() + ": " + guerrero.getInventario().listar());
        System.out.println("Peso: " + guerrero.getInventario().getPesoActual() + "/" + guerrero.getInventario().getCapacidadMaxima());

        try {
            mago.getInventario().agregar(new Arma("Armadura pesada", 30, 0));
        } catch (CapacidadExcedidaException e) {
            System.out.println("[Excepción capturada] " + e.getMessage());
        }

        titulo("2. Equipo y mazmorra");
        Equipo equipo = new Equipo();
        equipo.agregar(guerrero);
        equipo.agregar(mago);
        equipo.agregar(arquero);
        System.out.println("Equipo formado: " + equipo.getMiembros());
        try {
            equipo.agregar(new Guerrero("Intruso", 50, 1, 5, 10));
        } catch (EquipoLlenoException e) {
            System.out.println("[Excepción capturada] " + e.getMessage());
        }
        Mazmorra mazmorra = new Mazmorra(equipo, List.of(new Orco("Orco Azog", 60, 2), new Dragon("Dragón Smaug", 150, 5)));

        titulo("3. Combate por rondas");
        while (!mazmorra.haTerminado()) {
            mazmorra.ejecutarRonda();
            System.out.println("-- Fin de ronda " + mazmorra.getRonda() + ": " + equipo.getMiembros());
            if (mazmorra.getRonda() == 2 && guerrero.estaVivo()) {
                System.out.println(">> " + guerrero.getNombre() + " usa " + pocionA.getNombre());
                guerrero.usarObjeto(pocionA);
                System.out.println("   Vida: " + guerrero + " | inventario: " + guerrero.getInventario().listar());
            }
        }
        System.out.println("¡La mazmorra terminó en la ronda " + mazmorra.getRonda() + "!");

        titulo("4. Eliminación: inventario y suelo");
        System.out.println(guerrero.getNombre() + " vivo? " + guerrero.estaVivo() + " | tiene inventario? " + guerrero.tieneInventario());
        System.out.println("Objetos en el suelo: " + mazmorra.getSuelo().getObjetos());

        titulo("5. Disolución del equipo");
        mazmorra.finalizar();
        for (Personaje p : List.of(guerrero, mago, arquero)) {
            System.out.println(p + " | equipo: " + (p.getEquipo() == null ? "ninguno" : "sí") + " | vivo: " + p.estaVivo());
        }
        Equipo nuevo = new Equipo();
        for (Personaje p : List.of(mago, arquero)) if (p.estaVivo()) nuevo.agregar(p);
        System.out.println("Sobrevivientes en un equipo nuevo: " + nuevo.getMiembros());

        titulo("6. Historial completo");
        for (RegistroCombate r : mazmorra.getHistorial()) System.out.println(r);
    }

    private static void titulo(String t) { System.out.println("\n=== " + t + " ==="); }
}
