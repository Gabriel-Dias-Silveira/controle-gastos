package controlegastos.excecoes;

// valor menor ou igual a zero
public class ValorInvalidoException extends ControleGastosException {
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}