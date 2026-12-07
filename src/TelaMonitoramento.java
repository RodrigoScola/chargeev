import javax.swing.*;
import java.awt.*;

public class TelaMonitoramento extends JPanel {
    static final double LIMITE = 75;

    JLabel textoDemanda = new JLabel();
    JProgressBar barra = new JProgressBar(0, (int) LIMITE);
    JLabel textoAlerta = new JLabel();
    JTextArea lista = new JTextArea();

    public TelaMonitoramento() {
        textoDemanda.setFont(textoDemanda.getFont().deriveFont(Font.BOLD, 20f));
        textoAlerta.setFont(textoAlerta.getFont().deriveFont(Font.BOLD, 16f));
        textoAlerta.setForeground(new Color(0xDC2626));

        JPanel topo = new JPanel(new GridLayout(0, 1, 5, 5));
        topo.add(textoDemanda);
        topo.add(barra);
        topo.add(textoAlerta);

        lista.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);

        new Timer(1000, e -> atualizar()).start();
        atualizar();
    }

    void atualizar() {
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
