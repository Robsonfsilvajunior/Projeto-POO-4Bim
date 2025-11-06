// ==========================
//    SISTEMA DE ALUNOS
//        por Robinho
//      Versão Turbinada
// ==========================
// Esse programa foi modificado com carinho
// para ficar com a sua cara. Aproveite!
import java.util.InputMismatchException;
import java.util.Scanner;

import Classes.Aluno;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        String opcao;
        do{
            System.out.println("\n***** MENU PRINCIPAL *****");
            System.out.println("[1] Cadastrar novo aluno");
            System.out.println("[2] Mostrar todos os alunos");
            System.out.println("[3] Editar informações de um aluno");
            System.out.println("[4] Remover aluno do sistema");
            System.out.println("[0] Sair do programa");
            System.out.print("Selecione uma opção: ");
            opcao = sc.nextLine();

            switch (opcao) {
                case "1" -> {
                    System.out.println("=== Cadastro de Aluno: Preencha os Dados ===");
                    String nome, curso;
                    int idade;

                    while (true) {
                        System.out.print("Nome completo: ");
                        nome = sc.nextLine().trim();
                        if (!nome.isEmpty())
                            break;
                        System.out.println("Tem certeza que não vai digitar o nome? Tenta de novo!");
                    }

                    while (true) {
                        System.out.print("Curso ou área: ");
                        curso = sc.nextLine().trim();
                        if (!curso.isEmpty())
                            break;
                        System.out.println("Opa! Esqueceu o curso, digita aí!");
                    }

                    while (true) {
                        System.out.print("Idade (só número, beleza?): ");
                        try {
                            idade = sc.nextInt();
                            sc.nextLine();
                            if (idade > 0 && idade < 120)
                                break;
                            System.out.println("Escolhe uma idade entre 1 e 119!");
                        } catch (InputMismatchException e) {
                            System.out.println("Só aceita número inteiro para idade!");
                            sc.nextLine();
                        }
                    }
                    
                    Aluno aluno = new Aluno();
                    
                    aluno.setNome(nome);
                    aluno.setCurso(curso);
                    aluno.setIdade(idade);
                    aluno.inserirAluno();
                    break;
                }
                case "2" -> {
                    System.out.println("==== TODOS OS ALUNOS CADASTRADOS ====");
                    Aluno.listarAlunos();
                }
                case "3" -> {
                    System.out.println("===== Edição de Cadastro =====");
                    int id, idade;
                    String nome, curso;

                    while (true) {
                        System.out.print("ID do aluno que deseja editar: ");
                        try {
                            id = sc.nextInt();
                            sc.nextLine();
                            if (id > 0)
                                break;
                            System.out.println("ID deve ser maior que zero.");
                        } catch (InputMismatchException e) {
                            System.out.println("Digite um número inteiro válido para o ID.");
                            sc.nextLine();
                        }
                    }

                    while (true) {
                        System.out.print("Novo nome (deixa igual para não mudar): ");
                        nome = sc.nextLine().trim();
                        if (!nome.isEmpty())
                            break;
                        System.out.println("Tem que ter algum nome!");
                    }

                    while (true) {
                        System.out.print("Novo curso (deixa igual para não mudar): ");
                        curso = sc.nextLine().trim();
                        if (!curso.isEmpty())
                            break;
                        System.out.println("Preciso de um curso válido!");
                    }

                    while (true) {
                        System.out.print("Nova idade: ");
                        try {
                            idade = sc.nextInt();
                            sc.nextLine();
                            if (idade > 0 && idade < 120)
                                break;
                            System.out.println("Digite uma idade válida (1 a 119).");
                        } catch (InputMismatchException e) {
                            System.out.println("Digite um número inteiro válido.");
                            sc.nextLine();
                        }
                    }

                    Aluno aluno = new Aluno();

                    aluno.setId(id);
                    aluno.setNome(nome);
                    aluno.setCurso(curso);
                    aluno.setIdade(idade);
                    aluno.atualizarAluno();
                }
                case "4" -> {
                    System.out.println("===== Excluir Aluno =====");
                    int id;

                    while (true) {
                        System.out.print("ID do aluno para excluir: ");
                        try {
                            id = sc.nextInt();
                            sc.nextLine();
                            if (id > 0)
                                break;
                            System.out.println("ID deve ser maior que zero.");
                        } catch (InputMismatchException e) {
                            System.out.println("Digite um número inteiro válido.");
                            sc.nextLine();
                        }
                    }

                    Aluno aluno = new Aluno();
                    aluno.setId(id);
                    aluno.excluirAluno();
                }
                case "0" -> System.out.println("Até logo! Prog continua, você manda!");
                default -> System.out.println("Opção não encontrada! Tenta de novo, fera.");
            }

        }while (opcao.equals("0") == false);

        sc.close();
    }
}
