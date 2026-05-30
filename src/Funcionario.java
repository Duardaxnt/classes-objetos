/**
 * Classe base que representa um funcionario.
 * Sera utilizada para demonstrar heranca e polimorfismo.
 */
public class Funcionario {
    protected String nome;
    protected double salario;

    /**
     * Construtor da classe Funcionario.
     *
     * @param nome nome do funcionario
     * @param salario salario do funcionario
     */
    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    /**
     * Calcula bonus de 10% do salario.
     *
     * @return valor do bonus
     */
    public double calcularBonus() {
        return salario * 0.10;
    }

    public String getNome() {
        return nome;
    }
}
