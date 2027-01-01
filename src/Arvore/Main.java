package Arvore;

public class Main {
    public static void main(String[] args) {
        ArvoreBinBusca arvore = new ArvoreBinBusca();

        arvore.add(7);
        arvore.add(5);
        arvore.add(12);
        arvore.add(2);
        arvore.add(6);
        arvore.add(9);
        arvore.add(21);
        arvore.add(19);
        arvore.add(25);

        System.out.print("Pré-ordem: ");
        arvore.preOrdem();
        System.out.print("\nEm ordem: ");
        arvore.emOrdem();
        System.out.print("\nPós-ordem: ");
        arvore.posOrdem();
        System.out.println("\n\nContém 500?: " + arvore.contains(500));
        System.out.println("Contém 7?: " + arvore.contains(7));

        arvore.remover(7);
        arvore.remover(5);
        arvore.remover(12);

        System.out.println("\nÁrvore após remoção:\n");
        System.out.print("Pré-ordem: ");
        arvore.preOrdem();
        System.out.print("\nEm ordem: ");
        arvore.emOrdem();
        System.out.print("\nPós-ordem: ");
        arvore.posOrdem();

        arvore.clear();
        System.out.println("\n\nÁrvore limpa. Contém 9?: " + arvore.contains(9));
    }
}
