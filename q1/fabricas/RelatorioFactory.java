package fabricas;

import relatorios.Relatorio;

public abstract class RelatorioFactory {

    public abstract Relatorio criarRelatorio();

    public void gerarRelatorioCompleto() {
        Relatorio relatorio = criarRelatorio();
        
        relatorio.gerarCabecalho();
        relatorio.processarDados();
        relatorio.exportarFormato();
    }
}