import javax.swing.*;
import java.awt.*;

public class TelaMotorista extends JPanel {
    JTextField campoNome = new JTextField();
    JTextField campoCpf = new JTextField();
    JTextField campoEmail = new JTextField();
    JTextField campoModelo = new JTextField();
    JComboBox<String> campoConector = new JComboBox<>(Dados.CONECTORES);
    DefaultListModel<Motorista> itens = new DefaultListModel<>();
    JList<Motorista> lista = new JList<>(itens);
    JButton botao = new JButton("Cadastrar motorista");

    public TelaMotorista() {
        botao.addActionListener(e -> cadastrar());
        JButton botaoLimpar = new JButton("Limpar");
        botaoLimpar.addActionListener(e -> limpar());
        Main.estiloSecundario(botaoLimpar);

        JPanel botoes = new JPanel(new GridLayout(1, 2, 5, 5));
        botoes.add(botaoLimpar);
        botoes.add(botao);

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
        formulario.add(botoes);

        lista.addListSelectionListener(e -> {
            Motorista m = lista.getSelectedValue();
            if (m == null) return;
            campoNome.setText(m.nome);
            campoCpf.setText(m.cpf);
            campoEmail.setText(m.email);
            campoModelo.setText(m.veiculo.modelo);
            campoConector.setSelectedItem(m.veiculo.conector);
            botao.setText("Salvar alterações");
        });

        JScrollPane rolagem = new JScrollPane(lista);
        rolagem.setBorder(BorderFactory.createTitledBorder("Motoristas cadastrados (clique para editar)"));

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(formulario, BorderLayout.NORTH);
        add(rolagem, BorderLayout.CENTER);
        mostrarLista();
    }

    void cadastrar() {
        Motorista selecionado = lista.getSelectedValue();
        String conector = (String) campoConector.getSelectedItem();
        String nome = campoNome.getText().trim();
        String cpf = campoCpf.getText().trim();
        String email = campoEmail.getText().trim();
        String modelo = campoModelo.getText().trim();

        Validacao.limparErros(campoNome, campoCpf, campoEmail, campoModelo);
        Validacao v = new Validacao();

        if (nome.length() < 3) {
            v.erro(campoNome, "Nome deve ter pelo menos 3 letras.");
        } else if (!nome.matches("[\\p{L} '.-]+")) {
            v.erro(campoNome, "Nome deve ter apenas letras.");
        }

        if (cpf.isEmpty()) {
            v.erro(campoCpf, "CPF é obrigatório.");
        } else if (!Validacao.cpfValido(cpf)) {
            v.erro(campoCpf, "CPF inválido.");
        } else {
            cpf = Validacao.formatarCpf(cpf);
            for (Motorista m : Dados.motoristas) {
                if (m != selecionado && m.cpf.replaceAll("\\D", "").equals(cpf.replaceAll("\\D", ""))) {
                    v.erro(campoCpf, "Já existe um motorista com este CPF (" + m.nome + ").");
                    break;
                }
            }
        }

        if (email.isEmpty()) {
            v.erro(campoEmail, "E-mail é obrigatório.");
        } else if (!Validacao.emailValido(email)) {
            v.erro(campoEmail, "E-mail inválido (ex.: nome@email.com).");
        }

        v.obrigatorio(campoModelo, "Modelo do veículo");

        if (!v.ok(this)) return;

        if (selecionado == null) {
            Veiculo veiculo = new Veiculo(modelo, conector);
            Dados.motoristas.add(new Motorista(nome, cpf, email, veiculo));
            JOptionPane.showMessageDialog(this, "Motorista cadastrado!");
        } else {
            selecionado.nome = nome;
            selecionado.cpf = cpf;
            selecionado.email = email;
            selecionado.veiculo.modelo = modelo;
            selecionado.veiculo.conector = conector;
            JOptionPane.showMessageDialog(this, "Motorista atualizado!");
        }

        mostrarLista();
        limpar();
    }

    void limpar() {
        lista.clearSelection();
        Validacao.limparErros(campoNome, campoCpf, campoEmail, campoModelo);
        campoNome.setText("");
        campoCpf.setText("");
        campoEmail.setText("");
        campoModelo.setText("");
        campoConector.setSelectedIndex(0);
        botao.setText("Cadastrar motorista");
    }

    void mostrarLista() {
        itens.clear();
        for (Motorista m : Dados.motoristas) {
            itens.addElement(m);
        }
    }
}
