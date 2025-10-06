package exercicios;

public class FilaArray {
    private int[] dados;
    private int inicio;
    private int fim;
    private int count;


    public FilaArray(int capacidade) {
        if (capacidade <= 0) throw new IllegalArgumentException("Capacidade deve ser maior que 0");
        dados = new int[capacidade];
        inicio = 0;
        fim = 0;
        count = 0;
    }

    public void enqueue(int valor) {
        if (count == dados.length) throw new IllegalStateException("Fila cheia");
        dados[fim] = valor;
        fim = (fim + 1) % dados.length;
        count++;
    }

    public int dequeue() {
        if (isEmpty()) throw new IllegalStateException("Fila vazia");
        int valor = dados[inicio];
        inicio = (inicio + 1) % dados.length;
        count--;
        return valor;
    }

    public int peek() {
        if (isEmpty()) throw new IllegalStateException("Fila vazia");
        return dados[inicio];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }
}
