/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.aula6;
import java.util.HashMap;

public class Produto {
    private String nome;
    private TipoProduto tipo;
    private double valor;

    // throws exception significa que aqui não sera resolvida a exception
    public Produto(HashMap<String, String> registro) throws Exception{
        nome = registro.get("nome");
        tipo = TipoProduto.transformar(registro.get("tipo"));
       // valor = Double.valueOF(registro.get("valor"));
    }

    public Produto(String nome, TipoProduto tipo, double valor) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public TipoProduto getTipo() {
        return tipo;
    }

    public double getValor() {
        return valor;
    } 

    public void mostrar(){
        System.out.println("Produto: " + nome);
        System.out.println("Tipo: " + tipo);
        System.out.println("Valor: R$ " + valor);
    }
}
