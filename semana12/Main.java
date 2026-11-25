public class Main {
    public static void main(String[] args) {
        int totalPisos = 8;

        PuertaPiso[] pisos = new PuertaPiso[totalPisos];
        for (int i = 0; i < totalPisos; i++) {
            pisos[i] = new PuertaPiso(i + 1, false, Puerta.CERRADA);
        }

        PuertaAscensor ascensor = new PuertaAscensor(1, totalPisos);
        SistemaControl sistema = new SistemaControl(ascensor, pisos);

        sistema.pulsarBotonPiso(3, PuertaPiso.SUBIENDO);   // alguien llama desde el piso 3
        sistema.atenderSolicitud();

        sistema.pulsarBotonAscensor(5);                    // pasajero elige el piso 5
        sistema.pulsarMantenerPuerta();
        sistema.atenderSolicitud();

        sistema.pulsarBotonPiso(2, PuertaPiso.BAJANDO);    // llamada desde el piso 2
        sistema.atenderSolicitud();
    }
}