package relatorios;

public class RelatorioDiario implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("--- RELATÓRIO DIÁRIO DE OPERAÇÕES ---");
    }

    @Override
    public void processarDados() {
        System.out.println("[Lógica Diária] Conectando ao BD Transacional (D-1)...");
        System.out.println("[Lógica Diária] Calculando entregas das últimas 24h...");
    }

    @Override
    public void exportarFormato() {
        System.out.println("[Output] Gerando JSON simplificado para dashboard.\n");
    }
}