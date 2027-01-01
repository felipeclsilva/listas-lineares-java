/*
    A ideia é: procurar a posição adequada, atualizando
    a raiz e comparando com elemento até cair em algum nó nulo
    e criar lá um novo nó com elemento
*/

package Arvore;

public class ArvoreBinBusca {
    private No raiz = null;

    public void add(int elemento) { // Metodo para adição na primeira chamada, usando raiz como pai da árvore
        if (this.raiz == null) { // Árvore vazia
            this.raiz = new No(elemento);
        } else {
            add(elemento, this.raiz);
        }
    }

    public void add(int elemento, No raiz) { // raiz aqui é o da subárvore
        if (elemento < raiz.dado) { // Inserir na subárvore esquerda
            if (raiz.esquerda == null) { // vazia?
                raiz.esquerda = new No(elemento);
            }
            else { // Recursão
                add(elemento, raiz.esquerda);
            }

        } else if (elemento > raiz.dado) { // Inserir na subárvore direita
            if (raiz.direita == null) { // vazia?
                raiz.direita = new No(elemento);
            }
            else { // Recursão
                add(elemento, raiz.direita);
            }
        }
        // Se for igual, despreza o elemento
    }

    public void remover(int dado) {
        if (raiz != null) {
            remover(dado, raiz, null);
        }
    }

    private void remover(int dado, No raiz, No pai) {
        if (dado == raiz.dado) {
            if (raiz.esquerda == null && raiz.direita == null) {      // Nó não tem filhos
                if (raiz == pai.esquerda)    // Nó é filho esquerdo?
                    pai.esquerda = null;
                else
                    pai.direita = null;
            }
            else if (raiz.esquerda != null && raiz.direita == null) { // Nó tem um filho (esquerdo)
                if (raiz == pai.esquerda)    // Nó é filho esquerdo?
                    pai.esquerda = raiz.esquerda;
                else
                    pai.direita = raiz.esquerda;
            }
            else if (raiz.esquerda == null && raiz.direita != null) { // Nó tem um filho (direito)
                if (raiz == pai.esquerda)    // Nó é filho esquerdo?
                    pai.esquerda = raiz.direita;
                else
                    pai.direita = raiz.direita;
            }
            else if (raiz.esquerda != null && raiz.direita != null) { // Nó tem dois filhos
                raiz.dado = menordado(raiz.direita);
                remover(raiz.dado, raiz.direita, raiz);
            }
        }
        else if (dado < raiz.dado) {
            if (raiz.esquerda != null)
                remover(dado, raiz.esquerda, raiz);
        }
        else if (dado > raiz.dado) {
            if (raiz.direita != null)
                remover(dado, raiz.direita, raiz);
        }
    }

    private int menordado(No raiz) {
        if (raiz.esquerda == null)
            return raiz.dado;
        else
            return menordado(raiz.esquerda);
    }

    public boolean contains(int elemento) {
        if (this.raiz == null) { // Árvore vazia
            return false;
        } else {
            return contains(elemento, this.raiz);
        }
    }

    public boolean contains(int elemento, No raiz) {
        if (elemento < raiz.dado) {
            if (raiz.esquerda == null) { // vazia?
                return false;
            }
            else { // Recursão
                return contains(elemento, raiz.esquerda);
            }

        } else if (elemento > raiz.dado) {
            if (raiz.direita == null) { // vazia?
                return false;
            }
            else { // Recursão
                return contains(elemento, raiz.direita);
            }
        } else {
            return true;
        }
    }

    public void clear() {
        raiz = null;
    }

    public void preOrdem() {
        preOrdem(this.raiz);
    }

    private void preOrdem(No raiz) {
        System.out.print(raiz.dado + " ");

        if (raiz.esquerda != null) {
            preOrdem(raiz.esquerda);
        }

        if (raiz.direita != null) {
            preOrdem(raiz.direita);
        }
    }

    public void emOrdem() {
        emOrdem(this.raiz);
    }

    private void emOrdem(No raiz) {
        if (raiz.esquerda != null) {
            emOrdem(raiz.esquerda);
        }

        System.out.print(raiz.dado + " ");

        if (raiz.direita != null) {
            emOrdem(raiz.direita);
        }
    }

    public void posOrdem() {
        posOrdem(this.raiz);
    }

    private void posOrdem(No raiz) {
        if (raiz.esquerda != null) {
            posOrdem(raiz.esquerda);
        }

        if (raiz.direita != null) {
            posOrdem(raiz.direita);
        }

        System.out.print(raiz.dado + " ");
    }
}
