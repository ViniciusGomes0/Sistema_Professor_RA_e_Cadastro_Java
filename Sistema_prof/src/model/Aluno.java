package model;

public class Aluno {
    private int id;
    private String nome;
    private int ra;
    private Double nota;
    private int professorId;

    public Aluno(int id, String nome, int ra, Double nota, int professorId) {
        this.id = id;
        this.nome = nome;
        this.ra = ra;
        this.nota = nota;
        this.professorId = professorId;
    }

    public Aluno(String nome, int ra, int professorId) {
        this.nome = nome;
        this.ra = ra;
        this.professorId = professorId;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public int getRa() { return ra; }
    public Double getNota() { return nota; }
    public int getProfessorId() { return professorId; }
}
