public class Main{
    public static void main(String[] args) {
        ListaSimples listaSimples = new ListaSimples(5);
        listaSimples.adicionarElemento("ana");
        listaSimples.adicionarElemento("pedro");
        listaSimples.adicionarElemento("ana");
        listaSimples.adicionarElemento("vitor");
        listaSimples.adicionarElemento("ana");
        listaSimples.exibirElementos();
        System.out.println("LISTA APOS A UTILIZAÇÃO DO METODO");
        String [] elementos = {"teste2", "vasco"};
        System.out.println(listaSimples.substituir("ana", "vasco"));
        listaSimples.exibirElementos();
    }
}
