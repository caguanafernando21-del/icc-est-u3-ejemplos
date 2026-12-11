public class ContadorCompartido {
    private int value;

    public ContadorCompartido(){
        this.value =0;
    }
    
    public synchronized void incrementar(){
        value++;
    }
    public synchronized int getValue(){
        return value;
    }
}
