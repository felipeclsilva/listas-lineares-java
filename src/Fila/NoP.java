package Fila;

public class NoP {
    public Object dado;
    public int prioridade;
    public NoP proximo;
    public NoP anterior;

    NoP(Object dado, int prioridade) { // Construtor
        this.dado = dado;
        this.prioridade = prioridade;
        this.proximo = null;
        this.anterior = null;
    }
}
