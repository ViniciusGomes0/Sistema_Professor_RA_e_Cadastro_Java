import model.Professor;
import service.ProfessorService;
import view.Menu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProfessorService service = new ProfessorService();

        System.out.println("==== SISTEMA ESCOLAR =====");

        Professor professor = null;

        while (professor == null) {
            System.out.print("RA: ");
            int ra = sc.nextInt();
            sc.nextLine();

            System.out.print("Senha: ");
            String senha = sc.nextLine();

            professor = service.login(ra, senha);

            if (professor == null) {
                System.out.println("RA ou senha incorretos.");

                System.out.print("Deseja criar conta? (s/n): ");
                String op = sc.nextLine();

                if (op.equalsIgnoreCase("s")) {
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Nova senha: ");
                    String novaSenha = sc.nextLine();

                    service.registrarProfessor(nome, ra, novaSenha);
                    System.out.println("Conta criada! Faça login agora.");
                }
            }
        }

        System.out.println("\nLogin bem-sucedido! Bem-vindo, " + professor.getNome());
        System.out.println("Entrando no menu...\n");


        Menu menu = new Menu(professor);
        menu.iniciar();
    }
}
