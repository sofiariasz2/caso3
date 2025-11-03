package caso3;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BuzonLimitado {
    private final BlockingQueue<Mensaje> cola;
    public final String nombre;

    public BuzonLimitado(int capacidad, String nombre) {
        this.cola = new ArrayBlockingQueue<>(capacidad);
        this.nombre = nombre;
    }

    public void poner(Mensaje msg) throws InterruptedException { cola.put(msg); }
    public Mensaje tomar() throws InterruptedException { return cola.take(); }
    public boolean vacio() { return cola.isEmpty(); }
    public boolean lleno() { return cola.remainingCapacity() == 0; }
    public int tamano() { return cola.size(); }
}



