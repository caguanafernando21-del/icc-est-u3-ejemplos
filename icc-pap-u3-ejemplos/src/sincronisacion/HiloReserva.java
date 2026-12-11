package sincronisacion;
//tiene acceso al recurso compartido
public class HiloReserva extends Thread {
    private final Reserva reserva;
    //Resive la dependencia del recurso compartido

    public HiloReserva(String nombre, Reserva reserva){
        super(nombre);
        this.reserva = reserva ;
    }
    @Override
    public void run() {
        //todo los hilos utilizaran el mismo recurso compartido
        boolean resultado = reserva.reservar();
        System.out.println(getName() + " -> Resultado " + (resultado ? " completado" : "sin completar"));
    }
}
