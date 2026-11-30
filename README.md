# Controle de Gastos

## `Main.java`
package controlegastos.app;

import controlegastos.excecoes.ControleGastosException;
import controlegastos.modelo.Categoria;
import controlegastos.modelo.Conta;
import controlegastos.modelo.Despesa;
import controlegastos.modelo.Receita;
import controlegastos.servico.ExtratoConsole;
import controlegastos.servico.ImpressoraExtrato;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Categoria[] catsReceita = {
            new Categoria("Salarios", "RECEITA"),
            new Categoria("Honorarios", "RECEITA"),
            new Categoria("Rendimentos", "RECEITA"),
            new Categoria("Outras receitas", "RECEITA")
        };

        Categoria[] catsDespesa = {
            new Categoria("Moradia", "DESPESA"),
            new Categoria("Luz", "DESPESA"),
            new Categoria("Agua", "DESPESA"),
            new Categoria("Comunicacoes", "DESPESA"),
            new Categoria("Alimentacao", "DESPESA"),
            new Categoria("Transporte", "DESPESA"),
            new Categoria("Saude", "DESPESA"),
            new Categoria("Educacao", "DESPESA"),
            new Categoria("Lazer", "DESPESA"),
            new Categoria("Outras despesas", "DESPESA")
        };

        ImpressoraExtrato impressora = new ExtratoConsole();

        System.out.print("Digite o nome do titular da conta: ");
        String nomeTitular = sc.nextLine();
        Conta conta = new Conta(nomeTitular);
        System.out.printf("Conta criada para '%s' com saldo inicial R$ %.2f%n", conta.getNome().trim(), conta.getSaldo());

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n=== CONTROLE DE GASTOS (" + conta.getNome().trim() + ") ===");
            System.out.println("[1] Nova Receita");
            System.out.println("[2] Nova Despesa");
            System.out.println("[3] Atualizar Transacao");
            System.out.println("[4] Remover Transacao");
            System.out.println("[5] Consultar Saldo Atual");
            System.out.println("[6] Emitir Extrato");
            System.out.println("[7] Rodar Roteiro de Exemplo (Maria Souza)");
            System.out.println("[0] Sair");
            System.out.print("Escolha uma opcao: ");

            String entradaOpcao = sc.nextLine().trim();
            if (entradaOpcao.isEmpty()) {
                continue;
            }
            opcao = Integer.parseInt(entradaOpcao);

            try {
                if (opcao == 1) {
                    // Nova Receita
                    System.out.print("Origem / Quem pagou (Nome): ");
                    String nome = sc.nextLine();
                    System.out.print("Descricao: ");
                    String desc = sc.nextLine();
                    System.out.print("Valor (ex: 1500.00): ");
                    double valor = Double.parseDouble(sc.nextLine().replace(",", "."));
                    System.out.print("Data (ex: 24/11/2026): ");
                    String data = sc.nextLine();

                    Categoria catEscolhida = escolherCategoria(sc, catsReceita);
                    conta.inserirTransacao(new Receita(nome, desc, valor, data, catEscolhida));
                    System.out.println("Receita registrada com sucesso!");

                } else if (opcao == 2) {
                    // Nova Despesa
                    System.out.print("Loja / Estabelecimento (Nome): ");
                    String nome = sc.nextLine();
                    System.out.print("Descricao: ");
                    String desc = sc.nextLine();
                    System.out.print("Valor (ex: 85.50): ");
                    double valor = Double.parseDouble(sc.nextLine().replace(",", "."));
                    System.out.print("Data (ex: 24/11/2026): ");
                    String data = sc.nextLine();

                    Categoria catEscolhida = escolherCategoria(sc, catsDespesa);
                    conta.inserirTransacao(new Despesa(nome, desc, valor, data, catEscolhida));
                    System.out.println("Despesa registrada com sucesso!");

                } else if (opcao == 3) {
                    // Atualizar transação existente
                    System.out.print("Digite o ID da transacao que deseja atualizar: ");
                    int id = Integer.parseInt(sc.nextLine().trim());

                    System.out.print("Novo nome: ");
                    String novoNome = sc.nextLine();
                    System.out.print("Nova descricao: ");
                    String novaDesc = sc.nextLine();
                    System.out.print("Novo valor: ");
                    double novoValor = Double.parseDouble(sc.nextLine().replace(",", "."));

                    System.out.println("Tipo da nova categoria: [1] Receita  [2] Despesa");
                    int tipoCat = Integer.parseInt(sc.nextLine().trim());
                    Categoria novaCat = (tipoCat == 1)
                            ? escolherCategoria(sc, catsReceita)
                            : escolherCategoria(sc, catsDespesa);

                    conta.atualizarTransacao(id, novoNome, novaDesc, novoValor, novaCat);
                    System.out.println("Transacao #" + id + " atualizada com sucesso!");

                } else if (opcao == 4) {
                    // Remover transação existente
                    System.out.print("Digite o ID da transacao para remover: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    conta.removerTransacao(id);
                    System.out.println("Transacao #" + id + " removida com sucesso!");

                } else if (opcao == 5) {
                    // Consultar saldo atual
                    System.out.printf("Saldo atual de %s: R$ %.2f%n", conta.getNome(), conta.getSaldo());

                } else if (opcao == 6) {
                    // Emitir extrato completo
                    impressora.imprimir(conta);

                } else if (opcao == 7) {
                    executarRoteiroDemonstracao(impressora, catsReceita, catsDespesa);

                } else if (opcao == 0) {
                    System.out.println("Encerrando programa. Ate mais!");

                } else {
                    System.out.println("Opcao invalida.");
                }

            } catch (ControleGastosException e) {
                System.out.println("Operacao recusada: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Entrada numerica invalida. Tente novamente.");
            }
        }

        sc.close();
    }

    private static Categoria escolherCategoria(Scanner sc, Categoria[] opcoes) {
        System.out.println("Escolha a categoria:");
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + opcoes[i].getNome());
        }
        System.out.println("  [0] Sem categoria");
        System.out.print("Numero da categoria: ");
        int escolha = Integer.parseInt(sc.nextLine().trim());

        if (escolha == 0) {
            return null;
        }
        if (escolha < 1 || escolha > opcoes.length) {
            return null;
        }
        return opcoes[escolha - 1];
    }

    private static void executarRoteiroDemonstracao(ImpressoraExtrato impressora,
                                                     Categoria[] catsReceita,
                                                     Categoria[] catsDespesa) {
        Categoria salarios = catsReceita[0];
        Categoria honorarios = catsReceita[1];
        Categoria luz = catsDespesa[1];
        Categoria alimentacao = catsDespesa[4];
        Categoria transporte = catsDespesa[5];
        Categoria comunicacoes = catsDespesa[3];

        Conta demo = new Conta("Maria Souza");

        System.out.println("\n=== TRANSACOES VALIDAS ===");
        try {
            demo.inserirTransacao(new Receita("Empresa Alfa Ltda.", "Salario mensal", 3500.00, "01/11/2026", salarios));
            demo.inserirTransacao(new Despesa("Companhia de Energia", "Conta de luz", 180.50, "05/11/2026", luz));
            demo.inserirTransacao(new Despesa("Supermercado Bom Preco", "Compras do mes", 650.00, "10/11/2026", alimentacao));
            demo.inserirTransacao(new Receita("Joao Silva (cliente)", "Consultoria", 800.00, "15/11/2026", honorarios));
            demo.inserirTransacao(new Despesa("Operadora Conecta", "Internet e celular", 119.90, "20/11/2026", comunicacoes));
        } catch (ControleGastosException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
        impressora.imprimir(demo);

        System.out.println("=== ATUALIZACAO E REMOCAO ===");
        try {
            demo.atualizarTransacao(3, "Supermercado Bom Preco", "Compras do mes", 700.00, alimentacao);
            demo.removerTransacao(4);
        } catch (ControleGastosException e) {
            System.out.println("Erro inesperado: " + e.getMessage());
        }
        impressora.imprimir(demo);

        System.out.println("=== EXCECOES E1 a E7 ===");
        try { demo.inserirTransacao(new Despesa("Concessionaria Veloz", "Parcela", 5000.00, "22/11/2026", transporte)); }
        catch (ControleGastosException e) { System.out.println("E1: " + e.getMessage()); }

        try { demo.inserirTransacao(new Despesa("Padaria Pao Quente", "Lanche", -50.00, "22/11/2026", alimentacao)); }
        catch (ControleGastosException e) { System.out.println("E2: " + e.getMessage()); }

        try { demo.inserirTransacao(new Despesa("", "Compra", 20.00, "22/11/2026", alimentacao)); }
        catch (ControleGastosException e) { System.out.println("E3: " + e.getMessage()); }

        try { demo.inserirTransacao(new Despesa("Farmacia Vida", "Remedios", 40.00, "22/11/2026", null)); }
        catch (ControleGastosException e) { System.out.println("E4: " + e.getMessage()); }

        try { demo.inserirTransacao(new Receita("Reembolso", "Estorno", 50.00, "22/11/2026", luz)); }
        catch (ControleGastosException e) { System.out.println("E5: " + e.getMessage()); }

        try { demo.removerTransacao(1); }
        catch (ControleGastosException e) { System.out.println("E6: " + e.getMessage()); }

        try { demo.atualizarTransacao(2, "Companhia de Energia", "Conta de luz", 9000.00, luz); }
        catch (ControleGastosException e) { System.out.println("E7: " + e.getMessage()); }

        System.out.printf("Saldo final da demonstracao: R$ %.2f%n", demo.getSaldo());
    }
}

