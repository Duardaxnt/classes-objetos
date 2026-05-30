/**
 * Exercicio 5 - Heranca e Polimorfismo.
 * Demonstra reutilizacao de codigo e comportamento diferente para objetos relacionados.
 */
public class Exercicio5HerancaPolimorfismo {
    public static void main(String[] args) {
        // Cria referencias do tipo Funcionario.
        Funcionario funcionario = new Funcionario("Marina", 3000.0);
        Funcionario gerente = new Gerente("Roberto", 5000.0);

        System.out.println("=== Exercicio 5 - Heranca e Polimorfismo ===");
        System.out.println(funcionario.getNome() + " - Bonus: R$ " + funcionario.calcularBonus());
        System.out.println(gerente.getNome() + " - Bonus: R$ " + gerente.calcularBonus());

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Heranca: Gerente reaproveita atributos e comportamentos de Funcionario.");
        System.out.println("- Sobrescrita: Gerente redefine calcularBonus().");
        System.out.println("- Polimorfismo: a referencia Funcionario chama comportamentos diferentes.");
    }
}
