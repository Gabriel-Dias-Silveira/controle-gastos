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