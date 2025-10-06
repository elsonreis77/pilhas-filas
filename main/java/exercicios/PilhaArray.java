package exercicios;

public class PilhaArray {
    private int[] dados;
    private int topo;


    public PilhaArray(int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("Capacidade deve ser maior que 0");
        dados = new int[capacidade];
        topo = -1;
    }

    public void push(int valor) {
        if (topo + 1 == dados.length) throw new IllegalStateException("Pilha cheia");
        dados[++topo] = valor;
    }

    public int pop() {
        if (isEmpty()) throw new IllegalStateException("Pilha vazia");
        return dados[topo--];
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Pilha vazia");
        return dados[topo];
    }

    public boolean isEmpty() {
        return topo == -1;
    }

    public int size() {
        return topo + 1;
    }
}
