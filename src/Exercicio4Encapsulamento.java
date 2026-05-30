/**
 * Exercicio 4 - Encapsulamento.
 * Demonstra o uso de getters e setters para controlar o acesso aos atributos.
 */
public class Exercicio4Encapsulamento {
    public static void main(String[] args) {
        // Cria um produto e define os valores usando setters.
        Produto produto = new Produto();
        produto.setNome("Notebook");
        produto.setPreco(3500.0);

        // Exibe os dados usando getters.
        System.out.println("=== Exercicio 4 - Encapsulamento ===");
        System.out.println("Nome do produto: " + produto.getNome());
        System.out.println("Preco do produto: R$ " + produto.getPreco());

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Encapsulamento: os atributos privados so podem ser acessados por metodos.");
        System.out.println("- Getters e setters: controlam leitura e alteracao dos dados.");
    }
}
