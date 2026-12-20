package exercicio01_contas.main;

import exercicio01_contas.classes.ContaBancaria;
import exercicio01_contas.classes.Usuario;

public class Main {
    public static void main(String[] args) {
        Usuario admin = new Usuario("Lucas Admin", "admin@exemplo.com", "ADMIN");
        Usuario leitor = new Usuario("Ana Leitura", "ana@exemplo.com", "LEITURA");

        ContaBancaria conta = new ContaBancaria("123", admin, 100.0);

        conta.sacar(100.0, leitor);                  // deve bloquear por permissão
        conta.sacar(100.0, admin);                   // deve sacar e ir a 0.0
        conta.sacar(10.0, admin);                    // deve bloquear por saldo insuficiente
        conta.depositar(250.0, admin);               // deve depositar
        System.out.println(conta.consultarSaldo(admin));

        leitor.desativar();
        conta.consultarSaldo(leitor);                // deve bloquear por inatividade
    }
}
