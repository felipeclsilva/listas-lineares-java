package Pilha;

public class PilhaDinamica {
    protected No topo = null;
    protected int cont = 0;

    public void push(int elemento) {
        No novo = new No(elemento);

        if (topo == null) {
            topo = novo;
        } else {
            novo.proximo = topo;
            topo = novo;
        }

        cont++;
    }

    public Integer pop() {
        if (cont == 0) {
            System.out.println("A lista está vazia.");
            return null;
        }

        int aux = topo.dado;
        topo = topo.proximo;
        cont--;
        return aux;
    }

    public boolean empty() { // A pilha está vazia?
        return cont == 0;
    }

    public int peak() { // Retorna o topo da pilha
        return topo.dado;
    }

    public int size() {
        return cont;
    }

    public void clear() {
        topo = null;
        cont = 0;
    }

    public String toString() {
        String saida = "[";

        No aux = topo;

        while (aux != null) {
            saida += " " + aux.dado;
            aux = aux.proximo;
        }

        saida += " ]";

        return saida;
    }
}
