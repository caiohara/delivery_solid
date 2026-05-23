package ISP;

public class Atendente implements IntPedido, IntNotificacao {
    public void gerenciarPedido(){
        System.out.println("Pedido Gerenciado pelo Atendente!");
    }
    public void enviarNotificacao(){
        System.out.println("Notificação Enviada ao Cliente!");
    }
}
