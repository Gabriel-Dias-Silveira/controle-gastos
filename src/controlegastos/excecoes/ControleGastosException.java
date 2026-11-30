package controlegastos.excecoes;

// Classe base das excecoes do sistema; estende Exception do Java
public class ControleGastosException extends Exception {
    public ControleGastosException(String mensagem) {
        super(mensagem);
    }
}