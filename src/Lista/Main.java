package Lista;

public class Main {
    public static void main(String[] args) {
        /* ListaLinear.Lista Estática */
        
        /*
        ListaLinear.ListaEstatica listaEstatica = new ListaLinear.ListaEstatica();

        listaEstatica.add(10);
        listaEstatica.add(20);
        listaEstatica.add(30);
        System.out.println("Estatica inicial: " + listaEstatica);

        listaEstatica.add(1, 15);
        System.out.println("Inseriu 15 na posicao 1: " + listaEstatica);
        
        System.out.println("Tamanho: " + listaEstatica.size());
        
        System.out.println("Contem 20: " + listaEstatica.contains(20));
        
        System.out.println("Posicao do 30: " + listaEstatica.indexOf(30));
        
        System.out.println("Valor da posicao 2: " + listaEstatica.get(2));

        listaEstatica.remove(Integer.valueOf(15));
        System.out.println("Removeu o valor 15: " + listaEstatica);

        listaEstatica.remove(0);
        System.out.println("Removeu a posicao 0: " + listaEstatica);

        listaEstatica.clear();
        System.out.println("ListaLinear.Lista limpa: " + listaEstatica);

        for (int i = 0; i < 11; i++) {
            listaEstatica.add(i);
        }
        
        System.out.println("ListaLinear.Lista apos redimensionar: " + listaEstatica);
        */

        /* ------------------------------------------------ */
        /* ListaLinear.Lista Dinâmica */
        /*
        ListaLinear.ListaDinamica lista = new ListaLinear.ListaDinamica();

        lista.add(3);
        lista.add(7);
        lista.add(5);
        lista.add(1);
        System.out.println("ListaLinear.Lista inicial: " + lista);

        lista.add(0, 10);  
        lista.add(3, 8);
        lista.add(lista.size(), 20);
        System.out.println("ListaLinear.Lista apos insercoes: " + lista);
        System.out.println("Tamanho: " + lista.size());
        System.out.println("Posição do 8: " + lista.indexOf(8));

        lista.clear();
        System.out.println("Apos clear: " + lista);
        System.out.println("Tamanho apos clear: " + lista.size());

        lista.add(42);
        lista.add(9);
        lista.add(6);
        System.out.println("ListaLinear.Lista reutilizada: " + lista);

        System.out.println("A lista contem 42?: " + lista.contains(42));

        System.out.println("Get do elemento na posição 0: " + lista.get(0));

        lista.remove(0);
        System.out.println("Após remoção na posição 0: " + lista);

        lista.remove(Integer.valueOf(6));
        System.out.println("Após remoção do dado 6: " + lista);


        /* ------------------------------------------------ */
        /* ListaLinear.Lista Ordenada */
        ListaOrdenada lista = new ListaOrdenada();
        lista.add(3);
        System.out.println(lista);
        lista.add(7);
        System.out.println(lista);
        lista.add(5);
        System.out.println(lista);
        lista.add(1);
        System.out.println(lista);

        System.out.println("Tamanho: " + lista.size());
        System.out.println("Contem 5: " + lista.contains(5));
        System.out.println("Posicao do 7: " + lista.indexOf(7));
        System.out.println("Valor da posicao 2: " + lista.get(2));

        lista.remove(Integer.valueOf(5));
        System.out.println("Removeu o valor 5: " + lista);
        lista.remove(0);
        System.out.println("Removeu a posicao 0: " + lista);

        lista.clear();
        System.out.println("Lista limpa: " + lista);
    }
}
