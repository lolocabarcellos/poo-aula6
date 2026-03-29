package com.aula6;

public enum TipoProduto {
    ALIMENTOS, BUGIGANGAS, ELETRONICOS;

    public static TipoProduto transformar(String tipo) throws Exception{
        if (tipo.equals("ALIMENTO")){
            return ALIMENTOS;
        }

        if (tipo.equals("ELETRONICOS")){
            return ELETRONICOS;
        }

        if (tipo.equals("BUGIGANGAS")){
            return BUGIGANGAS;
        }

        throw new Exception("Conversao invalida");
    }
}
