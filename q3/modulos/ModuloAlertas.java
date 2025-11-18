package q3.modulos;

import q3.interfaces.IObservador;

public class ModuloAlertas implements IObservador {
    @Override
    public void atualizar(float temp, float umid, float pol) {
        if (temp > 40.0 || pol > 150.0) {
            System.out.println("[ALERTA] CRÍTICO! Condições ambientais perigosas detectadas!");
        }
    }
}