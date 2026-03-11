public class MainListaDinamica {
    public static void main(String[] args) {
        ListaDinamica listaDinamica = new ListaDinamica();
        listaDinamica.adicionarElemento("Ana");
        listaDinamica.adicionarElemento("Carlos");
        listaDinamica.adicionarElemento("Ana");
        listaDinamica.adicionarElemento("Pedro");
        listaDinamica.exibir();
        System.out.println("LISTA APOS A UTILIZAÇÃO DO METODO");
        String [] elementos = {"teste2", "vasco"};
        listaDinamica.limpar();
        listaDinamica.exibir();

    }
}
