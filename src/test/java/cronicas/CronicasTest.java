package cronicas;

import static org.junit.jupiter.api.Assertions.*;

import cronicas.combatientes.*;
import cronicas.mundo.*;
import cronicas.objetos.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class CronicasTest {

    @Test
    void ataquesDeCadaSubtipo() {
        assertEquals(21, new Guerrero("G", 50, 3, 15, 10).calcularAtaque());   // 15 + 2*3
        assertEquals(27, new Mago("M", 50, 3, 12, 20, 10).calcularAtaque());   // 2*12 + 3
        assertEquals(17, new Arquero("A", 50, 3, 14, 5, 10).calcularAtaque()); // 14 + 3
    }

    @Test
    void magoSinManaYArqueroSinFlechasNoAtacan() {
        assertEquals(0, new Mago("M", 50, 3, 12, 5, 10).calcularAtaque());
        assertEquals(0, new Arquero("A", 50, 3, 14, 0, 10).calcularAtaque());
    }

    @Test
    void magoGastaManaYArqueroGastaFlechas() {
        Mago m = new Mago("M", 50, 1, 5, 20, 10);
        m.calcularAtaque();
        assertEquals(10, m.getMana());
        Arquero a = new Arquero("A", 50, 1, 5, 3, 10);
        a.calcularAtaque();
        assertEquals(2, a.getFlechas());
    }

    @Test
    void vidaNoBajaDeCeroNiSuperaMaximo() {
        Guerrero g = new Guerrero("G", 50, 1, 5, 10);
        g.recibirDano(999);
        assertEquals(0, g.getVidaActual());
        assertFalse(g.estaVivo());
        g.curar(999);
        assertEquals(50, g.getVidaActual());
    }

    @Test
    void pocionNoExcedeVidaMaximaYSeConsume() {
        Guerrero g = new Guerrero("G", 50, 1, 5, 10);
        Pocion p = new Pocion("P", 1, 100);
        g.getInventario().agregar(p);
        g.recibirDano(10);
        g.usarObjeto(p);
        assertEquals(50, g.getVidaActual());
        assertTrue(g.getInventario().listar().isEmpty());
    }

    @Test
    void inventarioRechazaObjetoQueExcedeCapacidad() {
        Inventario inv = new Inventario(5);
        inv.agregar(new Arma("A", 4, 1));
        CapacidadExcedidaException e = assertThrows(CapacidadExcedidaException.class,
                () -> inv.agregar(new Arma("B", 3, 1)));
        assertTrue(e.getMessage().contains("excede"));
        assertEquals(4, inv.getPesoActual());
    }

    @Test
    void sobrecargaDeAtacarConBonus() {
        Guerrero g = new Guerrero("G", 50, 3, 15, 10);
        Orco o = new Orco("O", 100, 1);
        assertEquals(21, g.atacar(o));
        assertEquals(31, g.atacar(o, 10));
    }

    @Test
    void equipoRechazaCuartoPermiteCambioYConservaPersonajes() {
        Equipo e1 = new Equipo();
        Guerrero g1 = new Guerrero("G1", 50, 1, 5, 10);
        e1.agregar(g1);
        e1.agregar(new Guerrero("G2", 50, 1, 5, 10));
        e1.agregar(new Guerrero("G3", 50, 1, 5, 10));
        assertThrows(EquipoLlenoException.class, () -> e1.agregar(new Guerrero("G4", 50, 1, 5, 10)));

        Equipo e2 = new Equipo();
        e2.agregar(g1);                                   // cambio de equipo
        assertEquals(2, e1.getMiembros().size());
        assertSame(e2, g1.getEquipo());

        e2.disolver();
        assertNull(g1.getEquipo());
        assertTrue(g1.estaVivo());
    }

    @Test
    void alEliminarPersonajeSusObjetosCaenAlSuelo() {
        Guerrero g = new Guerrero("G", 10, 1, 5, 10);
        Arma arma = new Arma("Espada", 3, 2);
        g.getInventario().agregar(arma);
        Equipo eq = new Equipo();
        eq.agregar(g);
        Mazmorra m = new Mazmorra(eq, List.of(new Dragon("D", 500, 5)));
        m.ejecutarRonda();
        assertFalse(g.estaVivo());
        assertFalse(g.tieneInventario());
        assertThrows(IllegalStateException.class, g::getInventario);
        assertTrue(m.getSuelo().getObjetos().contains(arma));
    }

    @Test
    void mazmorraRegistraAtacanteObjetivoYDano() {
        Guerrero g = new Guerrero("G", 100, 3, 15, 10);
        Equipo eq = new Equipo();
        eq.agregar(g);
        Mazmorra m = new Mazmorra(eq, List.of(new Orco("O", 10, 1)));
        m.ejecutar();
        RegistroCombate r = m.getHistorial().get(0);
        assertEquals("G", r.atacante());
        assertEquals("O", r.objetivo());
        assertEquals(21, r.dano());
        assertThrows(UnsupportedOperationException.class, () -> m.getHistorial().clear());
        assertTrue(g.estaVivo());
        assertNull(g.getEquipo()); // equipo disuelto, personaje intacto
    }

    @Test
    void dragonCausaMasDanoQueOrco() {
        assertTrue(new Dragon("D", 100, 1).calcularAtaque() > new Orco("O", 100, 1).calcularAtaque());
    }
}
