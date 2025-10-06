package exercicios;

public class Main {
    public static void main(String[] args) {

        PilhaArray pilha = new PilhaArray(5);
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);
        System.out.println("Topo (peek): " + pilha.peek());
        while (!pilha.isEmpty()) {
            System.out.println("Pop: " + pilha.pop());
        }

        FilaArray fila = new FilaArray(5);
        fila.enqueue(50);
        fila.enqueue(60);
        fila.enqueue(70);
        System.out.println("Primeiro (peek): " + fila.peek());
        while (!fila.isEmpty()) {
            System.out.println("Dequeue: " + fila.dequeue());
        }

        PilhaLinked pl = new PilhaLinked();
        pl.push(1);
        pl.push(2);
        pl.push(3);
        System.out.println("Topo (peek): " + pl.peek());
        while (!pl.isEmpty()) {
            System.out.println("Pop: " + pl.pop());
        }

        FilaLinked fl = new FilaLinked();
        fl.enqueue(5);
        fl.enqueue(6);
        fl.enqueue(7);
        System.out.println("Primeiro (peek): " + fl.peek());
        while (!fl.isEmpty()) {
            System.out.println("Dequeue: " + fl.dequeue());
        }
    }
}
