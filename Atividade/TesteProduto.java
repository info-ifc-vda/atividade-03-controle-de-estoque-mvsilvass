public class TesteProduto {
    public static void main(String[] args) {
        Produto p1 = new Produto("Caderno");

        System.out.println();
        p1.exibirDados();
        System.out.println();

        p1.setPreco(12.50);
        p1.repor(5);
        p1.exibirDados();
        System.out.println();

        p1.repor(10);
        p1.vender(2);
        p1.exibirDados();
        System.out.println();


    }
}
