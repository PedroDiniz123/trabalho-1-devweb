package com.devweb;

import com.devweb.dao.AlunoDAO;
import com.devweb.model.Aluno;
import com.devweb.util.FabricaDeDAOs;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Long id;
        String nome;
        String sobrenome;
        String email;
        String matricula;

        Scanner scanner = new Scanner(System.in);

        AlunoDAO dao = FabricaDeDAOs.getDAO(AlunoDAO.class);
        Aluno aluno = null;

        boolean continua = true;
        while (continua) {
            System.out.println('\n' + "O que você deseja fazer?");
            System.out.println('\n' + "1. Cadastrar um aluno");
            System.out.println("2. Alterar um aluno");
            System.out.println("3. Remover um aluno");
            System.out.println("4. Listar todos os alunos");
            System.out.println("5. Sair");

            System.out.println("Digite um número: ");

            int opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do aluno: ");
                    nome = scanner.next();
                    System.out.println("Digite o sobrenome do aluno: ");
                    sobrenome = scanner.next();
                    System.out.println("Digite o email do aluno: ");
                    email = scanner.next();
                    System.out.println("Digite o matricula do aluno: ");
                    matricula = scanner.next();

                    aluno = new Aluno(nome, sobrenome, email, matricula);

                    dao.inclui(aluno);

                    System.out.println("Aluno numero " + aluno.getId() + " cadastrado com sucesso!");
                    break;
                case 2:

                    System.out.println("Digite o id do aluno: ");
                    id = scanner.nextLong();

                    try {
                        aluno = dao.recuperaUmAluno(id);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                        break;
                    }

                    System.out.println("O que você deseja alterar? ");
                    System.out.println("\n1. Nome");
                    System.out.println("2. Sobrenome");
                    System.out.println("3. E-mail");
                    System.out.println("4. Matrícula");

                    System.out.println("\n Digite o número da opção: ");
                    int opcao2 = scanner.nextInt();

                    String[] opcoes = {"Nome", "Sobrenome", "E-mail", "Matricula"};
                    System.out.println("Digite o valor novo do campo " + opcoes[opcao2-1].toLowerCase() + ": ");
                    String valor = scanner.next();

                    switch(opcao2) {
                        case 1 -> aluno.setNome(valor);
                        case 2 -> aluno.setSobrenome(valor);
                        case 3 -> aluno.setEmail(valor);
                        case 4 -> aluno.setMatricula(valor);
                        default -> System.out.println("Opção inválida");
                    }

                    dao.altera(aluno);
                    System.out.println("Aluno numero " + aluno.getId() + " alterado com sucesso!");
                    break;
                case 3:
                    System.out.println("Digite o id do aluno: ");
                    id = scanner.nextLong();

                    try {
                        aluno = dao.recuperaUmAluno(id);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                        break;
                    }

                    dao.exclui(id);
                    System.out.println("Aluno numero " + id + " removido.");
                    break;
                case 4:
                    System.out.println("Buscando alunos...\n");
                    List<Aluno> alunos = dao.recuperaAlunos();

                    for (Aluno alunoBuscado : alunos) {
                        System.out.println(alunoBuscado + "\n");
                    }
                case 5:
                    continua = false;
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        }
    }
}
