package estrategias;

import modelo.DadosCliente;

public class CalculoAgressivo implements CalculoRisco {
    @Override
    public void calcularPerfil(DadosCliente cliente) {
        System.out.println("--- Aplicando Modelo AGRESSIVO ---");
        double pontuacao = (cliente.getPatrimonio() * 0.20) + 500; 
        System.out.println("Fórmula: Foco em Criptoativos, Derivativos e Ações Small Caps.");
        System.out.println("Score de Risco Calculado: " + pontuacao + " (Alto)");
    }
}