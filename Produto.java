public class Produto {

    public String nome;
    private double preco;
    protected int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void venderProduto(int unidades) {
        if (unidades > quantidade) {
            System.out.println("Erro: estoque insuficiente.");
        } else {
            quantidade -= unidades;
            System.out.println("Venda realizada! Restam " + quantidade + " unidades.");
        }
    }

    public void exibirInfo() {
        System.out.println("Produto: " + nome);
        System.out.println("Quantidade: " + quantidade);
    }
}
