package controlegastos.modelo;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, double valor, String data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    public Receita(String nome, String descricao, double valor, Categoria categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public String getTipo() {
        return "RECEITA";
    }

    @Override
    public double calcularEfeitoNoSaldo() {
        return valor;
    }

    @Override
    public String valorFormatadoParaExtrato() {
        return "+" + String.format("%.2f", valor);
    }
}