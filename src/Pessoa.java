/**
 * Classe que representa uma pessoa.
 */
public class Pessoa {
    // Atributos da classe.
    String nome;
    int idade;
    String cidade;

    /**
     * Exibe os dados do objeto no console.
     */
    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Cidade: " + cidade);
    }
}
