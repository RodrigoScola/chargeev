import org.jxmapviewer.JXMapViewer;
import org.jxmapviewer.OSMTileFactoryInfo;
import org.jxmapviewer.input.PanMouseInputListener;
import org.jxmapviewer.input.ZoomMouseWheelListenerCursor;
import org.jxmapviewer.viewer.DefaultTileFactory;
import org.jxmapviewer.viewer.DefaultWaypoint;
import org.jxmapviewer.viewer.GeoPosition;
import org.jxmapviewer.viewer.WaypointPainter;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.geom.Point2D;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MapaPontos extends JXMapViewer {

    static class Marcador extends DefaultWaypoint {
        PontoDeRecarga ponto;

        Marcador(PontoDeRecarga ponto) {
            super(ponto.latitude, ponto.longitude);
            this.ponto = ponto;
        }
    }

    WaypointPainter<Marcador> pintor = new WaypointPainter<>();
    PontoDeRecarga destacado;
    Set<GeoPosition> posicoes = new HashSet<>();

    public MapaPontos() {
        DefaultTileFactory fabrica = new DefaultTileFactory(new OSMTileFactoryInfo());
        fabrica.setUserAgent("ChargeEV-demo/1.0 (projeto de faculdade)");
        setTileFactory(fabrica);

        PanMouseInputListener arrastar = new PanMouseInputListener(this);
        addMouseListener(arrastar);
        addMouseMotionListener(arrastar);
        addMouseWheelListener(new ZoomMouseWheelListenerCursor(this));

        pintor.setRenderer((g, mapa, marcador) -> desenharMarcador(g, marcador));
        setOverlayPainter(pintor);

        addComponentListener(new ComponentAdapter() {
            public void componentResized(ComponentEvent e) {
                if (destacado == null) enquadrar();
            }
        });
    }

    void mostrar(List<PontoDeRecarga> pontos) {
        Set<Marcador> marcadores = new HashSet<>();
        posicoes = new HashSet<>();
        for (PontoDeRecarga p : pontos) {
            Marcador m = new Marcador(p);
            marcadores.add(m);
            posicoes.add(m.getPosition());
        }
        pintor.setWaypoints(marcadores);
        destacado = null;
        enquadrar();
    }

    void enquadrar() {
        if (getWidth() == 0) return;
        if (posicoes.size() == 1) {
            setZoom(3);
            setAddressLocation(posicoes.iterator().next());
        } else if (!posicoes.isEmpty()) {
            zoomToBestFit(posicoes, 0.8);
        }
        repaint();
    }

    void focar(PontoDeRecarga p) {
        destacado = p;
        setZoom(2);
        setAddressLocation(new GeoPosition(p.latitude, p.longitude));
        repaint();
    }

    void desenharMarcador(Graphics2D g, Marcador marcador) {
        if (marcador.ponto == destacado) return;
        Point2D pixel = getTileFactory().geoToPixel(marcador.getPosition(), getZoom());
        desenharBolinha(g, (int) pixel.getX(), (int) pixel.getY(), 8, marcador.ponto);
    }

    @Override
    protected void paintComponent(Graphics g0) {
        super.paintComponent(g0);
        if (destacado == null) return;

        Graphics2D g = (Graphics2D) g0.create();
        Point2D pixel = convertGeoPositionToPoint(new GeoPosition(destacado.latitude, destacado.longitude));
        int x = (int) pixel.getX();
        int y = (int) pixel.getY();
        int r = 11;
        desenharBolinha(g, x, y, r, destacado);

        String texto = destacado.estabelecimento + " - " + destacado.nome;
        g.setFont(getFont().deriveFont(Font.BOLD, 13f));
        FontMetrics fm = g.getFontMetrics();
        int largura = fm.stringWidth(texto) + 16;
        int tx = x - largura / 2;
        int ty = y - r - 32;
        g.setColor(Color.WHITE);
        g.fillRoundRect(tx, ty, largura, 24, 10, 10);
        g.setColor(new Color(0xD1D5DB));
        g.drawRoundRect(tx, ty, largura, 24, 10, 10);
        g.setColor(new Color(0x111827));
        g.drawString(texto, tx + 8, ty + 17);
        g.dispose();
    }

    void desenharBolinha(Graphics2D g, int x, int y, int r, PontoDeRecarga p) {
        Color cor = Main.VERDE;
        if (p.status.equals("Reservado")) cor = new Color(0xF59E0B);
        if (p.status.equals("Em uso")) cor = new Color(0xDC2626);

        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(cor);
        g.fillOval(x - r, y - r, r * 2, r * 2);
        g.setColor(Color.WHITE);
        g.setStroke(new BasicStroke(2.5f));
        g.drawOval(x - r, y - r, r * 2, r * 2);
    }
}
