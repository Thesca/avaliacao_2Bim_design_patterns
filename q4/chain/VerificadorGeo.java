package q4.chain;

import q4.modelo.Transacao;

public class VerificadorGeo extends Verificador {
    @Override
    public boolean verificar(Transacao t) {
        System.out.print("[Check 2: Geolocalização] ");
        
        if (t.getLocalizacao().equalsIgnoreCase("Exterior")) {
            System.out.println("REPROVADO! Transações do Exterior bloqueadas por política.");
            return false;
        }
        
        System.out.println("OK (" + t.getLocalizacao() + ").");
        return verificarProximo(t);
    }
}