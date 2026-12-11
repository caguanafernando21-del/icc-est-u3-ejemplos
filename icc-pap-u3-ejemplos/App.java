class Inventario { 
    boolean reservar(int n) { return n <= 5; }
 }
class Caja {
     boolean cobrar(int n) {
         return n > 0;
         } 
        }
        //Observer
class Avisador {
     void confirmar() {
         System.out.print("AVISO"); } }
//Facade codigo "complejo" que hara toda la logica general del programa
class Compra {
    Inventario inventario = new Inventario();
    Caja caja = new Caja();
    Avisador avisador = new Avisador();
    boolean procesar(int unidades) {
        if (!inventario.reservar(unidades)) return false;
        if (!caja.cobrar(unidades)) return false;   
        avisador.confirmar();
        return true;
    }
}
//Interfaz)?
public class App {
    public static void main(String[] args) {
        System.out.println(new Compra().procesar(2));
    }
}