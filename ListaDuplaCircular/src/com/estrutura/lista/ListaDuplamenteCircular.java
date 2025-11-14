package com.estrutura.lista;

public class ListaDuplamenteCircular {
    private No cabeca;
    private int tamanho;
    
    public ListaDuplamenteCircular() {
        cabeca = new No(null);
        cabeca.anterior = cabeca;
        cabeca.proximo = cabeca;
        tamanho = 0;
    }
    
    public boolean estaVazia() {
        return cabeca.proximo == cabeca;
    }
    
    public int tamanho() {
        return tamanho;
    }
    
    public void inserirInicio(String dado) {
        No novo = new No(dado);
        novo.proximo = cabeca.proximo;
        novo.anterior = cabeca;
        cabeca.proximo.anterior = novo;
        cabeca.proximo = novo;
        tamanho++;
    }
    
    public void inserirFim(String dado) {
        No novo = new No(dado);
        novo.anterior = cabeca.anterior;
        novo.proximo = cabeca;
        cabeca.anterior.proximo = novo;
        cabeca.anterior = novo;
        tamanho++;
    }
    
    public boolean buscar(String dado) {
        No atual = cabeca.proximo;
        while (atual != cabeca) {
            if (atual.dado.equals(dado)) {
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }

    public boolean remover(String dado) {
        No atual = cabeca.proximo;
        while (atual != cabeca) {
            if (atual.dado.equals(dado)) {
                atual.anterior.proximo = atual.proximo;
                atual.proximo.anterior = atual.anterior;
                tamanho--;
                return true;
            }
            atual = atual.proximo;
        }
        return false;
    }
    
    public void concatenar(ListaDuplamenteCircular outra) {
        if (outra.estaVazia()) return;
        
        if (this.estaVazia()) {
            this.cabeca.proximo = outra.cabeca.proximo;
            this.cabeca.anterior = outra.cabeca.anterior;
        } else {
            No ultimoThis = this.cabeca.anterior;
            No primeiroOutra = outra.cabeca.proximo;
            No ultimoOutra = outra.cabeca.anterior;
            
            ultimoThis.proximo = primeiroOutra;
            primeiroOutra.anterior = ultimoThis;
            
            ultimoOutra.proximo = this.cabeca;
            this.cabeca.anterior = ultimoOutra;
        }
        
        this.tamanho += outra.tamanho;
        
        outra.cabeca.proximo = outra.cabeca;
        outra.cabeca.anterior = outra.cabeca;
        outra.tamanho = 0;
    }
    
    public ListaDuplamenteCircular[] separar(int posicao) {
        ListaDuplamenteCircular[] resultado = new ListaDuplamenteCircular[2];
        resultado[0] = new ListaDuplamenteCircular();
        resultado[1] = new ListaDuplamenteCircular();
        
        if (posicao < 0 || posicao >= tamanho) {
            resultado[0] = this.copiar();
            return resultado;
        }
        
        No atual = cabeca.proximo;
        for (int i = 0; i < posicao; i++) {
            resultado[0].inserirFim(atual.dado);
            atual = atual.proximo;
        }
        
        while (atual != cabeca) {
            resultado[1].inserirFim(atual.dado);
            atual = atual.proximo;
        }
        
        return resultado;
    }
    
    public static ListaDuplamenteCircular intercalarOrdenado(
            ListaDuplamenteCircular lista1, ListaDuplamenteCircular lista2) {
        ListaDuplamenteCircular resultado = new ListaDuplamenteCircular();
        
        No no1 = lista1.cabeca.proximo;
        No no2 = lista2.cabeca.proximo;
        
        while (no1 != lista1.cabeca && no2 != lista2.cabeca) {
            if (no1.dado.compareTo(no2.dado) <= 0) {
                resultado.inserirFim(no1.dado);
                no1 = no1.proximo;
            } else {
                resultado.inserirFim(no2.dado);
                no2 = no2.proximo;
            }
        }
        
        while (no1 != lista1.cabeca) {
            resultado.inserirFim(no1.dado);
            no1 = no1.proximo;
        }
        
        while (no2 != lista2.cabeca) {
            resultado.inserirFim(no2.dado);
            no2 = no2.proximo;
        }
        
        return resultado;
    }
    
    public ListaDuplamenteCircular copiar() {
        ListaDuplamenteCircular copia = new ListaDuplamenteCircular();
        No atual = cabeca.proximo;
        while (atual != cabeca) {
            copia.inserirFim(atual.dado);
            atual = atual.proximo;
        }
        return copia;
    }
    
    public void imprimir() {
        if (estaVazia()) {
            System.out.println("Lista vazia");
            return;
        }
        
        No atual = cabeca.proximo;
        System.out.print("Lista: ");
        while (atual != cabeca) {
            System.out.print(atual.dado);
            if (atual.proximo != cabeca) System.out.print(" ⇄ ");
            atual = atual.proximo;
        }
        System.out.println(" [Tamanho: " + tamanho + "]");
    }
    
 
    public void imprimirReverso() {
        if (estaVazia()) {
            System.out.println("Lista vazia");
            return;
        }
        
        No atual = cabeca.anterior;
        System.out.print("Reverso: ");
        while (atual != cabeca) {
            System.out.print(atual.dado);
            if (atual.anterior != cabeca) System.out.print(" ⇄ ");
            atual = atual.anterior;
        }
        System.out.println(" [Tamanho: " + tamanho + "]");
    }
}