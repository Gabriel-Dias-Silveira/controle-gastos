package controlegastos.modelo;

import controlegastos.excecoes.CategoriaNaoDefinidaException;
import controlegastos.excecoes.NomeInvalidoOuNuloException;
import controlegastos.excecoes.SaldoInsuficienteException;
import controlegastos.excecoes.ValorInvalidoException;

public class Conta {
    private double saldo;
    protected String nomeDeUsuario;
    private Transacao[] transacoes = new Transacao[10000];
    private int qtdTransacoes = 0;

    public Conta() {
        this.saldo = 0.0;
    }

    public Conta(String nomeDeUsuario) {
        this.saldo = 0.0;
        this.nomeDeUsuario = nomeDeUsuario;
    }

    public String getNome() {
        return nomeDeUsuario;
    }

    public void setNome(String nome) {
        this.nomeDeUsuario = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getQtdTransacoes() {
        return qtdTransacoes;
    }

    public Transacao getTransacao(int indice) {
        if (indice < 0 || indice >= qtdTransacoes) {
            return null;
        }
        return transacoes[indice];
    }

    private Transacao buscarTransacao(int id) {
        for (int i = 0; i < qtdTransacoes; i++) {
            if (transacoes[i].getIdentificador() == id) {
                return transacoes[i];
            }
        }
        return null;
    }

    // Ordem de verificacao: (1) nome e descricao -> (2) categoria -> (3) valor
    private void validarDados(Transacao t)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException, ValorInvalidoException {

        // (1) Nome e descricao nao podem ser null, vazios ou so espacos (.trim().isEmpty())
        if (t.getNome() == null || t.getNome().trim().isEmpty()
                || t.getDescricao() == null || t.getDescricao().trim().isEmpty()) {
            throw new NomeInvalidoOuNuloException(
                    "Nome ou descricao invalido: nao pode ser nulo ou vazio.");
        }

        // (2) Categoria precisa existir e ter o mesmo tipo ("RECEITA" ou "DESPESA")
        Categoria cat = t.getCategoria();
        if (cat == null) {
            throw new CategoriaNaoDefinidaException("Categoria nao definida para a transacao.");
        }
        if (!t.getTipo().equalsIgnoreCase(cat.getTipo())) {
            throw new CategoriaNaoDefinidaException(
                    "Categoria '" + cat.getNome() + "' incompativel com " + t.getTipo() + ".");
        }

        // (3) Valor precisa ser estritamente maior que zero
        if (t.getValor() <= 0) {
            throw new ValorInvalidoException(
                    "Valor invalido (" + String.format("%.2f", t.getValor()) + "): deve ser maior que zero.");
        }
    }

    // (4) Verifica se o saldo apos a operacao ficaria negativo
    private void validarSaldo(double novoSaldo, String detalheOperacao) throws SaldoInsuficienteException {
        if (novoSaldo < 0) {
            throw new SaldoInsuficienteException(
                    "Saldo insuficiente para " + detalheOperacao
                            + ". Saldo atual: R$ " + String.format("%.2f", this.saldo)
                            + " | Saldo resultante seria: R$ " + String.format("%.2f", novoSaldo));
        }
    }

    public void inserirTransacao(Transacao t)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException,
            ValorInvalidoException, SaldoInsuficienteException {

        validarDados(t); // (1), (2), (3)

        double novoSaldo = this.saldo + t.calcularEfeitoNoSaldo();
        validarSaldo(novoSaldo, "inserir transacao"); // (4)

        if (qtdTransacoes >= transacoes.length) {
            System.out.println("Limite de transacoes atingido.");
            return;
        }

        // So altera saldo, gera ID e guarda no array depois de passar por tudo
        this.saldo = novoSaldo;
        t.atribuirId();
        transacoes[qtdTransacoes] = t;
        qtdTransacoes++;
    }

    // Sobrecarga + Coercao: int vira double automaticamente
    public void inserirReceita(String nome, String descricao, int valorInt, String data, Categoria cat)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException,
            ValorInvalidoException, SaldoInsuficienteException {

        double valorDouble = valorInt;
        inserirTransacao(new Receita(nome, descricao, valorDouble, data, cat));
    }

    public void atualizarTransacao(int id, String novoNome, String novaDescricao,
                                   double novoValor, Categoria novaCategoria)
            throws NomeInvalidoOuNuloException, CategoriaNaoDefinidaException,
            ValorInvalidoException, SaldoInsuficienteException {

        Transacao antiga = buscarTransacao(id);
        if (antiga == null) {
            throw new NomeInvalidoOuNuloException("Transacao com ID " + id + " nao encontrada.");
        }

        // Cria uma transacao temporaria para validar sem estragar a original se der erro
        Transacao teste;
        if (antiga instanceof Receita) {
            Receita r = (Receita) antiga;
            teste = new Receita(novoNome, novaDescricao, novoValor, r.getData(), novaCategoria);
        } else {
            teste = new Despesa(novoNome, novaDescricao, novoValor, antiga.getData(), novaCategoria);
        }

        validarDados(teste); // (1), (2), (3)

        // Desfaz o efeito antigo e aplica o efeito novo para testar o saldo
        double novoSaldo = this.saldo - antiga.calcularEfeitoNoSaldo() + teste.calcularEfeitoNoSaldo();
        validarSaldo(novoSaldo, "atualizar transacao #" + id); // (4)

        // Se chegou aqui, tudo e valido: aplica de verdade
        antiga.setNome(novoNome);
        antiga.setDescricao(novaDescricao);
        antiga.setValor(novoValor);
        antiga.setCategoria(novaCategoria);
        this.saldo = novoSaldo;
    }

    public void removerTransacao(int id) throws SaldoInsuficienteException {
        int posicao = -1;
        for (int i = 0; i < qtdTransacoes; i++) {
            if (transacoes[i].getIdentificador() == id) {
                posicao = i;
                break;
            }
        }

        if (posicao == -1) {
            System.out.println("Transacao com ID " + id + " nao encontrada.");
            return;
        }

        Transacao alvo = transacoes[posicao];
        double novoSaldo = this.saldo - alvo.calcularEfeitoNoSaldo();
        validarSaldo(novoSaldo, "remover transacao #" + id); // (4)

        this.saldo = novoSaldo;

        for (int i = posicao; i < qtdTransacoes - 1; i++) {
            transacoes[i] = transacoes[i + 1];
        }
        transacoes[qtdTransacoes - 1] = null;
        qtdTransacoes--;
    }
}