package com.aula6;

public class Aula6 {

    public static void main(String[] args) {
       // Double soma = Calculadora.somar(new Dupla<Double>(2.0, 5.0));
       // System.out.println(soma);

        Carrinho c = new Carrinho();
        Produto p1 = new Produto("Arroz", TipoProduto.ALIMENTOS, 10.0);
        Produto p2 = new Produto("Lapis", TipoProduto.BUGIGANGAS, 2.0);
        Produto p3 = new Produto("Pen-drive", TipoProduto.ELETRONICOS, 35.0);
        //HashMap<String, String> registro = new HashMap<>();
        //registro.put("nome", "LAPIS");
        //registro.put("tipo", "BUGIGANGA");
        //registro.put("valor", "10");
       // try {
       //     Produto p10 = new Produto(registro);
       // } catch (Exception ex) {
       //   System.out.println("Produto invalido");
       // } 

        c.removerProduto();
        c.mostrarTodos();
    }
}
