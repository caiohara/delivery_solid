package LSP;

public class Main {
    public static void main(String[] args) {
        
        Produto pizza = new Pizza();
        Produto hamburguer = new Hamburguer();
        Produto bebida = new Bebida();

        pizza.preparar();
        hamburguer.preparar();
        bebida.preparar();
    }
}
