package semana12;

public class Sensor {
    private boolean obstaculo;

    public Sensor() {
        obstaculo = false;
    }

    public boolean detectar() {
        return obstaculo;
    }

    // Simula que algo se interpone (o deja de interponerse) en la puerta
    public void setObstaculo(boolean obstaculo) {
        this.obstaculo = obstaculo;
    }
}

