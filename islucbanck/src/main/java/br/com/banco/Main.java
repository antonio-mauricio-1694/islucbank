package br.com.banco;





import br.com.banco.model.Cliente;
import br.com.banco.model.Conta;
import br.com.banco.model.ContaCorrente;
import br.com.banco.model.ContaPoupanca;
import br.com.banco.service.BancoService;

public class Main {
    public static void main(String[] args) {

        BancoService banco = new BancoService("Banco Desafio Java");

        Cliente maria = new Cliente("Maria");
        Cliente joao = new Cliente("João");

        Conta ccMaria = new ContaCorrente(maria);
        Conta poupancaMaria = new ContaPoupanca(maria);
        Conta ccJoao = new ContaCorrente(joao);

        banco.adicionarConta(ccMaria);
        banco.adicionarConta(poupancaMaria);
        banco.adicionarConta(ccJoao);

        ccMaria.depositar(1000);
        ccMaria.transferir(200, ccJoao);
        ccMaria.transferir(100, poupancaMaria);

        ccMaria.imprimirExtrato();
        poupancaMaria.imprimirExtrato();
        ccJoao.imprimirExtrato();

        banco.listarContas();
    }
}
