package OCP;

public class Main {
    public static void main(String[] args) {
        FormaPagamento cartao = new PagamentoCartao();
        FormaPagamento pix = new PagamentoPix();
        FormaPagamento dinheiro = new PagamentoDinheiro();

        cartao.pagar(50.0);
        pix.pagar(35.0);
        dinheiro.pagar(20.0);
    }
}
