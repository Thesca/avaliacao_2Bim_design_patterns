package app;

import contexto.AnaliseInvestimento;
import estrategias.CalculoAgressivo;
import estrategias.CalculoConservador;
import estrategias.CalculoModerado;
import modelo.DadosCliente;

public class Main {
    public static void main(String[] args) {
        DadosCliente cliente = new DadosCliente("João Silva", 100000.00, 35);

        AnaliseInvestimento analise = new AnaliseInvestimento(new CalculoConservador());
        
        analise.realizarAnalise(cliente);

        analise.setEstrategiaDeCalculo(new CalculoModerado());
        analise.realizarAnalise(cliente);

        analise.setEstrategiaDeCalculo(new CalculoAgressivo());
        analise.realizarAnalise(cliente);
    }
}