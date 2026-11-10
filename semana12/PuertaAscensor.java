package semana12;

public class PuertaAscensor extends Puerta {
    // Arreglo de direcciones y constantes con la posición de cada una
    public static final String[] DIRECCIONES = {"SUBIENDO", "BAJANDO", "DETENIDO"};
    public static final int SUBIENDO = 0;
    public static final int BAJANDO = 1;
    public static final int DETENIDO = 2;

    // Constantes de estado del ascensor
    public static final String ESTADO_DETENIDO = "DETENIDO";
    public static final String ESTADO_MOVIMIENTO = "EN_MOVIMIENTO"; //arreglo//

    private int pisoActual;
    private String estadoAscensor;
    private int direccion;                 // posición dentro del arreglo DIRECCIONES
    private boolean[] solicitudes;         // posición i = true si hay solicitud para el piso i

    public PuertaAscensor(int totalPisos, int pisoInicial) {
        super();
        pisoActual = pisoInicial;
        estadoAscensor = ESTADO_DETENIDO;
        direccion = DETENIDO;
        solicitudes = new boolean[totalPisos + 1];   // se usa desde el índice 1
    }

    public void mover() {
        if (!hayPendientes()) {
            direccion = DETENIDO;
            estadoAscensor = ESTADO_DETENIDO;
            return;
        }

        // La puerta debe estar cerrada para moverse
        if (!getEstado().equals(CERRADA)) {
            cerrar();
            if (!getEstado().equals(CERRADA)) {
                System.out.println("El ascensor no puede moverse: puerta abierta");
                return;
            }
        }

        // Decidir dirección
        if (direccion == DETENIDO) {
            if (hayPendientesArriba()) {
                direccion = SUBIENDO;
            } else {
                direccion = BAJANDO;
            }
        } else if (direccion == SUBIENDO && !hayPendientesArriba()) {
            cambiarDireccion();
        } else if (direccion == BAJANDO && !hayPendientesAbajo()) {
            cambiarDireccion();
        }

        // Moverse un piso
        estadoAscensor = ESTADO_MOVIMIENTO;
        if (direccion == SUBIENDO) {
            pisoActual++;
        } else {
            pisoActual--;
        }
        System.out.println("Ascensor en piso " + pisoActual + " (" + DIRECCIONES[direccion] + ")");

        // ¿Hay solicitud en este piso?
        if (solicitudes[pisoActual]) {
            solicitudes[pisoActual] = false;
            estadoAscensor = ESTADO_DETENIDO;
            abrir();
            System.out.println("Ascensor se detuvo en el piso " + pisoActual + " - puerta abierta");
            if (!hayPendientes()) {
                direccion = DETENIDO;
            }
        }
    }

    public void cambiarDireccion() {
        if (direccion == SUBIENDO) {
            direccion = BAJANDO;
        } else if (direccion == BAJANDO) {
            direccion = SUBIENDO;
        }
    }

    public void agregarSolicitud(int piso) {
        if (piso < 1 || piso >= solicitudes.length) {
            System.out.println("Piso " + piso + " no válido");
        } else if (piso == pisoActual) {
            abrir();
        } else {
            solicitudes[piso] = true;
        }
    }

    // Métodos auxiliares: recorren el arreglo de solicitudes
    public boolean hayPendientes() {
        for (int i = 1; i < solicitudes.length; i++) {
            if (solicitudes[i]) {
                return true;
            }
        }
        return false;
    }

    private boolean hayPendientesArriba() {
        for (int i = pisoActual + 1; i < solicitudes.length; i++) {
            if (solicitudes[i]) {
                return true;
            }
        }
        return false;
    }

    private boolean hayPendientesAbajo() {
        for (int i = pisoActual - 1; i >= 1; i--) {
            if (solicitudes[i]) {
                return true;
            }
        }
        return false;
    }

    public int getPisoActual() {
        return pisoActual;
    }

    public String getEstadoAscensor() {
        return estadoAscensor;
    }

    public String getDireccion() {
        return DIRECCIONES[direccion];
    }
}