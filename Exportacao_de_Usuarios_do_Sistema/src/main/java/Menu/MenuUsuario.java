package Menu;

import Enums.Execoes;
import Rotina.Rotina;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MenuUsuario {
    Scanner sc = new Scanner(System.in);

    public void menuInterface () {
        boolean continuarLoop = false;
        String nome = "", email = "";
        Integer idade = 0;
        Rotina rot = new Rotina();
        do {
            continuarLoop = false;

            System.out.println("Insira seu nome:");
            try {
                nome = sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(Execoes.ERRO.getMensagemUsuario());
                continuarLoop = true;
            }
            rot.setNomeUsuario(nome);

            System.out.println("Insira seu email:");
            try {
                email = sc.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(Execoes.ERRO.getMensagemUsuario());
                continuarLoop = true;
            }
            rot.setEmailUsuario(email);

            System.out.println("Insira sua idade:");
            try {
                idade = sc.nextInt();
                sc.nextLine();

                if (idade <= 0) {
                    System.out.println("Adicione um valor válido para a idade!");
                    continuarLoop = true;
                }
            } catch (InputMismatchException e) {
                System.out.println(Execoes.ERRO.getMensagemUsuario());
                sc.nextLine();
                continuarLoop = true;
            }
            rot.setIdadeUsuario(idade);

        } while (continuarLoop);


        rot.salvarUsuario();
        rot.exibirInformacoes();
    }
}