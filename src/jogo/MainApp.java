package jogo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainApp extends JFrame implements ActionListener {

    private JButton btnSelecionar, btnCorrida;
    private CavaloSelectorGUI selectorGUI;

    public MainApp() {
        super("Corrida de Cavalos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(2, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));

        btnSelecionar = new JButton("Selecionar Cavalos");
        btnCorrida = new JButton("Iniciar Corrida");

        btnSelecionar.addActionListener(this);
        btnCorrida.addActionListener(this);

        panel.add(btnSelecionar);
        panel.add(btnCorrida);

        add(panel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == btnSelecionar) abrirSelecionador();
        else if (src == btnCorrida) iniciarCorrida();
    }

    private void abrirSelecionador() {
        if (selectorGUI == null) selectorGUI = new CavaloSelectorGUI();
        selectorGUI.setVisible(true);
    }

    private void iniciarCorrida() {
        if (selectorGUI == null || selectorGUI.getSelecionado1() == null || selectorGUI.getSelecionado2() == null) {
            JOptionPane.showMessageDialog(this, "Selecione dois cavalos antes de iniciar a corrida!");
            return;
        }

        Cavalo c1 = selectorGUI.getSelecionado1();
        Cavalo c2 = selectorGUI.getSelecionado2();
        Cavalo vencedor = (c1.getSorte() >= c2.getSorte()) ? c1 : c2;

        JOptionPane.showMessageDialog(this,
                "Corrida entre:\n" + c1.getDescricao() + " e " + c2.getDescricao() +
                "\n\nVencedor: " + vencedor.getDescricao() + "!");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}