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
    private final int cuarentenaMin;
    private final int cuarentenaMax;

    public FiltroSpam(int id, BuzonLimitado entrada, BuzonIlimitado cuarentena, BuzonLimitado entrega,
                      Counter contInicio, Counter contFin, int totalClientes, int cuarentenaMin, int cuarentenaMax) {
        super("FiltroSpam-" + id);
        this.buzonEntrada = entrada;
        this.buzonCuarentena = cuarentena;
        this.buzonEntrega = entrega;
        this.contInicio = contInicio;
        this.contFin = contFin;
        this.totalClientes = totalClientes;
        this.cuarentenaMin = cuarentenaMin;
        this.cuarentenaMax = cuarentenaMax;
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
                        buzonCuarentena.poner(new Mensaje(-1,0,false,TipoMensaje.FIN));
                    }
                    continue;
                }
                if (m.esSpam) {
                    int rango = Math.max(0, (cuarentenaMax - cuarentenaMin));
                    m.tiempoCuarentena = cuarentenaMin + (rango == 0 ? 0 : rnd.nextInt(rango + 1));
                    buzonCuarentena.poner(m);
                } else {
                    buzonEntrega.poner(m);
                }
            }
        } catch (InterruptedException e) {
            return; // terminar hilo cuando sea interrumpido
        }
    }

    private boolean puedeEmitirFin() {
        // Enviar FIN a Cuarentena cuando ya no entran más mensajes: entrada vacía y todos los FIN recibidos.
        return buzonEntrada.vacio() && contFin.get() >= totalClientes;
    }
}


