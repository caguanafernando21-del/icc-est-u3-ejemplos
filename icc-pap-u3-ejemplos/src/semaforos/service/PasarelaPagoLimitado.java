package semaforos.service;

import java.util.concurrent.Semaphore;

import semaforos.models.Pedido;

public class PasarelaPagoLimitado extends PasarelaPago {
    
    private  final Semaphore semaforo;
    public PasarelaPagoLimitado(int capacidad){
        semaforo = new Semaphore(capacidad);
    } 

    @Override
    public boolean procesar(Pedido pedido) throws InterruptedException {
        System.out.println(pedido + " -> Solicitud permiso");
        
        //adquirir un permiso de uso si no hay algun permiso disponible le tocara esperar

        semaforo.acquire(); //pedir permiso, se quedara aqui hasta obtener permiso
    
        try {
            System.out.println(pedido + " -> Permiso adquirido");
            // reutilizar el proceso PADRE
            return super.procesar(pedido);
        } 
        finally{
          //devolver el recurso
          
          semaforo.release(); //incrementa los permisos disponibles 
          System.out.println(pedido + " -> Permiso devuelto "); 
        }

    }

    public int getPermisosDisponibles(){
   
        //consultar cuantos permisos hay disponibles
        return semaforo.availablePermits();
    }
}
