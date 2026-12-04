
import java.util.Scanner;

public class MainJuego {

    // Deja elegir el arma con la que quiere pelear
    private static Arma elegirArma(Scanner scanner) {
        System.out.println("Elige tu arma: 1) Espada (+5 dano)  2) Arco (+3 dano)  3) BaritaMagica (bola de fuego)");
        System.out.print("Opcion: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        if (opcion == 1) {
            return new Espada();
        } else if (opcion == 2) {
            return new Arco();
        } else {
            return new BaritaMagica();
        }
    }

    // Pregunta nombre, clase y arma, y crea el personaje
    private static Personaje crearPersonaje(Scanner scanner, int numero) {
        System.out.print("Introduce el nombre del jugador " + numero + ": ");
        String nombre = scanner.nextLine();

        System.out.println("Elige clase: 1) Guerrero (120 vida)  2) Mago (90 vida)  3) Arquero (100 vida)");
        System.out.print("Opcion: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();

        Arma arma = elegirArma(scanner);

        if (opcion == 1) {
            return new Guerrero(nombre, arma);
        } else if (opcion == 2) {
            return new Mago(nombre, arma);
        } else {
            return new Arquero(nombre, arma);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Personaje jugador1 = crearPersonaje(scanner, 1);
        Personaje jugador2 = crearPersonaje(scanner, 2);

        JuegoLucha juego = new JuegoLucha(jugador1, jugador2);
        juego.iniciarPelea();
    }
}