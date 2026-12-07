import java.util.ArrayList;

public class Dados {
    public static String[] CONECTORES = { "Tipo 2", "CCS2", "CHAdeMO", "GB/T" };

    public static ArrayList<Motorista> motoristas = new ArrayList<>();
    public static ArrayList<PontoDeRecarga> pontos = new ArrayList<>();
    public static ArrayList<Reserva> reservas = new ArrayList<>();

    public static void carregarExemplos() {
        motoristas.add(new Motorista("Ana Paula Souza", "123.456.789-09", "ana.souza@email.com",
                new Veiculo("BYD Dolphin", "CCS2")));

        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 01", 22, "Tipo 2", 1.89, -29.37860, -50.87370));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 02", 22, "Tipo 2", 1.89, -29.37875, -50.87340));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 03", 60, "CCS2", 2.49, -29.37890, -50.87310));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 04", 60, "CCS2", 2.49, -29.37905, -50.87280));
        pontos.add(new PontoDeRecarga("Posto Serra Gaúcha", "Ponto 01", 50, "CHAdeMO", 2.29, -29.16780, -51.17940));

        pontos.get(0).status = "Em uso";
    }
}
