package service;

import dao.ProfessorDAO;
import model.Professor;

public class ProfessorService {

    private ProfessorDAO dao = new ProfessorDAO();

    public Professor login(int ra, String senha) {
        return dao.login(ra, senha);
    }

    public Professor buscarPorRA(int ra) {
        return dao.buscarPorRA(ra);
    }

    public void registrarProfessor(String nome, int ra, String senha) {
        dao.registrarProfessor(nome, ra, senha);
    }
}
