package Hash;

public class Main {
    public static void main(String[] args) {
         // Tabela Hash Fechada com Lista Linear

        HashFechado fechada = new HashFechado(8);

        fechada.add(5);
        fechada.add(70);
        fechada.add(28);
        fechada.add(40);
        fechada.add(21);
        fechada.add(45);
        fechada.add(67);
        fechada.add(11);
        System.out.println(fechada);

        System.out.println("Contém 21?: " + fechada.contains(21));
        fechada.remove(21);
        System.out.println(fechada);
        System.out.println("Contém 21 após remoção?: " + fechada.contains(21));
        System.out.println("Colisões 5 e 45 preservadas?: "
                + (fechada.contains(5) && fechada.contains(45)));
        fechada.remove(13);
        System.out.println("Colisões preservadas após remover elemento ausente?: "
                + (fechada.contains(5) && fechada.contains(45)));

        HashFechado tabelaPadrao = new HashFechado();
        tabelaPadrao.add(-1);
        System.out.println("Construtor padrão e chave negativa: "
                + tabelaPadrao.contains(-1));

        // ---------------------------------------------------------------
        // Tabela Hash Aberta (Implementar metodo de tentativa quadrática)

        HashAberto tab = new HashAberto(8);

        tab.add(16);
        System.out.println(tab);
        System.out.println("Contém 16?: " + tab.contains(16));
        tab.add(23);
        System.out.println(tab);
        tab.add(41);
        System.out.println(tab);
        tab.add(25);
        System.out.println(tab);
        tab.add(39);
        System.out.println(tab);

        tab.remove(16);
        System.out.println(tab);
        System.out.println("Contém 16 após remoção?: " + tab.contains(16));
    }
}
