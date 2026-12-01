import javax.swing.*;
import java.awt.*;

// F1 - Cadastrar motorista e veículo elétrico
public class TelaMotorista extends JPanel {
    JTextField campoNome = new JTextField();
    JTextField campoCpf = new JTextField();
    JTextField campoEmail = new JTextField();
    JTextField campoModelo = new JTextField();
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    JTextArea lista = new JTextArea();

    public TelaMotorista() {
        JButton botao = new JButton("Cadastrar motorista");
        botao.addActionListener(e -> cadastrar());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Nome:"));
        formulario.add(campoNome);
        formulario.add(new JLabel("CPF:"));
        formulario.add(campoCpf);
        formulario.add(new JLabel("E-mail:"));
        formulario.add(campoEmail);
        formulario.add(new JLabel("Modelo do veículo:"));
        formulario.add(campoModelo);
        formulario.add(new JLabel("Conector do veículo:"));
        formulario.add(campoConector);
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
        Veiculo veiculo = new Veiculo(campoModelo.getText(), (String) campoConector.getSelectedItem());
        Motorista motorista = new Motorista(campoNome.getText(), campoCpf.getText(), campoEmail.getText(), veiculo);
        Dados.motoristas.add(motorista);

        JOptionPane.showMessageDialog(this, "Motorista cadastrado!");
        mostrarLista();
    }

    void mostrarLista() {
        lista.setText("Motoristas cadastrados:\n");
        for (Motorista m : Dados.motoristas) {
            lista.append(m + "\n");
        }
    }
}
