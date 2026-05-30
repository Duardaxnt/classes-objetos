/**
 * Classe derivada de Funcionario.
 * Sobrescreve o calculo do bonus para um percentual maior.
 */
public class Gerente extends Funcionario {
    public Gerente(String nome, double salario) {
        super(nome, salario);
    }

    /**
     * Sobrescreve o metodo da classe pai para retornar 20% do salario.
     *
     * @return valor do bonus do gerente
     */
    @Override
    public double calcularBonus() {
        return salario * 0.20;
    }
}
