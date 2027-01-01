package Pilha;

public class Main {
    public static void main(String[] args) {
        PilhaEstatica pilha = new PilhaEstatica();
        // PilhaDinamica pilha = new PilhaDinamica();

        System.out.println("Pilha está vazia?: " + pilha.empty());
        pilha.push(3);
        System.out.println(pilha);
        pilha.push(7);
        System.out.println(pilha);
        pilha.push(5);
        System.out.println(pilha);
        pilha.push(1);
        System.out.println(pilha);
        pilha.push(9);
        System.out.println(pilha);
        System.out.println(pilha.pop());
        System.out.println(pilha);
        pilha.push(4);
        System.out.println(pilha);

        System.out.println("Peak: " + pilha.peak());
        System.out.println("Size: " + pilha.size());
        pilha.clear();
        System.out.println(pilha);
    }
}
