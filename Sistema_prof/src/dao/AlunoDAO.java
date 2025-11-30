package dao;

import model.Aluno;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlunoDAO {

    private Connection conn;

    public AlunoDAO() {
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sistema_escolar",
                    "root",
                    "1234"
            );
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void adicionarAluno(Aluno aluno) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO aluno (nome, ra, professor_id) VALUES (?, ?, ?)"
            );
            stmt.setString(1, aluno.getNome());
            stmt.setInt(2, aluno.getRa());
            stmt.setInt(3, aluno.getProfessorId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar aluno: " + e.getMessage());
        }
    }

    public void removerAluno(int ra, int professorId) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "DELETE FROM aluno WHERE ra = ? AND professor_id = ?"
            );
            stmt.setInt(1, ra);
            stmt.setInt(2, professorId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao remover aluno: " + e.getMessage());
        }
    }

    public void adicionarNota(int ra, double nota, int professorId) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "UPDATE aluno SET nota = ? WHERE ra = ? AND professor_id = ?"
            );
            stmt.setDouble(1, nota);
            stmt.setInt(2, ra);
            stmt.setInt(3, professorId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao adicionar nota: " + e.getMessage());
        }
    }

    public List<Aluno> listarAlunos(int professorId) {
        List<Aluno> lista = new ArrayList<>();

        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM aluno WHERE professor_id = ?"
            );
            stmt.setInt(1, professorId);

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                lista.add(new Aluno(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("ra"),
                        rs.getDouble("nota"),
                        rs.getInt("professor_id")
                ));
            }

            return lista;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar alunos: " + e.getMessage());
        }
    }

    public double calcularMedia(int professorId) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT AVG(nota) AS media FROM aluno WHERE professor_id = ?"
            );
            stmt.setInt(1, professorId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) return rs.getDouble("media");
            return 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao calcular média: " + e.getMessage());
        }
    }
}
