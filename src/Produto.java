/**
 * Classe que representa um produto.
 * Demonstra encapsulamento por meio de atributos privados e metodos de acesso.
 */
public class Produto {
    private String nome;
    private double preco;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        } else {
            System.out.println("Preco invalido. O valor nao pode ser negativo.");
        }
    }
}
