package caso3;

import java.util.Random;

public class FiltroSpam extends Thread {
    private final BuzonLimitado buzonEntrada;
    private final BuzonIlimitado buzonCuarentena;
    private final BuzonLimitado buzonEntrega;
    private final Counter contInicio;
    private final Counter contFin;
    private final int totalClientes;
    private final Random rnd = new Random();

    public FiltroSpam(int id, BuzonLimitado entrada, BuzonIlimitado cuarentena, BuzonLimitado entrega,
                      Counter contInicio, Counter contFin, int totalClientes) {
        super("FiltroSpam-" + id);
        this.buzonEntrada = entrada;
        this.buzonCuarentena = cuarentena;
        this.buzonEntrega = entrega;
        this.contInicio = contInicio;
        this.contFin = contFin;
        this.totalClientes = totalClientes;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Mensaje m = buzonEntrada.tomar();
                if (m.tipo == TipoMensaje.INICIO) { contInicio.inc(); continue; }
                if (m.tipo == TipoMensaje.FIN) {
                    contFin.inc();
                    if (puedeEmitirFin()) {
                        buzonEntrega.poner(new Mensaje(-1,0,false,TipoMensaje.FIN));
                        buzonCuarentena.poner(new Mensaje(-1,0,false,TipoMensaje.FIN));
                    }
                    continue;
                }
                if (m.esSpam) {
                    m.tiempoCuarentena = 10 + rnd.nextInt(11); // 10..20 s
                    buzonCuarentena.poner(m);
                } else {
                    buzonEntrega.poner(m);
                }
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }

    private boolean puedeEmitirFin() {
        return buzonEntrada.vacio() && buzonCuarentena.tamano() == 0 && contFin.get() >= totalClientes;
    }
}


