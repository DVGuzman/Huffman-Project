package huffman;

import java.util.*;

class HuffmanTree {

    private Map<Character, String> codigos = new HashMap<>();

    public Nodo construirArbol(String texto) {
        Map<Character, Integer> frecuencias = new HashMap<>();

        for (char c : texto.toCharArray()) {
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Nodo> cola = new PriorityQueue<>();
        for (Map.Entry<Character, Integer> entry : frecuencias.entrySet()) {
            cola.add(new Nodo(entry.getKey(), entry.getValue()));
        }

        while (cola.size() > 1) {
            Nodo izq = cola.poll();
            Nodo der = cola.poll();
            cola.add(new Nodo(izq, der));
        }

        Nodo raiz = cola.poll();
        generarCodigos(raiz, "");
        return raiz;
    }

    private void generarCodigos(Nodo nodo, String codigo) {
        if (nodo == null) return;

        if (nodo.izquierda == null && nodo.derecha == null) {
            codigos.put(nodo.caracter, codigo);
        }

        generarCodigos(nodo.izquierda, codigo + "0");
        generarCodigos(nodo.derecha, codigo + "1");
    }

    public String codificar(String texto) {
        StringBuilder resultado = new StringBuilder();
        for (char c : texto.toCharArray()) {
            resultado.append(codigos.get(c));
        }
        return resultado.toString();
    }

    public void imprimirCodigos() {
        System.out.println("\nCódigos Huffman:");
        for (Map.Entry<Character, String> entry : codigos.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public void imprimirArbol(Nodo nodo, String prefijo, boolean esIzq) {
        if (nodo != null) {
            System.out.println(prefijo + (esIzq ? "├── " : "└── ") +
                    (nodo.caracter == '\0' ? "*" : nodo.caracter) +
                    " (" + nodo.frecuencia + ")");
            imprimirArbol(nodo.izquierda, prefijo + (esIzq ? "│   " : "    "), true);
            imprimirArbol(nodo.derecha, prefijo + (esIzq ? "│   " : "    "), false);
        }
    }
}
