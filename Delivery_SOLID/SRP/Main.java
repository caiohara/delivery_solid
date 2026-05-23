package SRP;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido("Caio", "Pizza de Calabresa");

        PedidoRepository repository = new PedidoRepository();
        PedidoRelatorio relatorio = new PedidoRelatorio();

        repository.salvar(pedido);
        relatorio.exibir(pedido);
    }
}
