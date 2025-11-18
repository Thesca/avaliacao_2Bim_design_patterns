package q5.app;

import q5.core.LoggerCentral;

public class Main {
    public static void main(String[] args) {
        System.out.println(">>> INICIANDO SISTEMA CORPORATIVO (MULTI-THREAD) <<<");

        Runnable tarefaLog = () -> {
            LoggerCentral logger = LoggerCentral.getInstance();
            
            logger.log("INFO", "Thread " + Thread.currentThread().getName() + " registrando operação.");
            
            System.out.println("   -> Instância usada pela " + Thread.currentThread().getName() + ": " + logger);
        };

        Thread t1 = new Thread(tarefaLog, "Modulo-Vendas");
        Thread t2 = new Thread(tarefaLog, "Modulo-RH");
        Thread t3 = new Thread(tarefaLog, "Modulo-Estoque");
        Thread t4 = new Thread(tarefaLog, "Modulo-Financeiro");
        Thread t5 = new Thread(tarefaLog, "Modulo-Auditoria");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }
}