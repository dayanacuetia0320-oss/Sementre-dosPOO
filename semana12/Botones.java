public abstract class Botones {
    private boolean iluminado;

    public abstract void presionar();

    public void iluminar() {
        iluminado = true;
    }

    public void apagar() {
        iluminado = false;
    }

    public void sonido() {
        System.out.println("¡Beep!");
    }

    public boolean isIluminado() {
        return iluminado;
    }
}