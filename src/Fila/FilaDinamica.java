package Fila;

public class FilaDinamica {
    protected No primeiro = null;
    protected No ultimo = null;
    protected int cont = 0;

    public void enqueue(Object elemento) {
        No novo = new No(elemento);

        if (primeiro == null) {
            primeiro = novo;
            ultimo = novo;
        } else {
            novo.anterior = ultimo;
            ultimo.proximo = novo;
            ultimo = novo;
        }

        cont++;
    }

    public void dequeue() {
        if (cont == 0) {
            System.out.println("Fila vazia!");
        } else if (cont == 1) {
            primeiro = null;
            ultimo = null;
            cont--;
        } else {
            primeiro = primeiro.proximo;
            primeiro.anterior = null;
            cont--;
        }
    }


    public boolean empty() {
        return cont == 0;
    }

    public Object peak() {
        return primeiro.dado;
    }

    public int size() {
        return cont;
    }

    public void clear() {
        primeiro = null;
        ultimo = null;
        cont = 0;
    }

    @Override
    public String toString() {
        String saida = "[";

        No aux = primeiro;

        while (aux != null) {
            saida += " " + aux.dado;
            aux = aux.proximo;
        }

        saida += " ]";

        return saida;
    }
}
