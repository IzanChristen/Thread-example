import java.util.Random;

public class Guerrero extends Personaje implements Runnable {

    public Guerrero(String nombre, int vida) {
        super(nombre, vida);
    }

    @Override
    public void run() {
        Random random = new Random();

        for (int i = 1; i <= 5; i++) {
            System.out.println(nombre + " ataca al enemigo!");

            try {
                int tiempo = 500 + random.nextInt(1000);
                Thread.sleep(tiempo);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println(nombre + " ha terminado sus ataques.");
    }
}
