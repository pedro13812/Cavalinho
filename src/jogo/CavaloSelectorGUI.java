package jogo;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Random;

public class CavaloSelectorGUI extends JFrame implements ActionListener {

    private JTextField nome1Field, nome2Field;
    private JButton btnSel1, btnSel2;
    private JTextArea displayArea;
    private HashMap<String, Cavalo> banco;
    private Cavalo selecionado1, selecionado2;

public CavaloSelectorGUI () {
    super("Selecionar Cavalos");
    setSize(600, 350);
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setLocationRelativeTo(null);

    banco = new HashMap<>();
    initBanco();
    initUI();
  }
  private void initBanco() {
    banco.put("Relâmpago", new Cavalo("Relâmpago", gerarSorte()));
    banco.put("Trovão", new Cavalo("Trovão", gerarSorte()));
    banco.put("Fumaça", new Cavalo("Fumaça", gerarSorte()));
    banco.put("Ventania", new Cavalo("Ventania", gerarSorte()));
}

private int gerarSorte() {
    return new Random().nextInt(101);
}

private void initUI() {
    JPanel panel = new JPanel(new BorderLayout(10, 10));
    panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    JPanel topPanel = new JPanel(new GridLayout(2, 1, 8, 8));

    JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    p1.add(new JLabel("Cavalo 1:"));
    nome1Field = new JTextField(15);
    p1.add(nome1Field);
    btnSel1 = new JButton("Selecionar 1");
    btnSel1.addActionListener(this);
    p1.add(btnSel1);

    JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    p2.add(new JLabel("Cavalo 2:"));
    nome2Field = new JTextField(15);
    p2.add(nome2Field);
    btnSel2 = new JButton("Selecionar 2");
    btnSel2.addActionListener(this);
    p2.add(btnSel2);

    topPanel.add(p1);
    topPanel.add(p2);

    displayArea = new JTextArea();
    displayArea.setEditable(false);
    displayArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

    panel.add(topPanel, BorderLayout.NORTH);
    panel.add(new JScrollPane(displayArea), BorderLayout.CENTER);

    add(panel);
}

@Override
public void actionPerformed(ActionEvent e) {
    Object src = e.getSource();
    if (src == btnSel1) {
        selecionado1 = buscarOuCriar(nome1Field.getText().trim());
    } else if (src == btnSel2) {
        selecionado2 = buscarOuCriar(nome2Field.getText().trim());
    }
    atualizarDisplay();
}

private Cavalo buscarOuCriar(String nome) {
    if (nome.isEmpty()) return null;
    Cavalo c = banco.get(nome);
    if (c == null) {
        c = new Cavalo(nome, gerarSorte());
        banco.put(nome, c);
    }
    return c;
}

private void atualizarDisplay() {
    StringBuilder sb = new StringBuilder();
    sb.append("== SELEÇÃO ATUAL ==\n\n");
    sb.append("Cavalo 1: ").append(selecionado1 != null ? selecionado1 : "(não selecionado)").append("\n\n");
    sb.append("Cavalo 2: ").append(selecionado2 != null ? selecionado2 : "(não selecionado)").append("\n");
    displayArea.setText(sb.toString());
}

public void adicionarCavaloAoBanco(Cavalo c) {
    banco.put(c.getDescricao(), c);
}

public Cavalo getSelecionado1() { return selecionado1; }
public Cavalo getSelecionado2() { return selecionado2; }

}