## `Conta.java`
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

## `Transacao.java`
package controlegastos.modelo;

public abstract class Transacao {
    private static int proximoId = 1;

    protected int identificador;
    protected String nome;
    protected String descricao;
    protected double valor;
    protected String data;
    protected Categoria categoria;

    public Transacao(String nome, String descricao, double valor, String data, Categoria categoria) {
        this.identificador = 0; // so ganha ID quando for efetivamente inserida na conta
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.categoria = categoria;
    }

    public Transacao(String nome, String descricao, double valor, Categoria categoria) {
        this(nome, descricao, valor, "Hoje", categoria);
    }

    public void atribuirId() {
        if (this.identificador == 0) {
            this.identificador = proximoId++;
        }
    }

    public int getIdentificador() {
        return identificador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public abstract String getTipo();

    public abstract double calcularEfeitoNoSaldo();

    public String valorFormatadoParaExtrato() {
        return String.format("%.2f", valor);
    }

    @Override
    public String toString() {
        return String.format("#%d [%s] %s (%s) - R$ %.2f",
                identificador, getTipo(), nome, categoria, valor);
    }
}

##Receita
package controlegastos.modelo;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, double valor, String data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    public Receita(String nome, String descricao, double valor, Categoria categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public String getTipo() {
        return "RECEITA";
    }

    @Override
    public double calcularEfeitoNoSaldo() {
        return valor;
    }

    @Override
    public String valorFormatadoParaExtrato() {
        return "+" + String.format("%.2f", valor);
    }
}

##Despesa
package controlegastos.modelo;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, double valor, String data, Categoria categoria) {
        super(nome, descricao, valor, data, categoria);
    }

    public Despesa(String nome, String descricao, double valor, Categoria categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public String getTipo() {
        return "DESPESA";
    }

    @Override
    public double calcularEfeitoNoSaldo() {
        return -valor;
    }

    @Override
    public String valorFormatadoParaExtrato() {
        return "-" + String.format("%.2f", valor);
    }
}

