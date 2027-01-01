// Implementação da tabela Hash Fechada com Lista Dinâmica

package Hash;

public class HashFechado {
    private ListaDinamica[] tabela;

    public HashFechado() {
        this(10);
    }

    public HashFechado(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("O tamanho da tabela deve ser maior que zero.");
        }

        tabela = new ListaDinamica[n];

        for (int i = 0; i < n; i++) {
            tabela[i] = new ListaDinamica();
        }
    }

    public void add(int elemento) {
        tabela[indice(elemento)].add(elemento);
    }

    public void remove(int elemento) {
        ListaDinamica lista = tabela[indice(elemento)];
        if (lista.contains(elemento)) {
            lista.remove(Integer.valueOf(elemento));
        }
    }

    public boolean contains(int elemento) {
        return tabela[indice(elemento)].contains(elemento);
    }

    private int indice(int elemento) {
        return Math.floorMod(elemento, tabela.length);
    }

    @Override
    public String toString() {
        String saida = "";

        for (int i = 0; i < tabela.length; i++) {
            saida += "(" + i + ")" + tabela[i] + "\n";
        }

        return saida;
    }
}
