package fabricas;

import relatorios.Relatorio;
import relatorios.RelatorioDiario;

public class FabricaRelatorioDiario extends RelatorioFactory {
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioDiario();
    }
}