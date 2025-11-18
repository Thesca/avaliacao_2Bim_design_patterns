package q4.modelo;

public class Transacao {
    private int id;
    private double valor;
    private String localizacao;
    private boolean dispositivoConhecido;

    public Transacao(int id, double valor, String localizacao, boolean dispositivoConhecido) {
        this.id = id;
        this.valor = valor;
        this.localizacao = localizacao;
        this.dispositivoConhecido = dispositivoConhecido;
    }

    public int getId() { return id; }
    public double getValor() { return valor; }
    public String getLocalizacao() { return localizacao; }
    public boolean isDispositivoConhecido() { return dispositivoConhecido; }
}