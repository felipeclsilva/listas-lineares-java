package Lista;

public class No {
    public int dado;
    public No proximo;
    public No anterior;

    No(int dado) {
        this.dado = dado;
        this.proximo = null;
        this.anterior = null;
    }
}
