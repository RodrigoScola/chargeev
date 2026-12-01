// Reserva de um ponto de recarga
public class Reserva {
    public static final double TAXA = 5.00; // taxa de reserva em R$

    public Motorista motorista;
    public PontoDeRecarga ponto;
    public String horario;
    public String pagamento; // Pix ou Cartão

    public Reserva(Motorista motorista, PontoDeRecarga ponto, String horario, String pagamento) {
        this.motorista = motorista;
        this.ponto = ponto;
        this.horario = horario;
        this.pagamento = pagamento;
    }

    public String toString() {
        return horario + " - " + motorista.nome + " em " + ponto.nome + " (" + ponto.estabelecimento
                + ") - pago R$ " + TAXA + " via " + pagamento;
    }
}
