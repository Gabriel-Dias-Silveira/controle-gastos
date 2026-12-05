package controlegastos.modelo;

public abstract class Transacao {
    private static int proximoId = 1;

    protected int identificador;
    protected String nome;
    protected String descricao;
    protected double valor;
    protected String data;
    protected Categoria categoria;

    public Transacao(String nome, String descricao, double valor, String data, Categoria categoria) {
        this.identificador = 0; // so ganha ID quando for efetivamente inserida na conta
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public Transacao(String nome, String descricao, double valor, Categoria categoria) {
        this(nome, descricao, valor, "Hoje", categoria);
    }

    public void atribuirId() {
        if (this.identificador == 0) {
            this.identificador = proximoId++;
        }
    }
    //Getters e setters
    public int getIdentificador() {
        return identificador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public abstract String getTipo();



    public abstract double calcularEfeitoNoSaldo();

    public String valorFormatadoParaExtrato() {
        return String.format("%.2f", valor);
    }

    @Override
    public String toString() {
        return String.format("#%d [%s] %s (%s) - R$ %.2f", identificador, getTipo(), nome, categoria, valor);
    }
}