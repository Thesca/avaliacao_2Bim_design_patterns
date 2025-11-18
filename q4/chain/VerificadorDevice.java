package q4.chain;

import q4.modelo.Transacao;

public class VerificadorDevice extends Verificador {
    @Override
    public boolean verificar(Transacao t) {
        System.out.print("[Check 3: Dispositivo] ");
        
        if (!t.isDispositivoConhecido()) {
            System.out.println("REPROVADO! Tentativa de acesso de dispositivo desconhecido.");
            return false;
        }
        
        System.out.println("OK.");
        return verificarProximo(t);
    }
}