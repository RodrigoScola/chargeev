import javax.swing.*;
import java.util.ArrayList;

public class Validacao {
    ArrayList<String> erros = new ArrayList<>();

    void erro(JComponent campo, String mensagem) {
        erros.add(mensagem);
        campo.putClientProperty("JComponent.outline", "error");
    }

    void obrigatorio(JTextField campo, String nome) {
        if (campo.getText().trim().isEmpty()) {
            erro(campo, nome + " é obrigatório.");
        }
    }

    double numero(JTextField campo, String nome, double minimo, double maximo) {
        String texto = campo.getText().trim().replace(",", ".");
        if (texto.isEmpty()) {
            erro(campo, nome + " é obrigatório.");
            return 0;
        }
        try {
            double valor = Double.parseDouble(texto);
            if (valor < minimo || valor > maximo) {
                erro(campo, nome + " deve estar entre " + formatar(minimo) + " e " + formatar(maximo) + ".");
            }
            return valor;
        } catch (NumberFormatException e) {
            erro(campo, nome + " deve ser um número (ex.: 22 ou 1,89).");
            return 0;
        }
    }

    boolean ok(JComponent tela) {
        if (erros.isEmpty()) return true;
        String texto = "Corrija os campos abaixo:\n\n• " + String.join("\n• ", erros);
        JOptionPane.showMessageDialog(tela, texto, "Dados inválidos", JOptionPane.WARNING_MESSAGE);
        return false;
    }

    static void limparErros(JComponent... campos) {
        for (JComponent campo : campos) {
            campo.putClientProperty("JComponent.outline", null);
        }
    }

    static String formatar(double valor) {
        return valor == (long) valor ? String.valueOf((long) valor) : String.valueOf(valor);
    }

    static boolean emailValido(String email) {
        return email.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+");
    }

    static boolean cpfValido(String cpf) {
        String numeros = cpf.replaceAll("[.\\-\\s]", "");
        if (!numeros.matches("\\d{11}")) return false;
        if (numeros.chars().distinct().count() == 1) return false;

        for (int tamanho = 9; tamanho <= 10; tamanho++) {
            int soma = 0;
            for (int i = 0; i < tamanho; i++) {
                soma += (numeros.charAt(i) - '0') * (tamanho + 1 - i);
            }
            int digito = (soma * 10) % 11;
            if (digito == 10) digito = 0;
            if (digito != numeros.charAt(tamanho) - '0') return false;
        }
        return true;
    }

    static String formatarCpf(String cpf) {
        String n = cpf.replaceAll("\\D", "");
        return n.substring(0, 3) + "." + n.substring(3, 6) + "." + n.substring(6, 9) + "-" + n.substring(9);
    }
}
