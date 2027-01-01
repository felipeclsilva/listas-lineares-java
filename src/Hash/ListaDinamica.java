package Hash;

public class ListaDinamica {
    private No primeiro = null; // Também chamado de Head
    private No ultimo = null; // Também chamado de tail
    private int cont = 0;

    public void add(int elemento) {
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

    public void add(int posicao, int elemento) {
        if (posicao < 0 || posicao > cont) {
            throw new IndexOutOfBoundsException("Posicao invalida: " + posicao);
        }

        No novo = new No(elemento);

        if (posicao == 0) {
            novo.proximo = primeiro;

            if (primeiro != null) {
                primeiro.anterior = novo;
            } else {
                ultimo = novo;
            }

            primeiro = novo;
        } else if (posicao == cont) {
            novo.anterior = ultimo;
            ultimo.proximo = novo;
            ultimo = novo;
        } else {
            No atual = primeiro;

            for (int i = 0; i < posicao; i++) {
                atual = atual.proximo;
            }

            novo.anterior = atual.anterior;
            novo.proximo = atual;
            atual.anterior.proximo = novo;
            atual.anterior = novo;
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
