package controlegastos.excecoes;

// 4a regra: operacao deixaria o saldo da conta negativo
public class SaldoInsuficienteException extends ControleGastosException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}