package q3.modulos;

import q3.interfaces.IObservador;

public class PainelControle implements IObservador {
    @Override
    public void atualizar(float temp, float umid, float pol) {
        System.out.println("[Painel] Atualizando display...");
        System.out.printf("  -> Temp: %.1f°C | Umidade: %.1f%% | Poluição: %.1f AQI%n", temp, umid, pol);
    }
}