package q4.app;

import q4.chain.Verificador;
import q4.chain.VerificadorDevice;
import q4.chain.VerificadorGeo;
import q4.chain.VerificadorValor;
import q4.modelo.Transacao;

public class Main {
    public static void main(String[] args) {
        Verificador checkValor = new VerificadorValor();
        Verificador checkGeo = new VerificadorGeo();
        Verificador checkDevice = new VerificadorDevice();

        checkValor.setProximo(checkGeo);
        checkGeo.setProximo(checkDevice);

        Verificador sistemaAntifraude = checkValor;

        System.out.println(">>> Processando Transação #1 (Tudo OK) <<<");
        Transacao t1 = new Transacao(1, 200.00, "Brasil", true);
        processar(sistemaAntifraude, t1);

        System.out.println("\n>>> Processando Transação #2 (Falha no Valor) <<<");
        Transacao t2 = new Transacao(2, 10000.00, "Brasil", true);
        processar(sistemaAntifraude, t2);

        System.out.println("\n>>> Processando Transação #3 (Falha na Geo) <<<");
        Transacao t3 = new Transacao(3, 150.00, "Exterior", true);
        processar(sistemaAntifraude, t3);
    }

    private static void processar(Verificador cadeia, Transacao t) {
        boolean aprovado = cadeia.verificar(t);
        if (aprovado) {
            System.out.println(">> RESULTADO: Transação #" + t.getId() + " APROVADA");
        } else {
            System.out.println(">> RESULTADO: Transação #" + t.getId() + " BLOQUEADA");
        }
    }
}