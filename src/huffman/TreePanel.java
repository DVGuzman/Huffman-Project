package huffman;

import javax.swing.*;
import java.awt.*;

class TreePanel extends JPanel {

    private Nodo raiz;

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(800, 400);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (raiz != null) {
            dibujarArbol(g, raiz, getWidth() / 2, 40, getWidth() / 4);
        }
    }

    private void dibujarArbol(Graphics g, Nodo nodo, int x, int y, int offset) {
        if (nodo == null) return;

        g.setColor(new Color(255, 105, 180));
        g.fillOval(x - 15, y - 15, 30, 30);

        g.setColor(Color.WHITE);
        String texto = nodo.caracter == '\0' ? "*" : String.valueOf(nodo.caracter);
        g.drawString(texto, x - 5, y + 5);

        g.setColor(Color.BLACK);

        int nuevoOffset = Math.max(offset / 2, 30);

        if (nodo.izquierda != null) {
            g.drawLine(x, y, x - offset, y + 60);
            dibujarArbol(g, nodo.izquierda, x - offset, y + 60, nuevoOffset);
        }

        if (nodo.derecha != null) {
            g.drawLine(x, y, x + offset, y + 60);
            dibujarArbol(g, nodo.derecha, x + offset, y + 60, nuevoOffset);
        }
    }
}