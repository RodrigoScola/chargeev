// Veículo elétrico do motorista
public class Veiculo {
    public String modelo;
    public String conector;

    public Veiculo(String modelo, String conector) {
        this.modelo = modelo;
        this.conector = conector;
    }

    public String toString() {
        return modelo + " (" + conector + ")";
    }
}
