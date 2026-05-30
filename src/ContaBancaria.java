/**
 * Classe que representa uma conta bancaria simples.
 * Utiliza construtor e metodos para movimentacao do saldo.
 */
public class ContaBancaria {
    private String titular;
    private double saldo;

    /**
     * Construtor da conta bancaria.
     *
     * @param titular nome do titular da conta
     * @param saldoInicial valor inicial da conta
     */
    public ContaBancaria(String titular, double saldoInicial) {
        this.titular = titular;
        this.saldo = saldoInicial;
    }

    /**
     * Realiza um deposito se o valor for valido.
     *
     * @param valor valor a ser depositado
     */
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito de R$ " + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de deposito invalido.");
        }
    }

    /**
     * Realiza um saque se houver saldo suficiente.
     *
     * @param valor valor a ser sacado
     */
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque invalido.");
        } else if (valor > saldo) {
            System.out.println("Saldo insuficiente para sacar R$ " + valor + ".");
        } else {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " realizado com sucesso.");
        }
    }

    /**
     * Exibe o saldo atual da conta.
     */
    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo atual: R$ " + saldo);
    }
}
