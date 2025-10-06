package exercicios;

import java.util.LinkedList;

public class PilhaLinked {
    private LinkedList<Integer> lista = new LinkedList<>();

    public void push(int valor) {
        lista.addFirst(valor);
    }

    public int pop() {
        if (isEmpty()) throw new IllegalStateException("Pilha vazia");
        return lista.removeFirst();
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Pilha vazia");
        return lista.getFirst();
    }

    public boolean isEmpty() {
        return lista.isEmpty();
    }

    public int size() {
        return lista.size();
    }
}
