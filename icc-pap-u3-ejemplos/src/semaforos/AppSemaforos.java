package semaforos;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import semaforos.models.HiloPedido;
import semaforos.models.Pedido;
import semaforos.service.PasarelaPago;
import semaforos.service.PasarelaPagoLimitado;

/*
Garantizar el acceso unico para que un hilo pueda usar una seccion critica
en un momento determinado
- Limitando la cantidad de hilos que puedan acceder a la seccion critica
- Cordinar varios hilos para que comienzen para que comienzen de manera simultanea
-  Actualizar componentes mediante operaciones atomicas
- Combinar varios mecanismos de sincronizacion
*/
public class AppSemaforos {
    public static void main(String[] args) throws Exception {
        Pedido[] pedidos =new Pedido[]{
            new Pedido(1, "Ana", 120.00),
            new Pedido(2, "Carlos", 85.50),
            new Pedido(3, "Maria", 210.00),
            new Pedido(4, "Pedro", 45.00)
        };
        
        //runEjemplo1(pedidos);     
        //runEjemplo2(pedidos);
        runEjemplo3(pedidos); 
    }
    
        /*
        Incorporar un proceso de cierre por lotes
        y antes de enviar un lote de pedidos a procesamiento bancario, todos deben
        a ver completado una pre-etapa de validacion
         */
    private static void runEjemplo3(Pedido[] pedidos) throws InterruptedException {
        
        System.out.println("\n\nEjemplo 3 - Con ciclos de barrera");
        PasarelaPago pasarela = new PasarelaPago();
        //hace esperaer a que todos los hilos lleguen
        CyclicBarrier  barrier = new CyclicBarrier(pedidos.length);
    
        Thread[] hilos = new Thread[pedidos.length];
        
        for (int i = 0; i < hilos.length; i++) {
        
            Pedido p = pedidos[i];
        
            hilos[i] = new HiloPedido("Proceso - " + p.getId(), ()->{
        
                try {
                    //Fase 1: Validar cada pedido, cada pedido tiene su validacion
                    p.validar();
                    System.out.println(p +  " -> esperando lote");
                    //Esperar hasta que todos esten validados
                    barrier.await(1, TimeUnit.SECONDS);// si en 10 segundos no terminaron todos los procesos se cancela

                    //Fase 2: Procesar el pago

                    pasarela.procesar(p);
                } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                catch(BrokenBarrierException | TimeoutException et ){
                    System.out.println(p + " -> Lote cancelado ");
                    }
            });
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E2 - Finalizado");
    
    
    }

    private static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {

        System.out.println("Ejemplo 2 - con restricciones");
        
        PasarelaPagoLimitado pasarela = new PasarelaPagoLimitado(2);
        
        Thread[] hilos = new Thread[pedidos.length];
        
        for (int i = 0; i < hilos.length; i++) {
        
            Pedido p = pedidos[i];
        
            hilos[i] = new HiloPedido("Proceso - " + p.getId(), ()->{
        
                try {
        
                    pasarela.procesar(p);
                } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }
            });
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E2 - Finalizado");
    }
    
    

    /* 
    un negocio recibe 4 pedidos simultaneamente
    todos intentan usar la misma pasarela de pagos
    Aunque el negocio tiene contratado la pasarela solo para 
    dos ventas concurrentes
    
    */ 
    private static void runEjemplo1(Pedido[] pedidos) throws InterruptedException {
        System.out.println("Ejemplo 1 - Sin restricciones");
        //unica pasareal de pagos

        PasarelaPago pago = new PasarelaPago();
        Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < hilos.length; i++) {
            Pedido p = pedidos[i];
            hilos[i] = new HiloPedido("Proceso - " + p.getId(), ()->{
                    try {
                        pago.procesar(p);
                    } catch (Exception e) {
                        Thread.currentThread().interrupt();
                    }
            });
        }
        initAll(hilos);
        joinAll(hilos);
    }
    private static void initAll(Thread[] hilos){
        for (Thread thread : hilos) {
            thread.start();;
        }
    }
    private static void joinAll(Thread[] hilos) throws InterruptedException{
        for (Thread thread : hilos) {
            thread.join();
        }
    }   
}
