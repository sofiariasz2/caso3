package caso3;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class BuzonIlimitado {
    private final BlockingQueue<Mensaje> cola = new LinkedBlockingQueue<>();
    public final String nombre;

    public BuzonIlimitado(String nombre) { this.nombre = nombre; }

    public void poner(Mensaje msg) throws InterruptedException { cola.put(msg); }
    public Mensaje tomar() throws InterruptedException { return cola.take(); }
    public boolean vacio() { return cola.isEmpty(); }
    public int tamano() { return cola.size(); }
}


