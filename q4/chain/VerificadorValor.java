package q4.chain;

import q4.modelo.Transacao;

public class VerificadorValor extends Verificador {
    @Override
    public boolean verificar(Transacao t) {
        System.out.print("[Check 1: Valor] ");
        
        if (t.getValor() > 5000.00) {
            System.out.println("REPROVADO! Valor R$" + t.getValor() + " excede o limite de segurança.");
            return false;
        }
        
        System.out.println("OK.");
        return verificarProximo(t);
    }
}