public class BotonMantenerPuerta extends Botones {
    private int tiempoEspera;

    public BotonMantenerPuerta(int tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    public int getTiempoEspera() {
        return tiempoEspera;
    }

    @Override
    public void presionar() {
        iluminar();
        sonido();
        System.out.println("Mantener puerta abierta " + tiempoEspera + " s");
    }
}
    
