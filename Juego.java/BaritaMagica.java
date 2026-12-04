
import java.util.Random;

public class BaritaMagica extends Arma {
    private Random azar = new Random();

    public BaritaMagica() {
        super("BaritaMagica", 0);
    }

    @Override
    public int calcularDanoExtra() {
        if (azar.nextInt(100) < 25) { // 25% de probabilidad
            System.out.println("El baston lanza una BOLA DE FUEGO!");
            return 15;
        }
        return danoExtra;
    }
}