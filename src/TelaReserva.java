import javax.swing.*;
import java.awt.*;

// F5 - Reservar ponto de recarga e pagar a taxa de reserva
public class TelaReserva extends JPanel {
    JComboBox<Motorista> campoMotorista = new JComboBox<>();
    JComboBox<PontoDeRecarga> campoPonto = new JComboBox<>();
    JTextField campoHorario = new JTextField("14:30");
    JComboBox<String> campoPagamento = new JComboBox<>(new String[] { "Pix", "Cartão" });
    JTextArea lista = new JTextArea();

    public TelaReserva() {
        JButton botao = new JButton("Pagar R$ " + Reserva.TAXA + " e reservar");
        botao.addActionListener(e -> reservar());

        JPanel formulario = new JPanel(new GridLayout(0, 2, 5, 5));
        formulario.add(new JLabel("Motorista:"));
        formulario.add(campoMotorista);
        formulario.add(new JLabel("Ponto de recarga:"));
        formulario.add(campoPonto);
        formulario.add(new JLabel("Horário de chegada:"));
        formulario.add(campoHorario);
        formulario.add(new JLabel("Forma de pagamento:"));
        formulario.add(campoPagamento);
        formulario.add(new JLabel());
        formulario.add(botao);

        lista.setEditable(false);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(lista), BorderLayout.CENTER);
        atualizar();
    }

    void reservar() {
        Motorista motorista = (Motorista) campoMotorista.getSelectedItem();
        PontoDeRecarga ponto = (PontoDeRecarga) campoPonto.getSelectedItem();
        String pagamento = (String) campoPagamento.getSelectedItem();

        Reserva reserva = new Reserva(motorista, ponto, campoHorario.getText(), pagamento);
        Dados.reservas.add(reserva);
        ponto.status = "Reservado";

        JOptionPane.showMessageDialog(this, "Pagamento aprovado via " + pagamento + "!\nReserva confirmada.");
        atualizar();
    }

    // Recarrega as listas (chamado quando trocamos de aba)
    void atualizar() {
        campoMotorista.removeAllItems();
        for (Motorista m : Dados.motoristas) {
            campoMotorista.addItem(m);
        }

        campoPonto.removeAllItems();
        for (PontoDeRecarga p : Dados.pontos) {
            campoPonto.addItem(p);
        }

        lista.setText("Reservas feitas:\n");
        for (Reserva r : Dados.reservas) {
            lista.append(r + "\n");
        }
    }
}
