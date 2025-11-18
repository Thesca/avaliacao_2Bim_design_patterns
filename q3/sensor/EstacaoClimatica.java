package q3.sensor;

import java.util.ArrayList;
import java.util.List;
import q3.interfaces.IObservador;
import q3.interfaces.ISujeito;

public class EstacaoClimatica implements ISujeito {
    private List<IObservador> observadores;
    private float temperatura;
    private float umidade;
    private float indicePoluicao;

    public EstacaoClimatica() {
        this.observadores = new ArrayList<>();
    }

    @Override
    public void adicionarObservador(IObservador observador) {
        observadores.add(observador);
    }

    @Override
    public void removerObservador(IObservador observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        for (IObservador obs : observadores) {
            obs.atualizar(temperatura, umidade, indicePoluicao);
        }
    }

    public void setMedicoes(float temperatura, float umidade, float indicePoluicao) {
        this.temperatura = temperatura;
        this.umidade = umidade;
        this.indicePoluicao = indicePoluicao;
        
        System.out.println("\n>>> NOVAS MEDIÇÕES NO SENSOR <<<");
        notificarObservadores();
    }
}