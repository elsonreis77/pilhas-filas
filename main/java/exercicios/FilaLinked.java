package exercicios;

import java.util.LinkedList;

public class FilaLinked {
    private LinkedList<Integer> lista = new LinkedList<>();

    public void enqueue(int valor) {
        lista.addLast(valor);
    }

    public int dequeue() {
        if (isEmpty()) throw new IllegalStateException("Fila vazia");
        return lista.removeFirst();
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Fila vazia");
        return lista.getFirst();
    }

    public boolean isEmpty() {
        return lista.isEmpty();
    }

    public int size() {
        return lista.size();
    }
}
