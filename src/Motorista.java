// Motorista que usa o aplicativo
public class Motorista {
    public String nome;
    public String cpf;
    public String email;
    public Veiculo veiculo;

    public Motorista(String nome, String cpf, String email, Veiculo veiculo) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.veiculo = veiculo;
    }

    public String toString() {
        return nome + " - " + veiculo;
    }
}
