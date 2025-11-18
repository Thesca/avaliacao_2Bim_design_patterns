package estrategias;

import modelo.DadosCliente;

public class CalculoModerado implements CalculoRisco {
    @Override
    public void calcularPerfil(DadosCliente cliente) {
        System.out.println("--- Aplicando Modelo MODERADO ---");
        double pontuacao = (cliente.getPatrimonio() * 0.10) - (cliente.getIdade() * 5);
        System.out.println("Fórmula: Mix de Fundos Imobiliários e Ações Blue Chips.");
        System.out.println("Score de Risco Calculado: " + Math.max(0, pontuacao) + " (Médio)");
    }
}