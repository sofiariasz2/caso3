package caso3;

public class Mensaje {
    public final int idCliente;
    public final int secuencia;
    public final boolean esSpam;
    public final TipoMensaje tipo;
    public int tiempoCuarentena; // segundos

    public Mensaje(int idCliente, int secuencia, boolean esSpam, TipoMensaje tipo) {
        this.idCliente = idCliente;
        this.secuencia = secuencia;
        this.esSpam = esSpam;
        this.tipo = tipo;
        this.tiempoCuarentena = 0;
    }

    public String id() {
        return "C" + idCliente + "-M" + secuencia + "-" + tipo.name();
    }
}



