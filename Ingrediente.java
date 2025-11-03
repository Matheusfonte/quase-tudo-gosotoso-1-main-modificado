public class Ingrediente extends EntidadeRaiz {
    private String quantidade;

    public Ingrediente(int id, String nome, String quantidade) {
        super(id, nome);
        this.quantidade = quantidade;

    }

    public String getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(String quantidade) {
        this.quantidade = quantidade;
    }

    public String toString() {
        return id + " - " + descricao + " (" + quantidade + ")";
    }
}
