public class Main {
    public static void main(String[] args) {

        Produto produto1 = new Produto("Mouse Gamer", 150.0, 10);

        produto1.venderProduto(3);

        produto1.exibirInfo();

        produto1.nome = "Mouse RGB";
        produto1.quantidade = 50;

        System.out.println("Novo nome: " + produto1.nome);
        System.out.println("Nova quantidade: " + produto1.quantidade);
    }
}
