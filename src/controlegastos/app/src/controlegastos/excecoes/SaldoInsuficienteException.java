package controlegastos.excecoes;

//saldo da conta negativo
public class SaldoInsuficienteException extends ControleGastosException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}