package cronicas.mundo;

import cronicas.objetos.Objeto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Suelo del mapa: guarda los objetos soltados. Los objetos existen aunque su dueño ya no (agregación). */
public class Suelo {
    private final List<Objeto> objetos = new ArrayList<>();

    public void depositar(List<Objeto> soltados) { objetos.addAll(soltados); }
    public List<Objeto> getObjetos() { return Collections.unmodifiableList(objetos); }
}
