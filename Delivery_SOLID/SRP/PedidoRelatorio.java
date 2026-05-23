package SRP;

public class PedidoRelatorio {
    public void exibir(Pedido pedido){
        System.out.println("O cliente do pedido é: " + pedido.getCliente());
        System.out.println("O item do pedido é: " + pedido.getItem());
    }
}
