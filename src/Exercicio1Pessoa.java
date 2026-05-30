/**
 * Exercicio 1 - Classe Pessoa.
 * Demonstra criacao de objeto, atribuicao de valores e chamada de metodo.
 */
public class Exercicio1Pessoa {
    public static void main(String[] args) {
        // Instancia um objeto da classe Pessoa.
        Pessoa pessoa = new Pessoa();

        // Atribui valores aos atributos do objeto.
        pessoa.nome = "Eduarda";
        pessoa.idade = 20;
        pessoa.cidade = "Jo\u00E3o Pessoa";

        // Exibe os dados no console.
        System.out.println("=== Exercicio 1 - Classe Pessoa ===");
        pessoa.exibirDados();

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Classe: modelo que define atributos e comportamentos.");
        System.out.println("- Objeto: instancia criada a partir da classe Pessoa.");
        System.out.println("- Metodo: exibirDados() organiza a exibicao das informacoes.");
    }
}
