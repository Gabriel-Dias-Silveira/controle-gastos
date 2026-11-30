package controlegastos.excecoes;

// 1a regra: nome ou descricao nulo, vazio ou apenas espacos em branco
public class NomeInvalidoOuNuloException extends ControleGastosException {
    public NomeInvalidoOuNuloException(String mensagem) {
        super(mensagem);
    }
}