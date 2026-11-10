package semana12;

 public class PuertaPiso extends Puerta {

    public static final String SUBIENDO = "SUBIENDO";
    public static final String BAJANDO = "BAJANDO"; 
    
    private int numero;
    private boolean solicitudSubir;
    private boolean solicitudBajar;

    public PuertaPiso(int numero) {
        super();
        this.numero = numero;
        solicitudSubir = false;
        solicitudBajar = false;
    }

    public void solicitarAscensor(String direccion) {
        if (direccion.equals(SUBIENDO)) {
            solicitudSubir = true;
        } else if (direccion.equals(BAJANDO)) {
            solicitudBajar = true;
        } else {
            System.out.println("Dirección no válida");
            return;
        }
        System.out.println("Piso " + numero + ": ascensor solicitado (" + direccion + ")");
    }

    public int getNumero() {
        return numero;
    }

    public boolean isSolicitudSubir() {
        return solicitudSubir;
    }

    public boolean isSolicitudBajar() {
        return solicitudBajar;
    }
}
