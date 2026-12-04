


public class Arma {
    protected String nombre;
    protected int danoExtra;

    public Arma(String nombre, int danoExtra) {
        this.nombre = nombre;
        this.danoExtra = danoExtra;
    }

    // Dano que suma el arma al ataque (los hijos pueden cambiarlo)
    public int calcularDanoExtra() {
        return danoExtra;
    }

    public String getNombre() {
        return nombre;
    }
}