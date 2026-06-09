package ui;

import domain.model.TipoConta;

import java.util.Scanner;

public class Menu {
    private static final Scanner scanner = new Scanner(System.in);

    public TipoConta showTipoConta() {
        System.out.println("Selecione o tipo da conta:");
        TipoConta[] tipos = TipoConta.values();
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + " - " + tipos[i]);
        }
        while (true) {
            System.out.print("Digite uma opção: ");
            try {
                int option = scanner.nextInt();
                if (option >= 1 && option <= tipos.length) {
                    return tipos[option - 1];
                }
                System.out.println("Opção inválida.");
            } catch (Exception e) {
                System.out.println("Digite apenas números.");
                scanner.nextLine();
            }
        }
    }

    public void showMenu() {
        System.out.println("\n================================");
        System.out.println("         MENU PRINCIPAL");
        System.out.println("================================");
        System.out.println("1 - Depositar");
        System.out.println("2 - Sacar");
        System.out.println("3 - Transferir");
        System.out.println("4 - Consultar saldo");
        System.out.println("5 - Ver extrato");
        System.out.println("0 - Sair");
        System.out.println("================================");
    }

    public int getMenuOption() {
        while (true) {
            try {
                System.out.print("Digite uma opção: ");
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Digite apenas números.");
            }
        }
    }


}
