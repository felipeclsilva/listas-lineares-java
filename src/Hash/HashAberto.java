/*
* A busca da função de Hash deve atender as seguintes condições:
* - Deve gerar o menor número de colisões
* - A probabilidade de gerar o endereço deve ser a mesma para todos os indices da array
* - Tempo de cálculo da função pelo computador deve ser pequeno
*/

package Hash;

public class HashAberto {
    private Object[] tabela;

    public HashAberto() {
        tabela = new Object[10];
    }

    public HashAberto(int n) {
        tabela = new Object[n];
    }

    public void add(int elemento) {
        int posicao = elemento % tabela.length;
        int novaPosicao = posicao;

        // Tentativa Linear
        while  (tabela[novaPosicao] != null) {
            posicao++;
            novaPosicao = posicao % tabela.length;
        }

        tabela[novaPosicao] = elemento;
    }

    public void remove(int elemento) {
        int posicao = elemento % tabela.length;
        tabela[posicao] = null;
    }

    public boolean contains(int elemento) {
        int posicao = elemento % tabela.length;
        return tabela[posicao] == (Object) elemento;
    }

    @Override
    public String toString() {
        String saida = "[ ";

        for (int i = 0; i < tabela.length; i++) {
            saida += tabela[i] + " ";
        }

        saida += "]";

        return saida;
    }
}
