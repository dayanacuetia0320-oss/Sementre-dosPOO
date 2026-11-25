public class SistemaControl {
    private PuertaAscensor ascensor;
    private PuertaPiso[] pisos;
    private Botones[] botones;

    /*
     * El arreglo de botones se organiza en 4 bloques (n = cantidad de pisos):
     *
     *   posiciones 0 .. n-1      -> botones DENTRO del ascensor (uno por piso)
     *   posiciones n .. 2n-1     -> botones de piso para SUBIR  (uno por piso)
     *   posiciones 2n .. 3n-1    -> botones de piso para BAJAR  (uno por piso)
     *   posición   3n            -> botón de mantener la puerta
     *
     * Así, el botón de un piso se encuentra con una simple suma, sin buscar.
     */
    public SistemaControl(PuertaAscensor ascensor, PuertaPiso[] pisos) {
        this.ascensor = ascensor;
        this.pisos = pisos;

        int n = pisos.length;
        botones = new Botones[3 * n + 1];

        for (int i = 0; i < n; i++) {
            int piso = i + 1;                                        // piso 1, 2, 3...
            botones[i]         = new BotonAscensor(piso);
            botones[n + i]     = new BotonPiso(piso, PuertaPiso.SUBIENDO);
            botones[2 * n + i] = new BotonPiso(piso, PuertaPiso.BAJANDO);
        }
        botones[3 * n] = new BotonMantenerPuerta(5);
    }

    // Apaga las luces de todos los botones de un piso.
    private void apagarBotones(int piso) {
        int n = pisos.length;
        botones[piso - 1].apagar();          // botón dentro del ascensor
        botones[n + piso - 1].apagar();      // botón de piso (subir)
        botones[2 * n + piso - 1].apagar();  // botón de piso (bajar)
    }

    // Le dice al ascensor que debe ir a ese piso.
    private void despachar(int piso, int direccion) {
        System.out.println("Despachando ascensor al piso " + piso);
        ascensor.agregarSolicitud(piso);
    }

    // Una persona DENTRO del ascensor elige un piso.
    public void pulsarBotonAscensor(int piso) {
        botones[piso - 1].presionar();
        ascensor.agregarSolicitud(piso);
    }

    // Una persona dentro del ascensor pide mantener la puerta abierta.
    public void pulsarMantenerPuerta() {
        botones[3 * pisos.length].presionar();
        ascensor.mantenerAbierta();
    }

    // Una persona en un PISO llama al ascensor (para subir o para bajar).
    public void pulsarBotonPiso(int piso, int direccion) {
        int n = pisos.length;

        if (direccion == PuertaPiso.SUBIENDO) {
            botones[n + piso - 1].presionar();
        } else {
            botones[2 * n + piso - 1].presionar();
        }

        pisos[piso - 1].solicitarAscensor(direccion);
        despachar(piso, direccion);
    }

    // Mueve el ascensor hasta atender todas las solicitudes.
    public void atenderSolicitud() {
        while (ascensor.hayPendientes()) {
            ascensor.mover();

            // Si se detuvo, ya atendió ese piso: se apagan sus botones.
            if (ascensor.getEstadoAscensor() == PuertaAscensor.DETENIDO) {
                apagarBotones(ascensor.getPisoActual());
            }
        }

        // Por si la solicitud era en el mismo piso donde ya estaba el ascensor.
        ascensor.mover();
        apagarBotones(ascensor.getPisoActual());
    }
}