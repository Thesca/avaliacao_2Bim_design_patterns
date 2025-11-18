package app;

import fabricas.FabricaRelatorioDiario;
import fabricas.FabricaRelatorioSemanal;
import fabricas.RelatorioFactory;

public class SistemaLogistica {
    public static void main(String[] args) {
        System.out.println(">>> SISTEMA DE LOGÍSTICA INICIADO <<<\n");

        RelatorioFactory fabricaDiaria = new FabricaRelatorioDiario();
        fabricaDiaria.gerarRelatorioCompleto();

        RelatorioFactory fabricaSemanal = new FabricaRelatorioSemanal();
        fabricaSemanal.gerarRelatorioCompleto();
    }
}