/**
 * Exercicio 6 - Sistema de Veiculos.
 * Demonstra polimorfismo com referencias da superclasse Veiculo.
 */
public class Exercicio6SistemaVeiculos {
    public static void main(String[] args) {
        // Usa referencias do tipo Veiculo para apontar para objetos diferentes.
        Veiculo veiculo1 = new Carro();
        Veiculo veiculo2 = new Bicicleta();

        System.out.println("=== Exercicio 6 - Sistema de Veiculos ===");
        veiculo1.mover();
        veiculo2.mover();

        // Explicacao breve dos conceitos usados.
        System.out.println("\nConceitos utilizados:");
        System.out.println("- Heranca: Carro e Bicicleta derivam de Veiculo.");
        System.out.println("- Sobrescrita: cada classe redefine mover().");
        System.out.println("- Polimorfismo: a mesma referencia chama comportamentos distintos.");
    }
}
