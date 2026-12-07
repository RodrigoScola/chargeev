import javax.swing.*;
import java.awt.*;

public class TelaPonto extends JPanel {
    JTextField campoEstabelecimento = new JTextField();
    JTextField campoNome = new JTextField();
    JTextField campoPotencia = new JTextField();
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    JTextField campoTarifa = new JTextField();
    JTextField campoLatitude = new JTextField();
    JTextField campoLongitude = new JTextField();
    DefaultListModel<PontoDeRecarga> itens = new DefaultListModel<>();
    JList<PontoDeRecarga> lista = new JList<>(itens);
    JButton botao = new JButton("Cadastrar ponto");

    public TelaPonto() {
        botao.addActionListener(e -> cadastrar());
        JButton botaoLimpar = new JButton("Limpar");
        botaoLimpar.addActionListener(e -> limpar());
        Main.estiloSecundario(botaoLimpar);

        JPanel botoes = new JPanel(new GridLayout(1, 2, 5, 5));
        botoes.add(botaoLimpar);
        botoes.add(botao);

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
        formulario.add(new JLabel("Latitude (ex.: -29.3786):"));
        formulario.add(campoLatitude);
        formulario.add(new JLabel("Longitude (ex.: -50.8737):"));
        formulario.add(campoLongitude);
        formulario.add(new JLabel());
        formulario.add(botoes);

        lista.addListSelectionListener(e -> {
            PontoDeRecarga p = lista.getSelectedValue();
            if (p == null) return;
            campoEstabelecimento.setText(p.estabelecimento);
            campoNome.setText(p.nome);
            campoPotencia.setText(String.valueOf(p.potencia));
            campoConector.setSelectedItem(p.conector);
            campoTarifa.setText(String.valueOf(p.tarifa));
            campoLatitude.setText(String.valueOf(p.latitude));
            campoLongitude.setText(String.valueOf(p.longitude));
            botao.setText("Salvar alterações");
        });

        JScrollPane rolagem = new JScrollPane(lista);
        rolagem.setBorder(BorderFactory.createTitledBorder("Pontos de recarga cadastrados (clique para editar)"));

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(rolagem, BorderLayout.CENTER);
        mostrarLista();
    }

    void cadastrar() {
        PontoDeRecarga selecionado = lista.getSelectedValue();
        String estabelecimento = campoEstabelecimento.getText().trim();
        String nome = campoNome.getText().trim();
        String conector = (String) campoConector.getSelectedItem();

        Validacao.limparErros(campoEstabelecimento, campoNome, campoPotencia, campoConector, campoTarifa, campoLatitude, campoLongitude);
        Validacao v = new Validacao();

        v.obrigatorio(campoEstabelecimento, "Estabelecimento");
        v.obrigatorio(campoNome, "Nome do ponto");
        double potencia = v.numero(campoPotencia, "Potência (kW)", 1, 400);
        double tarifa = v.numero(campoTarifa, "Tarifa (R$/kWh)", 0.01, 20);
        double latitude = v.numero(campoLatitude, "Latitude", -90, 90);
        double longitude = v.numero(campoLongitude, "Longitude", -180, 180);

        if (!estabelecimento.isEmpty() && !nome.isEmpty()) {
            for (PontoDeRecarga p : Dados.pontos) {
                if (p != selecionado && p.estabelecimento.equalsIgnoreCase(estabelecimento)
                        && p.nome.equalsIgnoreCase(nome)) {
                    v.erro(campoNome, "Já existe um \"" + nome + "\" em " + p.estabelecimento + ".");
                    break;
                }
            }
        }

        if (selecionado != null && selecionado.status.equals("Em uso") && !selecionado.conector.equals(conector)) {
            v.erro(campoConector, "Não dá para trocar o conector de um ponto que está em uso.");
        }

        if (!v.ok(this)) return;

        if (selecionado == null) {
            Dados.pontos.add(new PontoDeRecarga(estabelecimento, nome, potencia, conector, tarifa, latitude, longitude));
            JOptionPane.showMessageDialog(this, "Ponto de recarga cadastrado!");
        } else {
            selecionado.estabelecimento = estabelecimento;
            selecionado.nome = nome;
            selecionado.potencia = potencia;
            selecionado.conector = conector;
            selecionado.tarifa = tarifa;
            selecionado.latitude = latitude;
            selecionado.longitude = longitude;
            JOptionPane.showMessageDialog(this, "Ponto de recarga atualizado!");
        }

        mostrarLista();
        limpar();
    }

    void limpar() {
        lista.clearSelection();
        Validacao.limparErros(campoEstabelecimento, campoNome, campoPotencia, campoConector, campoTarifa, campoLatitude, campoLongitude);
        campoEstabelecimento.setText("");
        campoNome.setText("");
        campoPotencia.setText("");
        campoConector.setSelectedIndex(0);
        campoTarifa.setText("");
        campoLatitude.setText("");
        campoLongitude.setText("");
        botao.setText("Cadastrar ponto");
    }

    void mostrarLista() {
        itens.clear();
        for (PontoDeRecarga p : Dados.pontos) {
            itens.addElement(p);
        }
    }
}
