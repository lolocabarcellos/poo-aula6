package com.aula6;

import java.util.ArrayList;

public class Carrinho {
    private ArrayList<Produto> carrinho;

    public Carrinho(){
        carrinho = new ArrayList<>();
    }

    public void inserirProduto(Produto p){
        if (p == null){
            System.out.println("Produto inválido!");
            return;
        }

        carrinho.add(p);
    }

    public Produto removerProduto(){
        if (carrinho.isEmpty()){
            System.out.println("Tá vazio!");
        }
        Produto produto = carrinho.getLast();
        carrinho.removeLast();
        return produto;
    }

    public Produto mostrarTodos(){
        //for each ou Enhanced for: Essa estrura de loop percorre os elementos e 
        //não os indices
        for(Produto produto : carrinho){
            produto.mostrar();
        }
       // return;
    }

    public double calcularPreco(){
        double total = 0;

        for(Produto produto : carrinho){
          total += produto.getValor();
        }
        return total;
    }
}
