package Fila;

public class FilaEstatica {
    private Object[] v;
    private int ini = 0;
    private int fim = -1;

    FilaEstatica() {
        v = new Object[10];
    }

    public void enqueue(Object elemento) {
        // fim++;              // Monta fila
        // v[fim] = elemento;

        if (fim == v.length) { // Ajuste que torna a fila circular
            fim = 0;
            v[fim] = elemento;
        } else {
            fim++;
            v[fim] = elemento;
        }
    }

    public void dequeue() {
        ini++;
    }

    public boolean empty() {
        return ini > fim;
    }

    public Object peak() { // Acessa o primeiro elemento da fila
        return v[ini];
    }

    public int size() {
        return fim - ini + 1;
    }

    public void clear() {
        v = new Object[10];
        ini = 0;
        fim = -1;
    }

    @Override
    public String toString() {
        String saida = "[";

        for (int i = ini; i <= fim; i++) {
            saida += " " + v[i];
        }

        saida += " ]";

        return saida;
    }
}
