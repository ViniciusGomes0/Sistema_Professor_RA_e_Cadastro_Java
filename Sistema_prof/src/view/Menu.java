package view;

import model.Aluno;
import model.Professor;
import service.AlunoService;

import java.util.Scanner;
import java.util.List;

public class Menu {

    private Scanner sc = new Scanner(System.in);
    private AlunoService service = new AlunoService();
    private Professor professor;

    public Menu(Professor professor) {
        this.professor = professor;
    }

    public void iniciar() {
        while (true) {

            System.out.println("\n====== MENU ======");
            System.out.println("1 - Adicionar aluno");
            System.out.println("2 - Remover aluno");
            System.out.println("3 - Adicionar nota");
            System.out.println("4 - Listar alunos");
            System.out.println("5 - Relatório da turma");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            String entrada = sc.nextLine();

            int opcao;
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
                continue;
            }

            switch (opcao) {

                case 1 -> adicionarAluno();
                case 2 -> removerAluno();
                case 3 -> adicionarNota();
                case 4 -> listarAlunos();
                case 5 -> relatorioTurma();
                case 0 -> {
                    System.out.println("\nEncerrando o sistema...");
                    return;
                }
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    private void adicionarAluno() {
        System.out.print("Nome do aluno: ");
        String nome = sc.nextLine();

        System.out.print("RA do aluno: ");
        String entradaRa = sc.nextLine();

        int ra;
        try {
            ra = Integer.parseInt(entradaRa);
        } catch (NumberFormatException e) {
            System.out.println("RA inválido.");
            return;
        }

        service.adicionarAluno(nome, ra, professor.getId());
        System.out.println("Aluno adicionado com sucesso!");
    }

    private void removerAluno() {
        System.out.print("RA do aluno: ");
        String entrada = sc.nextLine();

        int ra;
        try {
            ra = Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            System.out.println("RA inválido.");
            return;
        }

        service.removerAluno(ra, professor.getId());
        System.out.println("Aluno removido.");
    }

    private void adicionarNota() {
        System.out.print("RA do aluno: ");
        String entradaRa = sc.nextLine();

        int ra;
        try {
            ra = Integer.parseInt(entradaRa);
        } catch (Exception e) {
            System.out.println("RA inválido.");
            return;
        }

        System.out.print("Nota: ");
        String entradaNota = sc.nextLine();

        double nota;
        try {
            nota = Double.parseDouble(entradaNota);
        } catch (Exception e) {
            System.out.println("Nota inválida.");
            return;
        }

        service.adicionarNota(ra, nota, professor.getId());
        System.out.println("Nota registrada!");
    }

    private void listarAlunos() {
        System.out.println("\n--- Lista de Alunos ---");

        List<Aluno> alunos = service.listarAlunos(professor.getId());

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        for (Aluno a : alunos) {
            System.out.println(
                    "Nome: " + a.getNome() +
                            " | RA: " + a.getRa() +
                            " | Nota: " + (a.getNota() != null ? a.getNota() : "Sem nota")
            );
        }
    }

    private void relatorioTurma() {
        System.out.println("\n--- Relatório da Turma ---");

        double media = service.mediaTurma(professor.getId());

        System.out.println("Média da turma: " + media);
    }
}
