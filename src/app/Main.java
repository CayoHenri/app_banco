package app;

import domain.model.Conta;
import domain.model.Pessoa;
import domain.services.ContaService;
import domain.services.PessoaService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bem vindo a aplicação bancária");
        System.out.println("Primeiro vamos criar a conta");
        ContaService contaService = new ContaService();
        Conta conta = contaService.criarConta();
        System.out.println("Agora informe suas informações");
        PessoaService pessoaService = new PessoaService();
        Pessoa pessoa = pessoaService.criarPessoa(conta);
        pessoaService.showInfo(pessoa);
        contaService.acoes(conta);
    }
}