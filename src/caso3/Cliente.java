package caso3;

import java.util.Random;

public class Cliente extends Thread {
    private final int idCliente;
    private final int cantidadMensajes;
    private final BuzonLimitado buzonEntrada;
    private final Random rnd = new Random();

    public Cliente(int idCliente, int cantidadMensajes, BuzonLimitado buzonEntrada) {
        super("Cliente-" + idCliente);
        this.idCliente = idCliente;
        this.cantidadMensajes = cantidadMensajes;
        this.buzonEntrada = buzonEntrada;
    }

    @Override
    public void run() {
        try {
            buzonEntrada.poner(new Mensaje(idCliente, 0, false, TipoMensaje.INICIO));
            for (int i = 1; i <= cantidadMensajes; i++) {
                boolean esSpam = rnd.nextBoolean();
                buzonEntrada.poner(new Mensaje(idCliente, i, esSpam, TipoMensaje.DATO));
            }
            buzonEntrada.poner(new Mensaje(idCliente, cantidadMensajes + 1, false, TipoMensaje.FIN));
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}


