package controlegastos.excecoes;

// 2a regra: categoria nao informada (null) ou de tipo incompativel
public class CategoriaNaoDefinidaException extends ControleGastosException {
    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}