package sincronisacion;

public class ReservaMonito extends Reserva {

    // objeto privado utilizado oara monitorear

    private final Object monitor;
    public ReservaMonito(int disponibles) {
        super(disponibles);
        monitor = new Object();
    }
    @Override
    public boolean reservar() {
        String nombre = Thread.currentThread().getName();
        //Esta linea de codigo no necesita exclusion  mutua

        System.out.println(nombre + " -> Solicita una reserva ");
        
        //El hilo 1 (Juan/elquellegoprimero) va a intentar adquirir el monitor(obj)
        
        synchronized(monitor){
            if(disponibles > 0){

                System.out.println(nombre + " -> Encuentra " + disponibles + " plazas");

                simularProceso();
                disponibles--;
                System.out.println(nombre + " -> realizo la reserva");
                return true;
            }
                System.out.println(nombre + " -> no encontro plazas ");
                return false;
            }
    
    
    
    }
    private void simularProceso() {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
    
    @Override
    public int getDisponibles() {
        return disponibles;
    }
    
    
}
