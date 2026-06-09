package domain.services;

import domain.model.Conta;
import domain.model.Pessoa;

import java.util.Scanner;

public class PessoaService {
    public Pessoa criarPessoa(Conta conta) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.next();
        if (nome.isEmpty()) {
            System.out.println("O nome é obrigatório");
            return null;
        }
        return new Pessoa(nome, conta);
    }

    public void showInfo(Pessoa pessoa) {
        System.out.println("***********************");
        System.out.println("Dados iniciais do cliente:");
        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Tipo de Conta: " + pessoa.getConta().getTipoConta());
        System.out.println("Saldo inicial: " + pessoa.getConta().getSaldo());
        System.out.println("***********************");
    }
}
