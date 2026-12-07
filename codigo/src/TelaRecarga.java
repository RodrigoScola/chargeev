import javax.swing.*;
import java.awt.*;

public class TelaRecarga extends JPanel {
    JComboBox<PontoDeRecarga> campoPonto = new JComboBox<>();
    JLabel textoBateria = new JLabel("Bateria: -");
    JLabel textoEnergia = new JLabel("Energia: -");
    JLabel textoTempo = new JLabel("Tempo: -");
    JLabel textoCusto = new JLabel("Custo: -");

    Timer relogio = new Timer(1000, e -> passarUmSegundo());

    PontoDeRecarga ponto;
    int bateria;
    int segundos;
    double energia;

    public TelaRecarga() {
        JButton botaoIniciar = new JButton("Ler QR Code e iniciar recarga");
        botaoIniciar.addActionListener(e -> iniciar());
        JButton botaoEncerrar = new JButton("Encerrar recarga");
        botaoEncerrar.addActionListener(e -> encerrar());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Carregador:"));
        formulario.add(campoPonto);
        formulario.add(botaoIniciar);
        formulario.add(botaoEncerrar);

        JPanel painel = new JPanel(new GridLayout(2, 2, 12, 12));
        for (JLabel texto : new JLabel[] { textoBateria, textoEnergia, textoTempo, textoCusto }) {
            texto.setFont(texto.getFont().deriveFont(Font.BOLD, 26f));
            texto.setForeground(Main.VERDE_ESCURO);
            texto.setHorizontalAlignment(SwingConstants.CENTER);
            texto.setOpaque(true);
            texto.setBackground(Color.WHITE);
            texto.setBorder(BorderFactory.createLineBorder(new Color(0xE5E7EB)));
            painel.add(texto);
        }

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(painel, BorderLayout.CENTER);
        atualizar();
    }

    void iniciar() {
        ponto = (PontoDeRecarga) campoPonto.getSelectedItem();
        ponto.status = "Em uso";
        bateria = 20;
        segundos = 0;
        energia = 0;
        mostrar();
        relogio.start();
    }

    void passarUmSegundo() {
        segundos = segundos + 1;
        bateria = bateria + 1;
        energia = energia + 0.5;
        mostrar();

        if (bateria >= 80) {
            encerrar();
        }
    }

    void encerrar() {
        relogio.stop();
        ponto.status = "Disponível";
        double custo = energia * ponto.tarifa;
        JOptionPane.showMessageDialog(this, "Recarga encerrada!\nTotal a pagar: R$ " + String.format("%.2f", custo));
    }

    void mostrar() {
        double custo = energia * ponto.tarifa;
        textoBateria.setText("Bateria: " + bateria + "%");
        textoEnergia.setText("Energia: " + energia + " kWh");
        textoTempo.setText("Tempo: " + segundos + " s");
        textoCusto.setText("Custo: R$ " + String.format("%.2f", custo));
    }

    void atualizar() {
        campoPonto.removeAllItems();
        for (PontoDeRecarga p : Dados.pontos) {
            campoPonto.addItem(p);
        }
    }
}
