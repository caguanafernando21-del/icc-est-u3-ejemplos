package sincronizacion;

public class AppS {
    public static void main(String[] args) throws Exception {
        //runEjemplo1();
        //runEjemplo2();
        runEjemplo3();
        
    }
    private static void runEjemplo3() throws InterruptedException {
         System.out.println("\nE1 -> Sin sincronizacion"); 
        //recurso compartido
        ReservaMonito reserva = new ReservaMonito(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juanito", reserva);
        
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);    
        hiloReserva1.start();
        hiloReserva2.start();

        //regresa al hilo prinicpal una ves termina
        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());
    }


    private static void runEjemplo2() throws InterruptedException {
         System.out.println("\nE1 -> Sin sincronizacion"); 
        //recurso compartido
        ReservaSincorinizada reserva = new ReservaSincorinizada(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juanito", reserva);
        
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);    
        hiloReserva1.start();
        hiloReserva2.start();

        //regresa al hilo prinicpal una ves termina
        hiloReserva1.join();
        hiloReserva2.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());
    }
    /*
    Acceso sin sincronicacion 
    */
    private static void runEjemplo1() throws InterruptedException{
        System.out.println("\nE1 -> Sin sincronizacion"); 
        //recurso compartido
        Reserva reserva = new Reserva(1);
        HiloReserva hiloReserva1 = new HiloReserva("Juanito", reserva);
        
        HiloReserva hiloReserva2 = new HiloReserva("Pepe", reserva);    
        hiloReserva1.start();
        hiloReserva2.start();

        //regresa al hilo prinicpal una ves termina
        hiloReserva1.join();
        hiloReserva1.join();

        System.out.println("Plazas disponibles " + reserva.getDisponibles());
    }   
}
