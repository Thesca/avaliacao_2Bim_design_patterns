package relatorios;

public class RelatorioSemanal implements Relatorio {
    @Override
    public void gerarCabecalho() {
        System.out.println("=== RELATÓRIO SEMANAL DE PERFORMANCE ===");
    }

    @Override
    public void processarDados() {
        System.out.println("[Lógica Semanal] Acessando Data Warehouse consolidado...");
        System.out.println("[Lógica Semanal] Agregando custos de frota e KPIs de motoristas...");
    }

    @Override
    public void exportarFormato() {
        System.out.println("[Output] Gerando PDF detalhado com gráficos estatísticos.\n");
    }
}