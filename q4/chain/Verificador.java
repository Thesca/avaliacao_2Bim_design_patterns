package q4.chain;

import q4.modelo.Transacao;

public abstract class Verificador {
    
    protected Verificador proximo;

    public void setProximo(Verificador proximo) {
        this.proximo = proximo;
    }

    public abstract boolean verificar(Transacao t);

    protected boolean verificarProximo(Transacao t) {
        if (this.proximo == null) {
            return true;
        }
        return this.proximo.verificar(t);
    }
}