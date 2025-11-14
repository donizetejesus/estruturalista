package com.estrutura.lista;


public class ListaSimplesCircular {
    private No cabeca; 
    private int tamanho;
    
    public ListaSimplesCircular() {
        cabeca = null;
        tamanho = 0;
    }
    
    public int contarElementos() {
        return tamanho;
    }
    
    public void inserirInicio(String dado) {
        No novo = new No(dado);
        
        if (cabeca == null) {
            cabeca = novo;
            cabeca.proximo = cabeca;
        } else {
            novo.proximo = cabeca;
            
            No ultimo = cabeca;
            while (ultimo.proximo != cabeca) {
                ultimo = ultimo.proximo;
            }
            ultimo.proximo = novo;
            cabeca = novo;
        }
        tamanho++;
    }
    
    public void concatenar(ListaSimplesCircular outra) {
        if (outra.cabeca == null) return;
        if (this.cabeca == null) {
            this.cabeca = outra.cabeca;
            this.tamanho = outra.tamanho;
            return;
        }
        
        No ultimoThis = this.cabeca;
        while (ultimoThis.proximo != this.cabeca) {
            ultimoThis = ultimoThis.proximo;
        }
        
        No ultimoOutra = outra.cabeca;
        while (ultimoOutra.proximo != outra.cabeca) {
            ultimoOutra = ultimoOutra.proximo;
        }
        
        ultimoThis.proximo = outra.cabeca;
        ultimoOutra.proximo = this.cabeca;
        
        this.tamanho += outra.tamanho;
        
        outra.cabeca = null;
        outra.tamanho = 0;
    }
    
    public static ListaSimplesCircular intercalarOrdenado(
            ListaSimplesCircular lista1, ListaSimplesCircular lista2) {
        ListaSimplesCircular resultado = new ListaSimplesCircular();
        
        if (lista1.cabeca == null && lista2.cabeca == null) {
            return resultado;
        }
        
        String[] array1 = lista1.paraArray();
        String[] array2 = lista2.paraArray();
        
        int i = 0, j = 0;
        while (i < array1.length && j < array2.length) {
            if (array1[i].compareTo(array2[j]) <= 0) {
                resultado.inserirFim(array1[i++]);
            } else {
                resultado.inserirFim(array2[j++]);
            }
        }
        
        while (i < array1.length) {
            resultado.inserirFim(array1[i++]);
        }
        
        while (j < array2.length) {
            resultado.inserirFim(array2[j++]);
        }
        
        return resultado;
    }
    
    public ListaSimplesCircular copiar() {
        ListaSimplesCircular copia = new ListaSimplesCircular();
        if (cabeca == null) return copia;
        
        No atual = cabeca;
        do {
            copia.inserirFim(atual.dado);
            atual = atual.proximo;
        } while (atual != cabeca);
        
        return copia;
    }
    
    public void inserirFim(String dado) {
        No novo = new No(dado);
        
        if (cabeca == null) {
            cabeca = novo;
            cabeca.proximo = cabeca;
        } else {
            No ultimo = cabeca;
            while (ultimo.proximo != cabeca) {
                ultimo = ultimo.proximo;
            }
            ultimo.proximo = novo;
            novo.proximo = cabeca;
        }
        tamanho++;
    }
    
    private String[] paraArray() {
        String[] array = new String[tamanho];
        if (cabeca == null) return array;
        
        No atual = cabeca;
        for (int i = 0; i < tamanho; i++) {
            array[i] = atual.dado;
            atual = atual.proximo;
        }
        return array;
    }
    
    public void imprimir() {
        if (cabeca == null) {
            System.out.println("Lista simples vazia");
            return;
        }
        
        No atual = cabeca;
        System.out.print("Lista Simples Circular: ");
        do {
            System.out.print(atual.dado);
            if (atual.proximo != cabeca) System.out.print(" → ");
            atual = atual.proximo;
        } while (atual != cabeca);
        System.out.println(" [Tamanho: " + tamanho + "]");
    }
}