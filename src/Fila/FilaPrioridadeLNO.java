package Fila;

// Fila de Prioridade comLista Não Ordenada
public class FilaPrioridadeLNO {
    protected NoP primeiro = null;
    protected NoP ultimo = null;
    protected int cont = 0;

    // Adiciona no final fa fila. A lista é estruturada como uma LNO, mas obedecendo à lógica da Fila de Prioridade
    public void enqueue(Object elemento, int prioridade) {
        NoP novo = new NoP(elemento, prioridade);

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

    // Dequeue retira elemento com menor prioridade ao mesmo tempo que obedece à lógica FIFO
    public void dequeue() {
        if (cont == 0) {
            System.out.println("Fila vazia!");
        } else if (cont == 1) {
            primeiro = null;
            ultimo = null;
            cont--;
        } else {
            NoP aux = primeiro;
            NoP menor = aux;

            while (aux != null) {
                if (aux.prioridade < menor.prioridade) {
                    menor = aux;
                }
                aux = aux.proximo;
            }

            if (menor == primeiro) {
                primeiro = primeiro.proximo;
                primeiro.anterior = null;
            } else if (menor == ultimo) {
                ultimo = ultimo.anterior;
                ultimo.proximo = null;
            } else {
                menor.anterior.proximo = menor.proximo;
                menor.proximo.anterior = menor.anterior;
            }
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
