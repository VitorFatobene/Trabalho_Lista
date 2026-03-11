import jdk.jfr.Percentage;

import java.util.Scanner;

public class ListaDinamica  implements ListaOperacoes{
    No inicio;

    public ListaDinamica() {
        this.inicio = new No(null);
        System.out.println("Lista dinâmica criada com sucesso!");
    }

    public void adicionarElemento(String elemento) {
        if(inicioEstaVazio()) {
            this.inicio.setConteudo(elemento);
        } else {
            No aux = this.inicio;
            No novoNo = new No(elemento);
            while(aux.getProx() != null) {
                aux = aux.getProx();
            }
            aux.setProx(novoNo);
        }
    }

    public void exibir() {
        if(inicioEstaVazio()) {
            System.out.println("Não existem elementos na lista dinâmica.");
        } else {
            No aux = this.inicio;
//            while(aux != null && aux.getConteudo() != null) {
//                System.out.println(aux.getConteudo());
//                aux = aux.getProx();
//            }

            while(aux != null) {
                System.out.println(aux.getConteudo());
                aux = aux.getProx();
            }
            //System.out.println(aux.getConteudo());
        }
    }

    private boolean inicioEstaVazio() {
        if(this.inicio.getConteudo() == null) {
            return true;
        } else {
            return false;
        }
    }

    public void removerElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem removidos.");
        } else {
            if(procurarElemento(elemento)) {
                //remover primeiro elemento isolado
                if(this.inicio.getProx() == null) {
                    System.out.println("Elemento + " + elemento + " removido!");
                    this.inicio.setConteudo(null);
                }
                //remover qualquer nó conectado
                else if(this.inicio.getProx() != null) {
                    No aux = this.inicio;
                    while(aux != null) {
                        if (this.inicio.getConteudo().equals(elemento)) {
                            System.out.println("Elemento " + elemento + " removido!");
                            this.inicio = this.inicio.getProx();
                            return;
                        } else if(aux.getProx().getConteudo().equals(elemento)) {
                            System.out.println("Elemento " + elemento + " removido!");
                            aux.setProx(aux.getProx().getProx());
                            return;
                        }
                        aux = aux.getProx();
                    }
                }
            }
        }
    }

    public boolean procurarElemento(String elemento) {
        if(inicioEstaVazio()) {
            System.out.println("Não há elementos a serem procurados.");
        } else {
            No aux = this.inicio;
            while(aux != null) {
                if(aux.getConteudo().equals(elemento)) {
                    System.out.println("Elemento " + elemento + " encontrado!");
                    return true;
                }
                aux = aux.getProx();
            }
            System.out.println("Elemento " + elemento + " não existe na lista.");
        }
        return false;
    }

    @Override
    public int removerTodas(String elemento) {

        int cont = 0;
        while (inicio != null && inicio.getConteudo().equals(elemento)) {
            inicio = inicio.getProx();
            cont++;
        }
        No aux = inicio;
        while (aux != null && aux.getProx() != null) {
            if (aux.getProx().getConteudo().equals(elemento)) {
                aux.setProx(aux.getProx().getProx());
                cont++;
            } else {
                aux = aux.getProx();
            }
        }
        return cont;
    }

    @Override
    public int contar(){
        No aux = inicio;
        int contador = 0;
        while(aux != null){
            contador++;
            aux = aux.getProx();
        }
        System.out.println("A lista possui " + contador + " elementos");
        return contador;
    }

    public int adicionarVarios(String [] elementos){
        int contador = 0;
        for(int i = 0; i < elementos.length; i++){
            adicionarElemento(elementos[i]);
            contador++;
        }
        System.out.println("Foram adicionados " + contador + " elementos");
        return contador;
    }

    public String[] criarVetor() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o tamanho do vetor: ");
        int tamanho = sc.nextInt();
        sc.nextLine();
        String[] elementos = new String[tamanho];
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Digite o elemento a ser inserido: ");
            elementos[i] = sc.nextLine();
        }
        return elementos;
    }

    @Override
    public String obter(int indice){
        No aux = inicio;
        int novoIndice = 0;

        if(inicioEstaVazio()){
            System.out.println("A lista está vazia");
        } else if (indice < 0){
            System.out.println("Indice invalido, coloque um indice positivo");
        } else {
            while(aux != null){
                if(indice == novoIndice){
                    System.out.println("elemento encontrado");
                    return aux.getConteudo();
                } else {
                    aux = aux.getProx();
                    novoIndice++;
                }
            }
        }
        return "Elemento não encontrado";
    }

    @Override
    public boolean inserir(int indice, String elemento) {
        if (indice < 0) {
            System.out.println("Erro, insira um indice maior que zero");
            return false;
        }
        No noNovo = new No(elemento);
        if (indice == 0) {
            noNovo.setProx(inicio);
            inicio = noNovo;
            return true;
        }
        No aux = inicio;
        int novoIndice = 0;
        while (aux != null) {
            if (novoIndice == indice - 1) {
                noNovo.setProx(aux.getProx());
                aux.setProx(noNovo);
                return true;
            }
            aux = aux.getProx();
            novoIndice++;
        }
        return false;
    }

    @Override
    public String removerPorIndice(int indice){
        if (indice < 0 || inicioEstaVazio()) {
            return null;
        }
        No aux = inicio;
        String elementoRemovido;
        int novoIndice = 0;
        if(novoIndice == indice){
            elementoRemovido = inicio.getConteudo();
            inicio = inicio.getProx();
            return elementoRemovido + " foi removido";
        }
        while(aux != null){
            if(aux.getProx() == null){
                return null;
            }
            if(novoIndice + 1 == indice){
                elementoRemovido = aux.getProx().getConteudo();
                aux.setProx(aux.getProx().getProx());
                return elementoRemovido + " foi removido";
            } else {
                aux = aux.getProx();
                novoIndice++;
            }
        }
        return "elemento removido com sucesso";
    }

    @Override
    public void limpar(){//perguntar pro professor
        inicio.setConteudo(null);
        if(inicioEstaVazio()){
            System.out.println("Não há elementos");
        }
    }

    @Override
    public int ultimoIndiceDe(String elemento){
        No aux = inicio;
        if(inicioEstaVazio()){
            return -1;
        }
        int aparicao = 0;
        int indice = 0;
        while (aux != null){
            if(aux.getConteudo().equals(elemento)){
                aparicao = indice;
            }
            aux = aux.getProx();
            indice++;
        }
        return aparicao;
    }

    @Override
    public int contarOcorrencias(String elemento){
        No aux = inicio;
        int ocorrencias = 0;
        if(inicioEstaVazio()){
            return -1;
        } else{
            while(aux != null){
                if(aux.getConteudo().equals(elemento)){
                    ocorrencias++;
                }
                aux = aux.getProx();
            }
        }
        return ocorrencias;
    }

    @Override
    public int substituir(String antigo, String novo){
        int cont = 0;
        No aux = inicio;
        if(inicioEstaVazio()){
            return -1;
        } else {
            while(aux != null){
                if(aux.getConteudo().equals(antigo)){
                    aux.setConteudo(novo);
                    cont++;
                }
                aux = aux.getProx();
            }
        }
        return cont;
    }
}
