public class BotonAscensor extends Botones {
    private int pisoDestino;

    public BotonAscensor(int pisoDestino) {
        this.pisoDestino = pisoDestino;
    }

    public int getPisoDestino() {
        return pisoDestino;
    }

    @Override
    public void presionar() {
        iluminar();
        sonido();
        System.out.println("Botón interno: piso " + pisoDestino);
    }
}