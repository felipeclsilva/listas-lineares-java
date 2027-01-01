package Lista;

public class ListaOrdenada {
    private No primeiro = null;
    private No ultimo = null;
    private int cont = 0;

    public void add(int elemento) {
        No novo = new No(elemento);

        if (primeiro == null) {
            primeiro = novo;
            ultimo = novo;
        } else if (novo.dado < primeiro.dado) {
            novo.proximo = primeiro;
            primeiro.anterior = novo;
            primeiro = novo;
        } else if (novo.dado >= ultimo.dado) {
            ultimo.proximo = novo;
            novo.anterior = ultimo;
            ultimo = novo;
        } else {
            No atual = primeiro;

            while (atual != null && novo.dado >= atual.dado) {
                atual = atual.proximo;
            }

            atual.anterior.proximo = novo;
            novo.anterior = atual.anterior;
            atual.anterior = novo;
            novo.proximo = atual;
        }

        cont++;
    }

    public void remove(Integer elemento) {
        int posicao = indexOf(elemento);

        if (posicao == -1) {
            throw new IllegalArgumentException("Elemento nao encontrado: " + elemento);
        }

        remove(posicao);
    }

    public void remove(int posicao) {
        if (posicao < 0 || posicao >= cont) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + posicao);
        }

        No atual = primeiro;

        for (int i = 0; i < posicao; i++) {
            atual = atual.proximo;
        }

        if (atual.anterior != null) {
            atual.anterior.proximo = atual.proximo;
        } else {
            primeiro = atual.proximo;
        }

        if (atual.proximo != null) {
            atual.proximo.anterior = atual.anterior;
        } else {
            ultimo = atual.anterior;
        }

        atual.proximo = null;
        atual.anterior = null;
        cont--;
    }

    public int size() {
        return cont;
    }

    public void clear() {
        primeiro = null;
        ultimo = null;
        cont = 0;
    }

    public boolean contains(int elemento) {
        No atual = primeiro;

        while (atual != null) {
            if (atual.dado == elemento) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public Integer get(int posicao) {
        if (posicao < 0 || posicao >= cont) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + posicao);
        }

        No atual = primeiro;

        for (int i = 0; i < posicao; i++) {
            atual = atual.proximo;
        }

        return atual.dado;
    }

    public int indexOf(int elemento) {
        No atual = primeiro;
        int inc = 0;

        while (atual != null) {
            if (atual.dado == elemento) {
                return inc;
            }
            atual = atual.proximo;
            inc++;
        }

        return -1;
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
