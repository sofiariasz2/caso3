package caso3;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Principal {
    public static void main(String[] args) throws Exception {
        String rutaConfig = "config.txt";
        for (int i = 0; i < args.length - 1; i++) {
            if ("--config".equals(args[i])) rutaConfig = args[i + 1];
        }

        Map<String, Integer> cfg = Config.read(rutaConfig);

        BuzonLimitado inbox = new BuzonLimitado(cfg.get("inbox_capacity"), "Entrada");
        BuzonLimitado outbox = new BuzonLimitado(cfg.get("outbox_capacity"), "Entrega");
        BuzonIlimitado cuarentena = new BuzonIlimitado("Cuarentena");

        Counter cInicio = new Counter();
        Counter cFin = new Counter();
        Counter cEntregados = new Counter();

        List<Thread> hilos = new ArrayList<>();
        for (int i = 0; i < cfg.get("num_spam_filters"); i++) {
            hilos.add(new FiltroSpam(i + 1, inbox, cuarentena, outbox, cInicio, cFin, cfg.get("num_clients")));
        }
        ManejadorCuarentena manejador = new ManejadorCuarentena(cuarentena, outbox);
        hilos.add(manejador);
        for (int i = 0; i < cfg.get("num_delivery_servers"); i++) {
            hilos.add(new ServidorEntrega(i + 1, outbox, cEntregados));
        }
        for (Thread t : hilos) t.start();

        List<Cliente> clientes = new ArrayList<>();
        for (int i = 0; i < cfg.get("num_clients"); i++) {
            Cliente c = new Cliente(i + 1, cfg.get("messages_per_client"), inbox);
            clientes.add(c);
            c.start();
        }

        for (Cliente c : clientes) c.join();
        manejador.join();
        for (int i = 0; i < cfg.get("num_delivery_servers"); i++) {
            outbox.poner(new Mensaje(-1,0,false,TipoMensaje.FIN));
        }
        for (Thread t : hilos) t.join();

        System.out.println();
        System.out.println("Resultados:");
        System.out.println("Clientes iniciados: " + cInicio.get());
        System.out.println("Clientes finalizados: " + cFin.get());
        System.out.println("Mensajes entregados (no spam): " + cEntregados.get());
    }
}


