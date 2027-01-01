package Fila;

public class No {
    public Object dado;
    public No proximo;
    public No anterior;

    No(Object dado) { // Construtor
        this.dado = dado;
        this.proximo = null;
        this.anterior = null;
    }
}
