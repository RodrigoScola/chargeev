import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.util.List;

public class Main {
    static final Color VERDE = new Color(0x10B981);
    static final Color VERDE_ESCURO = new Color(0x047857);

    public static void main(String[] args) {
        aplicarTema();
        Dados.carregarExemplos();

        TelaReserva telaReserva = new TelaReserva();
        TelaRecarga telaRecarga = new TelaRecarga();

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("F1 Motorista", new TelaMotorista());
        abas.addTab("F2 Ponto de recarga", new TelaPonto());
        abas.addTab("F4 Buscar", new TelaBusca());
        abas.addTab("F5 Reservar", telaReserva);
        abas.addTab("F6 Recarga", telaRecarga);
        abas.addTab("F10 Monitoramento", new TelaMonitoramento());

        abas.addChangeListener(e -> {
            telaReserva.atualizar();
            telaRecarga.atualizar();
        });

        JFrame janela = new JFrame("ChargeEV");
        janela.add(criarCabecalho(), BorderLayout.NORTH);
        janela.add(abas, BorderLayout.CENTER);
        janela.setSize(900, 620);
        janela.setLocationRelativeTo(null);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setIconImages(List.of(desenharIcone(16), desenharIcone(32), desenharIcone(48), desenharIcone(256)));
        janela.setVisible(true);
    }

    static void aplicarTema() {
        FlatLightLaf.setup();

        UIManager.put("defaultFont", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("Component.accentColor", VERDE);
        UIManager.put("Component.focusColor", VERDE);
        UIManager.put("Component.arc", 10);
        UIManager.put("Button.arc", 10);
        UIManager.put("TextComponent.arc", 10);
        UIManager.put("ProgressBar.arc", 10);

        UIManager.put("Button.background", VERDE);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.hoverBackground", new Color(0x059669));
        UIManager.put("Button.pressedBackground", VERDE_ESCURO);
        UIManager.put("Button.borderColor", VERDE);
        UIManager.put("Button.hoverBorderColor", new Color(0x059669));
        UIManager.put("Button.font", new Font("Segoe UI", Font.BOLD, 14));

        UIManager.put("TextComponent.margin", new Insets(6, 8, 6, 8));
        UIManager.put("TextArea.margin", new Insets(10, 12, 10, 12));
        UIManager.put("TextArea.background", Color.WHITE);
        UIManager.put("TextArea.inactiveBackground", Color.WHITE);
        UIManager.put("ScrollPane.arc", 10);

        UIManager.put("TabbedPane.tabHeight", 40);
        UIManager.put("TabbedPane.underlineColor", VERDE);
        UIManager.put("TabbedPane.inactiveUnderlineColor", VERDE);
        UIManager.put("TabbedPane.selectedForeground", VERDE_ESCURO);
        UIManager.put("TabbedPane.tabAreaInsets", new Insets(0, 10, 0, 10));

        UIManager.put("ProgressBar.foreground", VERDE);
        UIManager.put("ProgressBar.background", new Color(0xE5E7EB));
    }

    static void estiloSecundario(JButton botao) {
        botao.putClientProperty("FlatLaf.style",
                "background: #FFFFFF; foreground: #374151; borderColor: #D1D5DB;"
                + "hoverBackground: #F3F4F6; hoverBorderColor: #9CA3AF; pressedBackground: #E5E7EB");
    }

    static BufferedImage desenharIcone(int tamanho) {
        BufferedImage img = new BufferedImage(tamanho, tamanho, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = img.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        double t = tamanho;
        g.setPaint(new GradientPaint(0, 0, VERDE, (float) t, (float) t, VERDE_ESCURO));
        g.fill(new RoundRectangle2D.Double(0, 0, t, t, t * 0.4, t * 0.4));

        Path2D raio = new Path2D.Double();
        raio.moveTo(t * 0.58, t * 0.10);
        raio.lineTo(t * 0.24, t * 0.56);
        raio.lineTo(t * 0.47, t * 0.56);
        raio.lineTo(t * 0.40, t * 0.90);
        raio.lineTo(t * 0.76, t * 0.42);
        raio.lineTo(t * 0.53, t * 0.42);
        raio.closePath();
        g.setColor(Color.WHITE);
        g.fill(raio);
        g.dispose();
        return img;
    }

    static JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setPaint(new GradientPaint(0, 0, VERDE_ESCURO, getWidth(), 0, VERDE));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        cabecalho.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));

        JLabel titulo = new JLabel("ChargeEV");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        titulo.setForeground(Color.WHITE);

        JLabel subtitulo = new JLabel("Recarga de veículos elétricos");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(255, 255, 255, 210));

        cabecalho.add(titulo, BorderLayout.WEST);
        cabecalho.add(subtitulo, BorderLayout.EAST);
        return cabecalho;
    }
}
