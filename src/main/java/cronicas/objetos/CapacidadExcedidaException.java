package cronicas.objetos;

/** Se lanza cuando agregar un objeto haría superar la capacidad máxima de peso del inventario. */
public class CapacidadExcedidaException extends RuntimeException {
    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
