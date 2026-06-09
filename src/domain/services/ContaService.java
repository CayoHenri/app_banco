package domain.services;

import domain.model.Conta;
import domain.model.TipoConta;
import ui.Menu;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class ContaService {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Menu menu = new Menu();
    Locale locale;
    DateTimeFormatter dateFormat;

    public ContaService() {
        this.locale = Locale.of("pt", "BR");
        this.dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss", locale);
    }

    public Conta criarConta() {
        TipoConta tipoConta = menu.showTipoConta();
        return new Conta(tipoConta);
    }

    public void acoes(Conta conta) {
        while (true) {
            menu.showMenu();
            int opcao = menu.getMenuOption();

            switch (opcao) {
                case 1 -> depositar(conta);
                case 2 -> sacar(conta);
                case 3 -> transferir(conta);
                case 4 -> consultarSaldo(conta);
                case 5 -> mostrarExtrato(conta);
                case 0 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void consultarSaldo(Conta conta) {
        System.out.println("\n=== SALDO ===");
        System.out.printf("Saldo atual: R$ %.2f%n", conta.getSaldo());
    }

    private void depositar(Conta conta) {
        try {
            System.out.println("\n=== DEPÓSITO ===");
            System.out.print("Digite o valor: ");
            BigDecimal valor = new BigDecimal(scanner.nextLine());
            validarValor(valor);
            conta.depositar(valor);
            System.out.println("Depósito realizado com sucesso.");
            consultarSaldo(conta);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void sacar(Conta conta) {
        try {
            System.out.println("\n=== SAQUE ===");
            System.out.print("Digite o valor: ");
            BigDecimal valor = new BigDecimal(scanner.nextLine());
            validarValor(valor);
            compararSaldo(valor, conta.getSaldo());
            conta.sacar(valor);
            System.out.println("Saque realizado com sucesso.");
            consultarSaldo(conta);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void transferir(Conta conta) {
        try {
            System.out.println("\n=== TRANSFERÊNCIA ===");
            TipoConta tipoConta = menu.showTipoConta();
            System.out.println("Digite o valor a transferir: ");
            BigDecimal valor = BigDecimal.valueOf(scanner.nextDouble());
            validarValor(valor);
            compararSaldo(valor, conta.getSaldo());
            conta.transferir(valor);
            System.out.println("Transferencia realizada com sucesso para " + tipoConta + ".");
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

    }

    private void mostrarExtrato(Conta conta) {
        System.out.println("\n=== EXTRATO ===");
        for (var transacao : conta.getTransacoes()) {
            System.out.println("--------------------------");
            System.out.println("Tipo: " + transacao.getTipoTransacao());
            System.out.println("Descrição: " + transacao.getDescricao());
            System.out.printf("Valor: R$ %.2f%n", transacao.getValor());
            String dataFormatada = dateFormat.format(transacao.getDataTransacao());
            System.out.printf("Data: %s%n", dataFormatada);
        }
    }

    private void validarValor(BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("O valor deve ser maior que zero.");
        }
    }

    private void compararSaldo(BigDecimal valor, BigDecimal saldo) {
        if (saldo.compareTo(valor) < 0) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
    }
}