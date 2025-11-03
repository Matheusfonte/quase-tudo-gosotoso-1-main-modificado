import java.util.ArrayList;

public class Comentario {
    private int id; // id do comentário
    private String texto; // texto que o usuário escreveu
    private Usuario autor; // quem fez o comentário
    private Receita receita; // em qual receita foi feito o comentário

    private ArrayList<Comentario> Comentario; // lista de respostas a este comentário

    public Comentario(int id, String texto, Usuario autor, Receita receita) {
        this.id = id;
        this.texto = texto;
        this.autor = autor;
        this.receita = receita;
        this.Comentario = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public Usuario getAutor() {
        return autor;
    }

    public Receita getReceita() {
        return receita;
    }

    public ArrayList<Comentario> getRespostas() {
        return Comentario;
    }

    public void adicionarResposta(Comentario resposta) {
        this.Comentario.add(resposta);
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public void setId(int id) {
        this.id = id;
    }
}