##Categoria
package controlegastos.modelo;

public class Categoria {
    private String nome;
    private String tipo; // "RECEITA" ou "DESPESA"

    public Categoria(String nome, String tipo) {
        this.nome = nome;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return nome;
    }
}

##Exxtrato do console 
package controlegastos.servico;

import controlegastos.modelo.Conta;
import controlegastos.modelo.Transacao;

public class ExtratoConsole implements ImpressoraExtrato {

    private String formatarValor(double valor) {
        return String.format("%.2f", valor);
    }

    @Override
    public void imprimir(Conta conta) {
        System.out.println("\n==================== EXTRATO - " + conta.getNome().trim() + " ====================");
        System.out.printf("%-3s %-8s %-26s %-15s %-11s %-11s%n",
                "ID", "Tipo", "Nome", "Categoria", "Valor (R$)", "Saldo (R$)");

        double saldoAcumulado = 0.0;
        int total = conta.getQtdTransacoes();

        for (int i = 0; i < total; i++) {
            Transacao t = conta.getTransacao(i);
            saldoAcumulado += t.calcularEfeitoNoSaldo();

            System.out.printf("%3d %-8s %-26s %-15s %11s %11s%n",
                    t.getIdentificador(),
                    t.getTipo(),
                    t.getNome(),
                    t.getCategoria().getNome(),
                    t.valorFormatadoParaExtrato(),
                    formatarValor(saldoAcumulado));
        }

        System.out.println("-----------------------------------------------------------------");
        System.out.println("SALDO FINAL: R$ " + formatarValor(conta.getSaldo()) + "\n");
    }

    // Sobrecarga de metodo
    public void imprimir(Conta conta, String titulo) {
        System.out.println(">>> " + titulo);
        imprimir(conta);
    }
}

##Impressora extrato
package controlegastos.servico;

import controlegastos.modelo.Conta;

public interface ImpressoraExtrato {
    void imprimir(Conta conta);
}

##Excessoes

package controlegastos.excecoes;

// 2a regra: categoria nao informada (null) ou de tipo incompativel
public class CategoriaNaoDefinidaException extends ControleGastosException {
    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}

package controlegastos.excecoes;

// 2a regra: categoria nao informada (null) ou de tipo incompativel
public class CategoriaNaoDefinidaException extends ControleGastosException {
    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}

package controlegastos.excecoes;

// 1a regra: nome ou descricao nulo, vazio ou apenas espacos em branco
public class NomeInvalidoOuNuloException extends ControleGastosException {
    public NomeInvalidoOuNuloException(String mensagem) {
        super(mensagem);
    }
}


package controlegastos.excecoes;

// 4a regra: operacao deixaria o saldo da conta negativo
public class SaldoInsuficienteException extends ControleGastosException {
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}


package controlegastos.excecoes;

// 3a regra: valor menor ou igual a zero (zero e negativos sao invalidos)
public class ValorInvalidoException extends ControleGastosException {
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}

```java
// Cole aqui o código da classe Transacao
```
