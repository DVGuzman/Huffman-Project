package huffman;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class HuffmanGUI extends JFrame {

    private JTextArea inputText;
    private JTextArea outputText;
    private HuffmanTree huffman;
    private Nodo raiz;

    private TreePanel treePanel;

    public HuffmanGUI() {
        setTitle("Huffman Tree");
        setSize(900, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        huffman = new HuffmanTree();

        Color fondo = new Color(255, 240, 245);
        Color rosa = new Color(255, 105, 180);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(fondo);

        // INPUT
        inputText = new JTextArea(3, 20);
        inputText.setBorder(BorderFactory.createTitledBorder("Texto"));
        inputText.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        // OUTPUT
        outputText = new JTextArea(4, 20);
        outputText.setBorder(BorderFactory.createTitledBorder("Resultado"));
        outputText.setEditable(false);

        // BOTONES
        JButton btnCodificar = new JButton("Codificar 💕");
        JButton btnReset = new JButton("Reiniciar 🔄");
        JButton btnEjemplo = new JButton("Ejemplo ✨");

        for (JButton b : new JButton[]{btnCodificar, btnReset, btnEjemplo}) {
            b.setBackground(rosa);
            b.setForeground(Color.WHITE);
        }

        btnCodificar.addActionListener(e -> procesar());
        btnReset.addActionListener(e -> resetear());
        btnEjemplo.addActionListener(e -> inputText.setText("huffman"));

        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(fondo);

        JPanel botones = new JPanel();
        botones.add(btnCodificar);
        botones.add(btnReset);
        botones.add(btnEjemplo);

        top.add(new JScrollPane(inputText), BorderLayout.CENTER);
        top.add(botones, BorderLayout.SOUTH);

        // PANEL ÁRBOL
        treePanel = new TreePanel();

        panel.add(top, BorderLayout.NORTH);
        panel.add(new JScrollPane(outputText), BorderLayout.CENTER);
        panel.add(treePanel, BorderLayout.CENTER);
        panel.add(new JScrollPane(outputText), BorderLayout.SOUTH);
      

        add(panel);
    }

    private void procesar() {
        String texto = inputText.getText();

        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa texto");
            return;
        }

        huffman = new HuffmanTree();
        raiz = huffman.construirArbol(texto);

        outputText.setText(huffman.codificar(texto));

        treePanel.setRaiz(raiz);
        treePanel.repaint();
    }

    private void resetear() {
        inputText.setText("");
        outputText.setText("");
        raiz = null;
        treePanel.setRaiz(null);
        treePanel.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HuffmanGUI().setVisible(true));
    }
}