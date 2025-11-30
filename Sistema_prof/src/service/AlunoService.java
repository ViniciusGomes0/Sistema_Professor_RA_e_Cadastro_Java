package service;

import dao.AlunoDAO;
import model.Aluno;
import java.util.List;

public class AlunoService {

    private AlunoDAO dao = new AlunoDAO();

    public void adicionarAluno(String nome, int ra, int professorId) {
        dao.adicionarAluno(new Aluno(nome, ra, professorId));
    }

    public void removerAluno(int ra, int professorId) {
        dao.removerAluno(ra, professorId);
    }

    public void adicionarNota(int ra, double nota, int professorId) {
        dao.adicionarNota(ra, nota, professorId);
    }

    public List<Aluno> listarAlunos(int professorId) {
        return dao.listarAlunos(professorId);
    }

    public double mediaTurma(int professorId) {
        return dao.calcularMedia(professorId);
    }
}
