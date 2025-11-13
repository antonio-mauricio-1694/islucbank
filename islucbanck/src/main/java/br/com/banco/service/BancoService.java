package br.com.banco.service;


import br.com.banco.model.Conta;
import java.util.ArrayList;
import java.util.List;

public class BancoService {

    private String nome;
    private List<Conta> contas = new ArrayList<>();

    public BancoService(String nome) {
        this.nome = nome;
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void listarContas() {
        System.out.println("=== Contas do Banco " + nome + " ===");
        for (Conta conta : contas) {
            System.out.println("Cliente: " + conta.getCliente().getNome() +
                    " | Agência: " + conta.getAgencia() +
                    " | Conta: " + conta.getNumero() +
                    " | Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
        }
    }
}
