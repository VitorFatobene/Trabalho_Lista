
import java.util.Scanner;

public class ListaSimples implements ListaOperacoes{
    String [] lista;
    public ListaSimples(int tamanho) {
        this.lista = new String[tamanho];
        System.out.println("Lista criada com sucesso! Existem " + tamanho + " posições disponíveis.");
    }

    public void adicionarElemento(String elemento) {
        if(!this.estaCheia()) {
            this.lista[encontrarPosicao()] = elemento;
            System.out.println("Elemento " + elemento + " adicionado com sucesso!");
        }
    }

    public boolean estaCheia() {
        for (int i = 0; i < this.lista.length; i++) {
            if(this.lista[i] == null) {
                return false;
            }
        }
        System.out.println("Não há espaço disponível na lista.");
        return true;
    }

    public boolean estaVazia() {
        for (int i = 0; i < this.lista.length; i++) {
            if(this.lista[i] != null) {
                return false;
            }
        }
        return true;
    }

    private int encontrarPosicao() {
        int i;
        for (i = 0; i < this.lista.length; i++) {
            if(this.lista[i] == null) {
               break;
            }
        }
        return i;
    }

    public void exibirElementos() {
        for (int i = 0; i < this.lista.length; i++) {
            System.out.println("Lista[" + i + "] = " + this.lista[i]);
        }
    }

    public void removerElemento(String elemento) {
        boolean removido = false;
        if(!estaVazia()) {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                    this.lista[i] = null;
                    removido = true;
                }
            }
        }
        if(removido) {
            System.out.println("O elemento " + elemento + " foi removido com sucesso!");
        } else {
            System.out.println("O elemento " + elemento + " não existe na lista.");
        }
    }

    public void buscarElemento(String elemento) {
        boolean encontrado = false;
        if(!estaVazia()) {
            for (int i = 0; i < this.lista.length; i++) {
                if(this.lista[i] != null && this.lista[i].equals(elemento)) {
                    encontrado = true;
                }
            }
        }
        if(encontrado) {
            System.out.println("O elemento " + elemento + " existe na lista!");
        } else {
            System.out.println("O elemento " + elemento + " não existe na lista.");
        }
    }

    @Override
    public int removerTodas(String elemento) {
        int quantidadeRemovida = 0;
        for (int i = 0; i < lista.length; i++) {
            if (elemento.equals(lista[i])) {
                quantidadeRemovida++;
            }
        }
        if (quantidadeRemovida == 0) {
            System.out.println("Não há elementos a serem removidos");
        }
        String[] novaLista = new String[lista.length - quantidadeRemovida];

        int index = 0;

        for (int i = 0; i < lista.length; i++) {
            if (!elemento.equals(lista[i])) {
                novaLista[index++] = lista[i];
            }
        }
        lista = novaLista;
        System.out.println("Quantidade de elementos removidos: " + quantidadeRemovida);
        return quantidadeRemovida;
    }

    @Override
    public int contar(){
        int contador = 0;
        for(int i = 0; i < lista.length; i++){
            if(lista[i] != null){
                contador++;
            } else {
                break;
            }
        }
        System.out.println("A lista possui " + contador + " elementos");
        return contador;
    }

    @Override
    public int adicionarVarios(String[] elementos){
        int cont = 0;
        int j = 0;
        if(estaCheia()){
            System.out.println("A lista está cheia, não é possivel adicionar!!");
        }
        for(int i = 0; i < lista.length && j < elementos.length; i++){
            if(lista[i] == null){
                lista[i] = elementos[j];
                j++;
                cont++;
            }
        }
        System.out.println("Foram adicionados " + cont + " elementos");
        return cont;
    }


    public String[] criarVetor(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = sc.nextInt();
        sc.nextLine();
        String[] elementos = new String[tamanho];
        for(int i = 0; i < tamanho; i++){
            System.out.print("Digite o elemento a ser inserido: ");
            elementos[i] = sc.nextLine();
        }
        return elementos;
    }

    public String obter(int indice){
        for(int i = 0; i < lista.length; i++){
            if(i == indice){
                return lista[i];
            }
        }
        System.out.println("Elemento não encontrado");
        return null;
    }

    @Override
    public boolean inserir(int indice, String elemento){
        int tamanho = 0;
        for(int i = 0; i < lista.length; i++){
            if(lista[i] != null){
                tamanho++;
            } else {
                break;
            }
        }
        if(indice < 0 || indice > tamanho || tamanho == lista.length){
            return false;
        }
        for(int i = tamanho; i > indice; i--){
            lista[i] = lista[i-1];
        }
        lista[indice] = elemento;
        return true;
    }

    @Override
    public String removerPorIndice(int indice) {
        int tamanho = 0;
        for(int i = 0; i < lista.length; i++){
            if(lista[i] != null){
                tamanho++;
            }else{
                break;
            }
        }
        if(indice < 0 || indice >= tamanho){
            return null;
        }
        String elementoRemovido = lista[indice];
        for(int i = indice; i < tamanho - 1; i++){
            lista[i] = lista[i + 1];
        }
        lista[tamanho - 1] = null;
        return elementoRemovido;
    }

    @Override
    public void limpar(){
        for(int i = 0; i < lista.length; i++){
            lista[i] = null;
        }
    }

    @Override
    public int ultimoIndiceDe(String elemento){
        int aparicao = 0;
        for(int i = 0; i < lista.length; i++){
            if(estaVazia()){
                return -1;
            } else {
                if(lista[i].equals(elemento)) {
                    aparicao = i;
                }
            }
        }
        return aparicao;
    }

    @Override
    public int contarOcorrencias(String elemento){
        int ocorrencias = 0;
        for (int i = 0; i < lista.length; i++) {
            if(estaVazia()){
                return -1;
            } else if(lista[i].equals(elemento)){
                ocorrencias++;
            }
        }
        return ocorrencias;
    }

    @Override
    public int substituir(String antigo, String novo){
        int cont = 0;
        if(estaVazia()){
            return -1;
        }
        for (int i = 0; i < lista.length; i++) {
            if(lista[i].equals(antigo)){
                lista[i] = novo;
                cont++;
            }
        }
        return cont;
    }
}
