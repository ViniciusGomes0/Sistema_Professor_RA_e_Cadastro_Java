package dao;

import model.Professor;
import java.sql.*;

public class ProfessorDAO {

    private Connection conn;

    public ProfessorDAO() {
        try {
            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sistema_escolar",
                    "root",
                    "1234"
            );
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Verifica se o RA existe
    public Professor buscarPorRA(int ra) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM professor WHERE ra = ?"
            );
            stmt.setInt(1, ra);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Professor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("ra"),
                        rs.getString("senha")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Login
    public Professor login(int ra, String senha) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "SELECT * FROM professor WHERE ra = ? AND senha = ?"
            );
            stmt.setInt(1, ra);
            stmt.setString(2, senha);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Professor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getInt("ra"),
                        rs.getString("senha")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Registrar professor novo
    public void registrarProfessor(String nome, int ra, String senha) {
        try {
            PreparedStatement stmt = conn.prepareStatement(
                    "INSERT INTO professor (nome, ra, senha) VALUES (?, ?, ?)"
            );
            stmt.setString(1, nome);
            stmt.setInt(2, ra);
            stmt.setString(3, senha);

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
