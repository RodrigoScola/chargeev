import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class TelaBusca extends JPanel {
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    JTextField campoPrecoMaximo = new JTextField("3.00");
    JCheckBox campoSomenteDisponiveis = new JCheckBox("Somente disponíveis");
    DefaultListModel<PontoDeRecarga> resultado = new DefaultListModel<>();
    JList<PontoDeRecarga> lista = new JList<>(resultado);
    MapaPontos mapa = new MapaPontos();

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

        lista.addListSelectionListener(e -> {
            PontoDeRecarga p = lista.getSelectedValue();
            if (p != null) mapa.focar(p);
        });

        JScrollPane rolagem = new JScrollPane(lista);
        rolagem.setBorder(BorderFactory.createTitledBorder("Pontos encontrados"));
        rolagem.setMinimumSize(new Dimension(200, 0));
        rolagem.setPreferredSize(new Dimension(340, 0));
        mapa.setPreferredSize(new Dimension(500, 0));

        JSplitPane divisao = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, rolagem, mapa);
        divisao.setResizeWeight(0.3);
        divisao.setBorder(null);

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(divisao, BorderLayout.CENTER);

        mostrarTodos();
    }

    void mostrarTodos() {
        resultado.clear();
        for (PontoDeRecarga p : Dados.pontos) {
            resultado.addElement(p);
        }
        mapa.mostrar(Dados.pontos);
    }

    void buscar() {
        String conector = (String) campoConector.getSelectedItem();
        double precoMaximo = Double.parseDouble(campoPrecoMaximo.getText());
        boolean somenteDisponiveis = campoSomenteDisponiveis.isSelected();

        ArrayList<PontoDeRecarga> encontrados = new ArrayList<>();
        for (PontoDeRecarga p : Dados.pontos) {
            if (!p.conector.equals(conector)) continue;
            if (p.tarifa > precoMaximo) continue;
            if (somenteDisponiveis && !p.status.equals("Disponível")) continue;

            encontrados.add(p);
        }

        resultado.clear();
        for (PontoDeRecarga p : encontrados) {
            resultado.addElement(p);
        }
        mapa.mostrar(encontrados);
    }
}
