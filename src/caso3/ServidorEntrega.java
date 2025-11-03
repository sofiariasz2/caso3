package caso3;

import java.util.Random;

public class ServidorEntrega extends Thread {
    private final BuzonLimitado buzonEntrega;
    private final Counter entregados;
    private final Random rnd = new Random();

    public ServidorEntrega(int id, BuzonLimitado entrega, Counter entregados) {
        super("Servidor-" + id);
        this.buzonEntrega = entrega;
        this.entregados = entregados;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Mensaje m = buzonEntrega.tomar();
                if (m.tipo == TipoMensaje.FIN) { break; }
                Thread.sleep(50 + rnd.nextInt(150));
                entregados.inc();
            }
        } catch (InterruptedException e) { interrupt(); }
    }
}


