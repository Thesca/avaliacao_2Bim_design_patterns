package modelo;

public class DadosCliente {
    private String nome;
    private double patrimonio;
    private int idade;

    public DadosCliente(String nome, double patrimonio, int idade) {
        this.nome = nome;
        this.patrimonio = patrimonio;
        this.idade = idade;
    }

    public String getNome() { return nome; }
    public double getPatrimonio() { return patrimonio; }
    public int getIdade() { return idade; }
}