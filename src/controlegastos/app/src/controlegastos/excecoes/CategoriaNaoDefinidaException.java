package controlegastos.excecoes;

//sem categoria ou tipo inconpativel
public class CategoriaNaoDefinidaException extends ControleGastosException {
    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}