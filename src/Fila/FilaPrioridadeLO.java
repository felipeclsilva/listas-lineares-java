package Fila;

// Fila de Prioridade com Lista Ordenada
public class FilaPrioridadeLO {
    protected NoP primeiro = null;
    protected NoP ultimo = null;
    protected int cont = 0;

    public void enqueue(Object elemento, int prioridade) {
        NoP novo = new NoP(elemento, prioridade);

        if (primeiro == null) {
            primeiro = novo;
            ultimo = novo;
        } else if (novo.prioridade < primeiro.prioridade) {
            novo.proximo = primeiro;
            primeiro.anterior = novo;
            primeiro = novo;
        } else if (novo.prioridade >= ultimo.prioridade) {
            ultimo.proximo = novo;
            novo.anterior = ultimo;
            ultimo = novo;
        } else {
            NoP atual = primeiro;

            while (atual != null && novo.prioridade >= atual.prioridade) {
                atual = atual.proximo;
            }

            atual.anterior.proximo = novo;
            novo.anterior = atual.anterior;
            atual.anterior = novo;
            novo.proximo = atual;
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

        NoP aux = primeiro;

        while (aux != null) {
            saida += " " + aux.dado + "(" + aux.prioridade + ")";
            aux = aux.proximo;
        }

        saida += " ]";

        return saida;
    }
}
