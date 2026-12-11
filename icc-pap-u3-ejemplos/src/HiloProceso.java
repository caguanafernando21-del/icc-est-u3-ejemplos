// al extender de Thread puede ser un nuevo proceso
// se le conocer como hilo
// Para ello debemos sobescribir el metodo run

public class HiloProceso extends Thread {
    
    private String nombre;

    public  HiloProceso(String nombre){
        //super(nombre);
        this.nombre = nombre;
        
    }
    @Override
    public void run() {
           
        for(int i = 1; i <= 5; i++){
        
            System.out.println(nombre + "Mensaje: " + i + "Ejecutando en " + Thread.currentThread().getName());
            try{ 
            Thread.sleep(2000);
            
            }catch(InterruptedException e){
            System.out.println(e.getMessage());

            }catch(Exception e){
                System.out.println("error");
            }
        }
 
    }
}
