package model;

public class Professor {
    private int id;
    private String nome;
    private int ra;
    private String senha;

    public Professor(int id, String nome, int ra, String senha) {
        this.id = id;
        this.nome = nome;
        this.ra = ra;
        this.senha = senha;
    }

    public Professor(String nome, int ra, String senha) {
        this.nome = nome;
        this.ra = ra;
        this.senha = senha;
    }

    public String getNome() { return nome; }
    public int getId() { return id; }
    public int getRa() { return ra; }
    public String getSenha() { return senha; }
}
