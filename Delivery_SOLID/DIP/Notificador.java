package DIP;

public class Notificador {
    private Notificacao notificacao;

    public Notificador(Notificacao notificacao){
        this.notificacao = notificacao;
    }

    public void avisarCliente(){
        notificacao.enviarNotificacao("Seu pedido saiu para entrega!");
    }
}
