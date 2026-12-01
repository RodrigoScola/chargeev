import javax.swing.*;
import java.awt.*;

// F2 - Cadastrar estabelecimento e ponto de recarga
public class TelaPonto extends JPanel {
    JTextField campoEstabelecimento = new JTextField();
    JTextField campoNome = new JTextField();
    JTextField campoPotencia = new JTextField();
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    JTextField campoTarifa = new JTextField();
    JTextArea lista = new JTextArea();

    public TelaPonto() {
        JButton botao = new JButton("Cadastrar ponto");
        botao.addActionListener(e -> cadastrar());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Estabelecimento:"));
        formulario.add(campoEstabelecimento);
        formulario.add(new JLabel("Nome do ponto:"));
        formulario.add(campoNome);
        formulario.add(new JLabel("Potência (kW):"));
        formulario.add(campoPotencia);
        formulario.add(new JLabel("Conector:"));
        formulario.add(campoConector);
        formulario.add(new JLabel("Tarifa (R$/kWh):"));
        formulario.add(campoTarifa);
        formulario.add(new JLabel());
        formulario.add(botao);

        lista.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);
        mostrarLista();
    }

    void cadastrar() {
        PontoDeRecarga ponto = new PontoDeRecarga(
                campoEstabelecimento.getText(),
                campoNome.getText(),
                Double.parseDouble(campoPotencia.getText()),
                (String) campoConector.getSelectedItem(),
                Double.parseDouble(campoTarifa.getText()));
        Dados.pontos.add(ponto);

        JOptionPane.showMessageDialog(this, "Ponto de recarga cadastrado!");
        mostrarLista();
    }

    void mostrarLista() {
        lista.setText("Pontos de recarga cadastrados:\n");
        for (PontoDeRecarga p : Dados.pontos) {
            lista.append(p + "\n");
        }
    }
}
