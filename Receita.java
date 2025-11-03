import java.util.ArrayList;

public class Receita {
    private int id; // id da receita
    private String titulo; // nome da receita
    private String descricao; // descrição da receita
    private Categoria categoria; // a categoria que essa receita pertence
    private Usuario autor; // o autor da receita

    private ArrayList<Receita> receitas; // lista de receitas
    private ArrayList<Ingrediente> ingredientes; // lista de ingredientes da receita
    private ArrayList<Comentario> comentarios; // lista de comentários da receita


    public Receita(int id, String titulo, String descricao, Categoria categoria, Usuario autor) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.autor = autor;
        
        this.receitas = new ArrayList<>();
        this.ingredientes = new ArrayList<>();
        this.comentarios = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<Receita> getReceitas() {
        return receitas;
    }

    public ArrayList<Ingrediente> getIngredientes() {
        return ingredientes;
    }

    public ArrayList<Comentario> getComentarios() {
        return comentarios;
    }

    public void adicionarIngrediente(Ingrediente ingrediente) {
        this.ingredientes.add(ingrediente);
    }

    public void adicionarComentario(Comentario comentario) {
        this.comentarios.add(comentario);
    }

}