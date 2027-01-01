package Lista;

public interface Lista {
    public void add(int elemento);
    public void add(int posicao, int elemento);
    public int size();
    public void clear();
    public boolean contains(int elemento);
    public void remove(Integer elemento);
    public void remove(int posicao);
    public Integer get(int posicao);
    public int indexOf(int elemento);
}
