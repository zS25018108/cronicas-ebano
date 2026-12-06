package cronicas.objetos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Inventario con capacidad máxima de peso. Pertenece a un solo personaje (composición). */
public class Inventario {
    private final int capacidadMaxima;
    private final List<Objeto> objetos = new ArrayList<>();

    public Inventario(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public int getCapacidadMaxima() { return capacidadMaxima; }

    public int getPesoActual() {
        int total = 0;
        for (Objeto o : objetos) total += o.getPeso();
        return total;
    }

    /**
     * Sobrecarga 1: agrega un objeto.
     * @throws CapacidadExcedidaException si el peso total superaría la capacidad.
     */
    public void agregar(Objeto objeto) {
        if (getPesoActual() + objeto.getPeso() > capacidadMaxima) {
            throw new CapacidadExcedidaException("No cabe '" + objeto.getNombre() + "': peso "
                    + objeto.getPeso() + " + actual " + getPesoActual() + " excede capacidad " + capacidadMaxima);
        }
        objetos.add(objeto);
    }

    /** Sobrecarga 2: agrega varios objetos, reutilizando la validación de agregar(Objeto). */
    public void agregar(List<Objeto> lista) {
        for (Objeto o : lista) agregar(o);
    }

    public boolean quitar(Objeto objeto) { return objetos.remove(objeto); }

    /** Contenido en solo lectura. */
    public List<Objeto> listar() { return Collections.unmodifiableList(objetos); }

    /** Saca todo el contenido y lo devuelve (se usa cuando el personaje es eliminado). */
    public List<Objeto> vaciar() {
        List<Objeto> copia = new ArrayList<>(objetos);
        objetos.clear();
        return copia;
    }
}
