package ISP;

public class Gerente implements IntRelatorio, IntPedido {
    public void gerarRelatorio(){
        System.out.println("Relatório Gerado pelo Gerente!");
    }
    public void gerenciarPedido(){
        System.out.println("Pedido Gerenciado pelo Gerente!");
    }
}
