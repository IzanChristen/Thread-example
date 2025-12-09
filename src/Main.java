public class Main {
    public static void main(String[] args) {

        Guerrero g = new Guerrero("Adrian el Guerrero", 120);
        Mago m = new Mago("Samuel el Mago", 90);

        Thread hiloGuerrero = new Thread(g);
        Thread hiloMago = new Thread(m);

        System.out.println("¡Comienza la batalla!");

        hiloGuerrero.start();
        hiloMago.start();
    }
}
