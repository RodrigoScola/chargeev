import java.util.ArrayList;

// Nosso "banco de dados": listas guardadas na memória
public class Dados {
    public static String[] CONECTORES = { "Tipo 2", "CCS2", "CHAdeMO", "GB/T" };

    public static ArrayList<Motorista> motoristas = new ArrayList<>();
    public static ArrayList<PontoDeRecarga> pontos = new ArrayList<>();
    public static ArrayList<Reserva> reservas = new ArrayList<>();

    // Alguns dados de exemplo para a demonstração
    public static void carregarExemplos() {
        motoristas.add(new Motorista("Ana Paula Souza", "123.456.789-09", "ana.souza@email.com",
                new Veiculo("BYD Dolphin", "CCS2")));

        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 01", 22, "Tipo 2", 1.89));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 02", 22, "Tipo 2", 1.89));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 03", 60, "CCS2", 2.49));
        pontos.add(new PontoDeRecarga("Restaurante Sabor da Serra", "Ponto 04", 60, "CCS2", 2.49));
        pontos.add(new PontoDeRecarga("Posto Serra Gaúcha", "Ponto 01", 50, "CHAdeMO", 2.29));

        pontos.get(0).status = "Em uso"; // um ponto já está carregando
    }
}
