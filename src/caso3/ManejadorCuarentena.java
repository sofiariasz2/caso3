package caso3;

import java.util.Random;

public class ManejadorCuarentena extends Thread {
    private final BuzonIlimitado buzonCuarentena;
    private final BuzonLimitado buzonEntrega;
    private volatile boolean parar = false;
    private final Random rnd = new Random();

    public ManejadorCuarentena(BuzonIlimitado cuarentena, BuzonLimitado entrega) {
        super("ManejadorCuarentena");
        this.buzonCuarentena = cuarentena;
        this.buzonEntrega = entrega;
    }

    @Override
    public void run() {
        try {
            while (!parar) {
                Mensaje m = buzonCuarentena.tomar();
                if (m.tipo == TipoMensaje.FIN) {
                    while (buzonCuarentena.tamano() > 0) { Thread.sleep(100); }
                    buzonEntrega.poner(new Mensaje(-1,0,false,TipoMensaje.FIN));
                    parar = true; break;
                }
                while (m.tiempoCuarentena > 0) { Thread.sleep(1000); m.tiempoCuarentena--; }
                int n = 1 + rnd.nextInt(21);
                if (n % 7 == 0) { continue; }
                buzonEntrega.poner(m);
            }
        } catch (InterruptedException e) { interrupt(); }
    }
}


