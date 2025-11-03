import java.util.ArrayList;

public class Usuario {
    private int id; // id do usuário
    private String nome; // nome do usuário
    private String email; // email do usuário
    
    private ArrayList<Receita> receitas; // lista de receitas criadas pelo usuário

    // construtor que cria o usuário já com id, nome e email
    public Usuario(int id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.receitas = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Receita> getReceitas() {
        return receitas;
    }

    public void adicionarReceita(Receita receita) {
        this.receitas.add(receita);
    }
}