import java.util.Random;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private int quantidadeEstoque;
    private int estoqueMinimo;

    public Produto(String nome){
        this.codigo = gerarCodigo();
        this.nome = nome;
        this.preco = 0.0;
        this.quantidadeEstoque = 0;
        this.estoqueMinimo = 10;
    }

    public void vender(int quantidade){
        if(quantidadeEstoque >= quantidade){
            this.quantidadeEstoque -= quantidade;

            if(verificarEstoqueBaixo()){
                System.out.println("Estoque baixo!");
            }

        }else{
            System.out.println("Estoque insuficiente!");
        }
    }

    public void setPreco(double preco) {
        if(preco >= 0){
            this.preco = preco;
        }else {
            System.out.println("Preco invalido!");
        }
    }  

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public String getNome() {
        return nome;
    }

    public int getCodigo(){
        return codigo;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        if (estoqueMinimo >= 0) {
            this.estoqueMinimo = estoqueMinimo;
        } else {
            System.out.println("Estoque minimo invalido!");
        }
    }

    private int gerarCodigo(){
        Random random = new Random();
        return random.nextInt(1, 100000);
    }

    public void repor(int quantidade){
        this.quantidadeEstoque += quantidade;
    }

    public double aplicarDesconto(double percentual){
        return preco - preco * (percentual / 100);
    }

    private boolean verificarEstoqueBaixo(){
        return this.quantidadeEstoque <  this.estoqueMinimo;
    }

    public void exibirDados() {
        System.out.println("=== Dados do Produto ===");
        System.out.println("Codigo: " + codigo);
        System.out.println("Nome: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidadeEstoque);
        
        if (verificarEstoqueBaixo()) {
            System.out.println("Estoque baixo!");
        } 

        System.out.println("========================");
    }

}
