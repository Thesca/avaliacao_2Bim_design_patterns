package estrategias;

import modelo.DadosCliente;

public interface CalculoRisco {
    void calcularPerfil(DadosCliente cliente);
}