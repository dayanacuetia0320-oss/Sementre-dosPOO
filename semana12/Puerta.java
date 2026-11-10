package semana12;

public class Puerta {
    // Constantes para el estado de la puerta
    public static final String ABIERTA = "ABIERTA";
    public static final String CERRADA = "CERRADA";

    private Sensor sensor;          // Composición: la puerta crea su sensor
    private boolean obstaculo;
    private String estado;
    private int tiempoAbiertaSeg;

    public Puerta() {
        sensor = new Sensor();
        obstaculo = false;
        estado = CERRADA;
        tiempoAbiertaSeg = 0;
    }

    public void abrir() {
        if (!estado.equals(ABIERTA)) {
            estado = ABIERTA;
            tiempoAbiertaSeg = 0;
        }
    }

    public void cerrar() {
        if (estado.equals(CERRADA)) {
            return;
        }
        obstaculo = sensor.detectar();
        if (obstaculo) {
            System.out.println("Obstáculo detectado: la puerta no se cierra");
            mantenerAbierta();
        } else {
            estado = CERRADA;
            tiempoAbiertaSeg = 0;
        }
    }

    public void mantenerAbierta() {
        estado = ABIERTA;
        tiempoAbiertaSeg++;
    }

    public void setObstaculo(boolean valor) {
        sensor.setObstaculo(valor);
    }

    public boolean isObstaculo() {
        return obstaculo;
    }

    public String getEstado() {
        return estado;
    }

    public int getTiempoAbiertaSeg() {
        return tiempoAbiertaSeg;
    }
}