package controlegastos.servico;

import controlegastos.modelo.Conta;

public interface ImpressoraExtrato {
    void imprimir(Conta conta);
}