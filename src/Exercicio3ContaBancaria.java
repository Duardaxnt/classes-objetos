/**
 * Exercicio 3 - Conta Bancaria.
 * Demonstra construtor, metodos de negocio e validacoes basicas.
 */
public class Exercicio3ContaBancaria {
    public static void main(String[] args) {
        // Cria a conta com titular e saldo inicial.
        ContaBancaria conta = new ContaBancaria("Eduarda", 1000.0);

        System.out.println("=== Exercicio 3 - Conta Bancaria ===");
        conta.exibirSaldo();

        // Realiza operacoes na conta.
        conta.depositar(500.0);
        conta.sacar(200.0);
        conta.sacar(2000.0);

        // Exibe o saldo final.
        System.out.println("\nSaldo final:");
        conta.exibirSaldo();

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Construtor: inicializa a conta com dados obrigatorios.");
        System.out.println("- Metodos: depositar(), sacar() e exibirSaldo() definem comportamentos.");
        System.out.println("- Encapsulamento basico: os atributos foram protegidos com private.");
    }
}
