package panelResultado;

import estadoRevision.EstadoRevision;

import javax.swing.*;
import java.awt.*;

public class PanelResultado extends JPanel {
    private EstadoRevision estadoRevision;

    public PanelResultado() {
        setPreferredSize(new Dimension(100,200));
    }

    public void setEstadoRevision(EstadoRevision estadoRevision) {
        this.estadoRevision = estadoRevision;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (estadoRevision == null) {
            return;
        } else if (estadoRevision == EstadoRevision.REVISADO) {
            g.setColor(Color.RED);
        } else {
            g.setColor(Color.green);
        }
        g.fillOval(20, 20, 50, 50);
    }
}
