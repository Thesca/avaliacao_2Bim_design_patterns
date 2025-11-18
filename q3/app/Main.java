package q3.app;

import q3.modulos.LoggerHistorico;
import q3.modulos.ModuloAlertas;
import q3.modulos.PainelControle;
import q3.sensor.EstacaoClimatica;

public class Main {
    public static void main(String[] args) {
        EstacaoClimatica sensor = new EstacaoClimatica();

        PainelControle painel = new PainelControle();
        ModuloAlertas alertas = new ModuloAlertas();
        LoggerHistorico logger = new LoggerHistorico();

        sensor.adicionarObservador(painel);
        sensor.adicionarObservador(alertas);
        sensor.adicionarObservador(logger);

        sensor.setMedicoes(25.0f, 60.0f, 40.0f);

        sensor.setMedicoes(42.5f, 30.0f, 160.0f);
        
        System.out.println("\n>> Desativando o Painel de Controle...");
        sensor.removerObservador(painel);
        
        sensor.setMedicoes(28.0f, 50.0f, 20.0f); 
    }
}