package com.estrutura.lista;


public class Main {
    public static void main(String[] args) {
        System.out.println("=== TESTES LISTA DUPLAMENTE ENCADEADA CIRCULAR ===\n");
        
        
        ListaDuplamenteCircular listaDupla = new ListaDuplamenteCircular();
        
        System.out.println("1. Inserções básicas:");
        listaDupla.inserirInicio("B");
        listaDupla.inserirInicio("A");
        listaDupla.inserirFim("C");
        listaDupla.inserirFim("D");
        listaDupla.imprimir();
        listaDupla.imprimirReverso();
        
        System.out.println("\n2. Busca e remoção:");
        System.out.println("Buscar 'B': " + listaDupla.buscar("B"));
        System.out.println("Buscar 'X': " + listaDupla.buscar("X"));
        listaDupla.remover("B");
        listaDupla.imprimir();
        
        System.out.println("\n3. Concatenação:");
        ListaDuplamenteCircular lista2 = new ListaDuplamenteCircular();
        lista2.inserirFim("X");
        lista2.inserirFim("Y");
        listaDupla.concatenar(lista2);
        listaDupla.imprimir();
        
        System.out.println("\n4. Separação:");
        ListaDuplamenteCircular[] separadas = listaDupla.separar(2);
        System.out.println("Primeira parte:");
        separadas[0].imprimir();
        System.out.println("Segunda parte:");
        separadas[1].imprimir();
        
        System.out.println("\n5. Intercalação ordenada:");
        ListaDuplamenteCircular listaOrd1 = new ListaDuplamenteCircular();
        ListaDuplamenteCircular listaOrd2 = new ListaDuplamenteCircular();
        listaOrd1.inserirFim("A"); listaOrd1.inserirFim("C"); listaOrd1.inserirFim("E");
        listaOrd2.inserirFim("B"); listaOrd2.inserirFim("D"); listaOrd2.inserirFim("F");
        
        ListaDuplamenteCircular intercalada = ListaDuplamenteCircular.intercalarOrdenado(listaOrd1, listaOrd2);
        intercalada.imprimir();
        
        System.out.println("\n6. Cópia:");
        ListaDuplamenteCircular copia = listaDupla.copiar();
        System.out.print("Original: "); listaDupla.imprimir();
        System.out.print("Cópia: "); copia.imprimir();
        
        // Teste Lista Simples Circular
        System.out.println("\n\n=== TESTES LISTA SIMPLES CIRCULAR ===");
        ListaSimplesCircular listaSimples = new ListaSimplesCircular();
        listaSimples.inserirInicio("3");
        listaSimples.inserirInicio("2");
        listaSimples.inserirInicio("1");
        listaSimples.imprimir();
        
        System.out.println("\nNúmero de elementos: " + listaSimples.contarElementos());
        
        ListaSimplesCircular copiaSimples = listaSimples.copiar();
        System.out.print("Cópia: "); copiaSimples.imprimir();
        
        System.out.println("\n=== TODOS OS TESTES CONCLUÍDOS ===");
    }
}