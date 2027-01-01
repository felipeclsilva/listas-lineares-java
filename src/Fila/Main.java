package Fila;

public class Main {
    public static void main(String[] args) {
// ------------------------------------------------------Fila----------------------------------------------------------
//        FilaEstatica fila = new FilaEstatica();
//        FilaDinamica fila = new FilaDinamica();
//
//        System.out.println("fila está vazia?: " + fila.empty());
//        fila.enqueue("João");
//        System.out.println(fila);
//        fila.enqueue("Maria");
//        System.out.println(fila);
//        fila.enqueue("José");
//        System.out.println(fila);
//        fila.enqueue("Ana");
//        System.out.println(fila);
//        fila.enqueue("Pedro");
//        System.out.println(fila);
//        fila.enqueue("Marta");
//        System.out.println(fila);
//        fila.dequeue();
//        System.out.println(fila);
//        fila.dequeue();
//        System.out.println(fila);
//        fila.dequeue();
//        System.out.println(fila);
//        fila.enqueue("Felipe");
//        System.out.println(fila);
//
//        System.out.println("Peak: " + fila.peak());
//        System.out.println("Size: " + fila.size());
//        fila.clear();
//        System.out.println(fila);

// -----------------------------------------------Fila De Prioridade---------------------------------------------------
//        FilaPrioridadeLNO fila = new FilaPrioridadeLNO();
        FilaPrioridadeLO fila = new FilaPrioridadeLO();

        System.out.println("fila está vazia?: " + fila.empty());
        fila.enqueue("João", 2);
        System.out.println(fila);
        fila.enqueue("Maria", 2);
        System.out.println(fila);
        fila.enqueue("José", 2);
        System.out.println(fila);
        fila.enqueue("Ana", 1);
        System.out.println(fila);
        fila.enqueue("Pedro", 0);
        System.out.println(fila);
        fila.enqueue("Marta", 1);
        System.out.println(fila);
        fila.dequeue();
        System.out.println(fila);
        fila.dequeue();
        System.out.println(fila);
        fila.dequeue();
        System.out.println(fila);
        fila.enqueue("Felipe", 0);
        System.out.println(fila);

        System.out.println("Peak: " + fila.peak());
        System.out.println("Size: " + fila.size());
        fila.clear();
        System.out.println(fila);
    }
}
