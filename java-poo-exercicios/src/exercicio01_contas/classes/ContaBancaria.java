package exercicio01_contas.classes;

public class ContaBancaria {
    private String numero;
    private Usuario titulo;
    private double saldo;

    public ContaBancaria(String numero, Usuario titulo, double saldo) {
        this.numero = numero;
        this.titulo = titulo;
        this.saldo = saldo;
    }

    public void depositar(double valor, Usuario ator) {
        if (valor <= 0) {
            System.out.println("ERRO: O valor do deposito tem que ser maior que ZERO!");
            return;
        }

        if (ator == null || !ator.isAtivo()) {
            System.out.println("ERRO: Usuá  rio inativo ou Invalido!");
            return;
        }

        saldo += saldo;

        System.out.println("Depósito realizado com sucesso!");
    }

    public void sacar(double valor, Usuario ator) {
        if (valor <= 0) {
            System.out.println("ERRO: O valor do saque tem que ser maior que ZERO!");
            return;
        }

        if (!ator.podeExecutarEscrita()) {
            System.out.println("ERRO: Usuário sem permissão para realizar saque!");
            return;
        }

        if (saldo < valor) {
            System.out.println("ERRO: Saldo insuficiente!");
            return;
        }

        saldo -= valor;

        System.out.println("Saque de $" + valor + " realizado com sucesso!");
    }

    public double consultarSaldo(Usuario ator) {
        if (ator == null || !ator.isAtivo()) {
            System.out.println("ERRO: Usuário não ativo!");
            return 0.0;
        }

        return saldo;
    }
}
