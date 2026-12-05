package controlegastos.modelo;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, double valor, String data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    public Despesa(String nome, String descricao, double valor, Categoria categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public String getTipo() {
        return "DESPESA";
    }

    @Override
    public double calcularEfeitoNoSaldo() {
        return -valor;
    }

    @Override
    public String valorFormatadoParaExtrato() {
        return "-" + String.format("%.2f", valor);
    }
}