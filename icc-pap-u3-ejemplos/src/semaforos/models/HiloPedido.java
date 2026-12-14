package semaforos.models;

public class HiloPedido extends Thread{
    private final Runnable tarea;

    public HiloPedido(String nombre, Runnable tarea){
        super(nombre);
        this.tarea = tarea;
    }
    @Override
    public void run() {
        tarea.run();
    }
}
