public class PontoDeRecarga {
    public String estabelecimento;
    public String nome;
    public double potencia;
    public String conector;
    public double tarifa;
    public String status = "Disponível";
    public double latitude;
    public double longitude;

    public PontoDeRecarga(String estabelecimento, String nome, double potencia, String conector, double tarifa,
            double latitude, double longitude) {
        this.estabelecimento = estabelecimento;
        this.nome = nome;
        this.potencia = potencia;
        this.conector = conector;
        this.tarifa = tarifa;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String toString() {
        return estabelecimento + " | " + nome + " | " + potencia + " kW | " + conector
                + " | R$ " + tarifa + "/kWh | " + status;
    }
}
