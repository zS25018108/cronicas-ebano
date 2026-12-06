package cronicas.mundo;

/** Registro inmutable de un ataque: quién atacó a quién y cuánto daño causó. */
public record RegistroCombate(int ronda, String atacante, String objetivo, int dano) {
    @Override
    public String toString() {
        return "Ronda " + ronda + ": " + atacante + " -> " + objetivo + " (" + dano + " de daño)";
    }
}
