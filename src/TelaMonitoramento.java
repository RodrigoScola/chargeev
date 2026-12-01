import javax.swing.*;
import java.awt.*;

// F10 - Monitorar os pontos e a demanda de energia do estabelecimento
public class TelaMonitoramento extends JPanel {
    static final double LIMITE = 75; // limite de demanda em kW

    JLabel textoDemanda = new JLabel();
    JProgressBar barra = new JProgressBar(0, (int) LIMITE);
    JLabel textoAlerta = new JLabel();
    JTextArea lista = new JTextArea();

    public TelaMonitoramento() {
        textoDemanda.setFont(new Font("SansSerif", Font.BOLD, 20));
        textoAlerta.setFont(new Font("SansSerif", Font.BOLD, 16));
        textoAlerta.setForeground(Color.RED);

        JPanel topo = new JPanel(new GridLayout(0, 1, 5, 5));
        topo.add(textoDemanda);
        topo.add(barra);
        topo.add(textoAlerta);

        lista.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);

        // Atualiza a tela sozinha a cada 1 segundo (tempo real)
        new Timer(1000, e -> atualizar()).start();
        atualizar();
    }

    void atualizar() {
        // Demanda = soma da potência dos pontos que estão em uso
        double demanda = 0;
        lista.setText("Status dos pontos:\n");
        for (PontoDeRecarga p : Dados.pontos) {
            lista.append(p.estabelecimento + " | " + p.nome + " | " + p.status + "\n");
            if (p.status.equals("Em uso")) {
                demanda = demanda + p.potencia;
            }
        }

        textoDemanda.setText("Demanda atual: " + demanda + " kW de " + LIMITE + " kW");
        barra.setValue((int) demanda);

        if (demanda > LIMITE) {
            textoAlerta.setText("ALERTA: limite de demanda ultrapassado!");
        } else {
            textoAlerta.setText("");
        }
    }
}
