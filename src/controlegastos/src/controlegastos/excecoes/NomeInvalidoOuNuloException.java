package controlegastos.excecoes;

//sem nome/descricao ou invalido (so espaços)
public class NomeInvalidoOuNuloException extends ControleGastosException {
    public NomeInvalidoOuNuloException(String mensagem) {
        super(mensagem);
    }
}