package fabricas;

import relatorios.Relatorio;
import relatorios.RelatorioSemanal;

public class FabricaRelatorioSemanal extends RelatorioFactory {
    @Override
    public Relatorio criarRelatorio() {
        return new RelatorioSemanal();
    }
}