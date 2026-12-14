package sincronizacion;

public class Reserva {
    protected int disponibles;

    public Reserva(int disponibles) {
        this.disponibles = disponibles;
    }
    
    public boolean reservar(){
        //sacar el nombre del hilo
        String nombre = Thread.currentThread().getName();
        System.out.println(nombre + "-> Solicita una reserva  ");
        //Comprobar la disponibilidad
        if(disponibles > 0){
            System.out.println(nombre + " -> Encuentra " + disponibles + " plazas");

            //Tiempo de simulacion de espera de la reserva
            simularProceso();
            disponibles--;
            System.out.println(nombre + " -> realizo la reserva");
            return true;
        }
        System.out.println(nombre + " -> no encontro plazas ");
        return false;
    }
    public int getDisponibles(){
        return disponibles;
    }

    private void simularProceso() {
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
    }
    
}
