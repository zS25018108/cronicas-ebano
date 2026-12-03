package TipoBase;

public class Guerrero extends Personaje{
    private int vidaActual;
    private int vidaMaxima;
    private String Nivel;


    public int getVidaActual() {
        return vidaActual;
    }

    public void setVidaActual(int vidaActual) {
        this.vidaActual = vidaActual;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVidaMaxima(int vidaMaxima) {
        this.vidaMaxima = vidaMaxima;
    }

    public String getNivel() {
        return Nivel;
    }

    public void setNivel(String nivel) {
        this.Nivel = nivel;
    }
}

