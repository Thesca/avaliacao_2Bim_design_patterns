package q3.modulos;

import q3.interfaces.IObservador;

public class LoggerHistorico implements IObservador {
    @Override
    public void atualizar(float temp, float umid, float pol) {
        System.out.println("[DB Log] Registrando dados no histórico (Timestamp: " + System.currentTimeMillis() + ")");
    }
}