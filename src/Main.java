import javax.swing.*;

// Ponto de partida do programa: abre a janela com uma aba para cada protótipo
public class Main {
    public static void main(String[] args) {
        Dados.carregarExemplos();

        TelaReserva telaReserva = new TelaReserva();
        TelaRecarga telaRecarga = new TelaRecarga();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("F1 Motorista", new TelaMotorista());
        abas.addTab("F2 Ponto de recarga", new TelaPonto());
        abas.addTab("F4 Buscar", new TelaBusca());
        abas.addTab("F5 Reservar", telaReserva);
        abas.addTab("F6 Recarga", telaRecarga);
        abas.addTab("F10 Monitoramento", new TelaMonitoramento());

        // Ao trocar de aba, atualiza as listas (para aparecer o que foi cadastrado)
        abas.addChangeListener(e -> {
            telaReserva.atualizar();
            telaRecarga.atualizar();
        });

        JFrame janela = new JFrame("ChargeEV");
        janela.add(abas);
        janela.setSize(800, 550);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setVisible(true);
    }
}
