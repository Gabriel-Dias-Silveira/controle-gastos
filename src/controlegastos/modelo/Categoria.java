package controlegastos.modelo;

public class Categoria {
    private String nome;
    private String tipo; // "RECEITA" ou "DESPESA"

    public Categoria(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return nome;
    }
}