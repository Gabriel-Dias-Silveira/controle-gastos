package controlegastos.excecoes;

//mãe
public class ControleGastosException extends Exception {
    public ControleGastosException(String mensagem) {
        super(mensagem);
    }
}