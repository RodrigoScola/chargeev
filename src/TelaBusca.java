import javax.swing.*;
import java.awt.*;

// F4 - Localizar pontos de recarga usando filtros
public class TelaBusca extends JPanel {
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    JTextField campoPrecoMaximo = new JTextField("3.00");
    JCheckBox campoSomenteDisponiveis = new JCheckBox("Somente disponíveis");
    JTextArea resultado = new JTextArea();

    public TelaBusca() {
        JButton botao = new JButton("Buscar");
        botao.addActionListener(e -> buscar());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Conector do meu veículo:"));
        formulario.add(campoConector);
        formulario.add(new JLabel("Preço máximo (R$/kWh):"));
        formulario.add(campoPrecoMaximo);
        formulario.add(new JLabel());
        formulario.add(campoSomenteDisponiveis);
        formulario.add(new JLabel());
        formulario.add(botao);

        resultado.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(resultado), BorderLayout.CENTER);
    }

    void buscar() {
        String conector = (String) campoConector.getSelectedItem();
        double precoMaximo = Double.parseDouble(campoPrecoMaximo.getText());
        boolean somenteDisponiveis = campoSomenteDisponiveis.isSelected();

        resultado.setText("Pontos encontrados:\n");
        for (PontoDeRecarga p : Dados.pontos) {
            if (!p.conector.equals(conector)) continue;
            if (p.tarifa > precoMaximo) continue;
            if (somenteDisponiveis && !p.status.equals("Disponível")) continue;

            resultado.append(p + "\n");
        }
    }
}
