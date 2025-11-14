package com.estrutura.lista;

public class No {
    public String dado;
    public No anterior;
    public No proximo;
    
    public No(String dado) {
        this.dado = dado;
        this.anterior = null;
        this.proximo = null;
    }
    
    @Override
    public String toString() {
        return dado;
    }
}