package Pilha;

public class PilhaEstatica {
    private int[] v;
    private int topo = -1;          // Índice do último elemento

    public PilhaEstatica() {
        v = new int[10];
    }

    public PilhaEstatica(int n) {
        v = new int[n];
    }

    public void push(int elemento) { // Empilhar
        topo++;
        v[topo] = elemento;
    }

    public Integer pop() { // Desempilhar
        if (topo == -1) {
            System.out.println("A lista está vazia.");
            return null;
        }

        int aux = v[topo];
        topo--;
        return aux;
    }

    public Integer peak() {
        return v[topo];
    }

    public int size() {
        return topo + 1;
    }

    public boolean empty() { // A pilha está vazia?
        return topo == -1;
    }

    public void clear() {
        v = new int[10];
        topo = -1;
    }

    @Override
    public String toString() {
        String saida = "[";

        for (int i = 0; i <= topo; i++) {
            saida += " " + v[i];
        }

        saida += " ]";

        return saida;
    }
}
