public class BotonPiso extends Botones {
    private int numeroPiso;
    private int direccion;

    public BotonPiso(int numeroPiso, int direccion) {
        this.numeroPiso = numeroPiso;
        this.direccion = direccion;
    }

    public int getNumeroPiso() {
        return numeroPiso;
    }

    public int getDireccion() {
        return direccion;
    }

    @Override
    public void presionar() {
        iluminar();
        sonido();
        System.out.println("Botón de piso " + numeroPiso + " (" + PuertaPiso.DIRECCIONES[direccion] + ")");
    }
}