package Lista;

public class ListaEstatica implements Lista {
    private int[] v;
    private int cont = 0;

    ListaEstatica() {
        v = new int[10];
    }

    ListaEstatica(int n) {
        v = new int[n];
    }

    public void add(int elemento) {
        if (cont == v.length) {
            int[] novoVetor = new int[v.length * 2];

            for (int i = 0; i < v.length; i++) {
                novoVetor[i] = v[i];
            }
            
            v = novoVetor;
        }

        v[cont] = elemento;
        cont++;
    }

    public void add(int posicao, int elemento) {
        for (int i = cont; i > posicao; i--) {
            v[i] = v[i-1];
        }

        v[posicao] = elemento;
        cont++;
    }

    public int size() {
        return cont;
    }

    public void clear() {
        v = new int[10];
        cont = 0;
    }

    public void remove(int posicao) {
        for (int i = posicao; i < cont-1; i++) {
            v[i] = v[i + 1];
        }
        cont--;
    }

    public void remove(Integer elemento) {
        int posicao = indexOf(elemento);

        if (posicao == -1) {
            throw new IllegalArgumentException("Elemento nao encontrado: " + elemento);
        }

        remove(posicao);
    }

    public int indexOf(int elemento) {
        for (int i = 0; i < cont; i++) {
            if (elemento == v[i]) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(int elemento) {
        for (int i = 0; i < cont; i++) {
            if (v[i] == elemento) {
                return true;
            }
        }
        return false;
    }

    public Integer get(int posicao) {
        return v[posicao];
    }

    @Override
    public String toString() {
        String saida = "[";

        for (int i = 0; i < cont; i++) {
            saida += " " + v[i];
        }

        saida += " ]";

        return saida;
    }
}


