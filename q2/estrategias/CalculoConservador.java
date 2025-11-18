package estrategias;

import modelo.DadosCliente;

public class CalculoConservador implements CalculoRisco {
    @Override
    public void calcularPerfil(DadosCliente cliente) {
        System.out.println("--- Aplicando Modelo CONSERVADOR ---");
        double pontuacao = (cliente.getPatrimonio() * 0.05) - (cliente.getIdade() * 10);
        System.out.println("Fórmula: Foco em Renda Fixa e Tesouro Direto.");
        System.out.println("Score de Risco Calculado: " + Math.max(0, pontuacao) + " (Baixo)");
    }
}