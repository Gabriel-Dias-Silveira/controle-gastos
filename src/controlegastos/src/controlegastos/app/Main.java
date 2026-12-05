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
                    //Nova Receita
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
                    //Nova Despesa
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
                    //Atualizar transação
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
                    //Remover Transação
                    System.out.print("Digite o ID da transacao para remover: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    conta.removerTransacao(id);
                    System.out.println("Transacao #" + id + " removida com sucesso!");

                } else if (opcao == 5) {
                    //Consultar Saldo
                    System.out.printf("Saldo atual de %s: R$ %.2f%n", conta.getNome(), conta.getSaldo());

                } else if (opcao == 6) {
                    //Emitir extrato
                    impressora.imprimir(conta);

                } else if (opcao == 7) {
                    //Mostrar a conta da Maria (exemplo do github)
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