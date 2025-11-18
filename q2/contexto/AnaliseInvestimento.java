package contexto;

import estrategias.CalculoRisco;
import modelo.DadosCliente;

public class AnaliseInvestimento {
    
    private CalculoRisco estrategiaDeCalculo;
    public AnaliseInvestimento(CalculoRisco estrategiaInicial) {
        this.estrategiaDeCalculo = estrategiaInicial;
    }

    public void setEstrategiaDeCalculo(CalculoRisco novaEstrategia) {
        this.estrategiaDeCalculo = novaEstrategia;
        System.out.println("\n>> Estratégia de cálculo atualizada pelo consultor.");
    }

    public void realizarAnalise(DadosCliente cliente) {
        if (estrategiaDeCalculo == null) {
            System.out.println("Nenhuma estratégia definida!");
            return;
        }
        System.out.println("Iniciando análise para: " + cliente.getNome());
        estrategiaDeCalculo.calcularPerfil(cliente);
        System.out.println("------------------------------------------------");
    }
}