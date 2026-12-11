package app1;

import java.util.concurrent.ThreadLocalRandom;

public class Corredor extends Thread{
    private final Pista pista;
    public Corredor(String nombre, Pista pista){
        super(nombre);
        this.pista = pista;
    }
    @Override
    public void run() {
        while (pista.avanzar(getName())) {
            try {
                //va a dar un valor aleatorio
                //pseudo aleatorio
                long pausa = ThreadLocalRandom.current().nextLong(200, 600);
                sleep(pausa);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }

    }
}
