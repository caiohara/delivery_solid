package ISP;

public class Main {
    public static void main(String[] args) {
        Atendente atendente = new Atendente();
        atendente.gerenciarPedido();
        atendente.enviarNotificacao();

        Entregador entregador = new Entregador();
        entregador.gerenciarEntrega();

        Gerente gerente = new Gerente();
        gerente.gerenciarPedido();
        gerente.gerarRelatorio();
    }
}
