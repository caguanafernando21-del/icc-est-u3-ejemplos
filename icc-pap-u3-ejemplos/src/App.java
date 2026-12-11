public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Inicio: " + Thread.currentThread().getName());
        //runEjemplo1();
        //runEjemplo2();
        //runEjemplo3();
        runEjemplo4();

    }
    private static void runEjemplo4() throws InterruptedException {
        System.out.println("Ejemplo 4");
        Thread hilo = new HilosEstado("Hilo ejemplo");
        System.out.println("Estado: " + hilo.getState());
        hilo.start();
        System.out.println("Estado: " + hilo.getState());
         
        Thread.sleep(500);                                           
        System.out.println("Estado: " + hilo.getState());
        


        //Va a juntar 
        hilo.join();
        System.out.println("Estado: " + hilo.getState());

    }
    /*
    Crear dos hilos (procesos paralelos) que modifican un recurso compartido
    el recurso se crea en main hilo principal
    
    */
    private static void runEjemplo3() {
        System.out.println("Ejemplo 3");                                                  
        ContadorCompartido c =   new ContadorCompartido();
        

        Thread hiloA = new HiloIncrementador("Incrementador A", c);
        
        HiloIncrementador hiloB = new HiloIncrementador("Incrementador B", c);

        hiloA.start();
        hiloB.start();
    }

    private static void runEjemplo2() {
        System.out.println("Ejemplo 2");
        HiloProceso procesoA = new HiloProceso("Proceso A");    
        HiloProceso procesoB = new HiloProceso("Proceso B");

       
        procesoA.run();
        procesoB.start();
        System.out.println("Continua el hilo principal");
    }



    private static void runEjemplo1() {
        System.out.println("-------Ejemplo 1--------");
        HiloProceso proceso = new HiloProceso("Proceso");
     
        proceso.start();    
    
        System.out.println("Continua el hilo principal");
    }
}
