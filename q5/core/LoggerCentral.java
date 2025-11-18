package q5.core;

public class LoggerCentral {
    
    private static volatile LoggerCentral instanciaUnica;

    private LoggerCentral() {
        System.out.println("[Sistema] Inicializando Logger Central (Conectando ao servidor de monitoramento...)");
    }

    public static LoggerCentral getInstance() {
        if (instanciaUnica == null) {
            synchronized (LoggerCentral.class) {
                if (instanciaUnica == null) {
                    instanciaUnica = new LoggerCentral();
                }
            }
        }
        return instanciaUnica;
    }

    public void log(String tipo, String mensagem) {
        synchronized (this) {
            String timestamp = String.valueOf(System.currentTimeMillis());
            System.out.printf("[LOG-%s] [%s] %s%n", tipo.toUpperCase(), timestamp, mensagem);
        }
    }
}