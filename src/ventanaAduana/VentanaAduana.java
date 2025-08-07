package ventanaAduana;

import estadoRevision.EstadoRevision;
import panelResultado.PanelResultado;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class VentanaAduana extends JFrame {
    private JComboBox<String> comboOrigen;
    private JSpinner spinnerBultos;
    private JButton btnSortear;
    private PanelResultado panelResultado;

    private int totalRevisados = 0;
    private int totalNoRevisados = 0;

    public VentanaAduana() {
        setTitle("Bultos revisado: 0 | Bultos No revisados: 0");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        JPanel panelSuperior = new JPanel();
        setVisible(true);

        comboOrigen = new JComboBox<>(new String[]{"Interior", "Exterior"});
        spinnerBultos = new JSpinner(new SpinnerNumberModel(0, 0, 10, 1));
        btnSortear = new JButton("Sortear");

        panelSuperior.add(new Label("Origen"));
        panelSuperior.add(comboOrigen);
        panelSuperior.add(new Label("Bultos"));
        panelSuperior.add(spinnerBultos);
        panelSuperior.add(btnSortear);

        panelResultado = new PanelResultado();
        add(panelSuperior, BorderLayout.NORTH);
        add(panelResultado, BorderLayout.SOUTH);

        btnSortear.addActionListener(e -> sortear());
    }

    private void sortear(){
        int bultos =(int) spinnerBultos.getValue();

        if(bultos == 0){
            JOptionPane.showMessageDialog(this,"Debe seleccionar al menos 1 bulto","Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        EstadoRevision revision;
        if(bultos > 5){
            revision = EstadoRevision.REVISADO;
        }else{
            int numeroBultos = new Random().nextInt(3)+1;
            revision = (numeroBultos == 1) ? EstadoRevision.REVISADO : EstadoRevision.NO_REVISADO;
        }

        if(revision.equals(EstadoRevision.REVISADO)){
            totalRevisados = totalRevisados + bultos;
        }else{
            totalNoRevisados =  totalNoRevisados +bultos;
        }
        panelResultado.setEstadoRevision(revision);
        actualizarTitulo();
        spinnerBultos.setValue(0);
    }

    private void actualizarTitulo(){
        setTitle("Bultos revisados "+ totalRevisados + " Bultos No Revisado " + totalNoRevisados);
    }

}
