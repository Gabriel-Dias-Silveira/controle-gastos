package controlegastos.excecoes;

// 3a regra: valor menor ou igual a zero (zero e negativos sao invalidos)
public class ValorInvalidoException extends ControleGastosException {
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}