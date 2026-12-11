public class HilosEstado extends Thread {

    public HilosEstado(String name) {
    super(name);
    }

    @Override
    public void run() {
        System.out.println("Ejecutande en: " + Thread.currentThread().getName());
        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    
    }
    
}
