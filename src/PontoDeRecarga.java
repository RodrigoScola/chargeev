// Ponto de recarga de um estabelecimento
public class PontoDeRecarga {
    public String estabelecimento;
    public String nome;
    public double potencia; // em kW
    public String conector;
    public double tarifa;   // em R$ por kWh
    public String status = "Disponível"; // Disponível, Reservado ou Em uso

    public PontoDeRecarga(String estabelecimento, String nome, double potencia, String conector, double tarifa) {
        this.estabelecimento = estabelecimento;
        this.nome = nome;
        this.potencia = potencia;
        this.conector = conector;
        this.tarifa = tarifa;
    }

    public String toString() {
        return estabelecimento + " | " + nome + " | " + potencia + " kW | " + conector
                + " | R$ " + tarifa + "/kWh | " + status;
    }
}
