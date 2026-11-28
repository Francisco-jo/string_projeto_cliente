package com.lojas.cliente.model;

public enum NivelCliente {
    BRONZE("Bronze"),
    PRATA("Prata"),
    OURO("Ouro"),
    PLATINA("Platina"),
    DIAMANTE("Diamante"); //não tem no enuciado, mas decidi colocar.

    private String descricao;

    NivelCliente(String descricao){
        this.descricao=descricao;
    }
    public String getDescricao(){
        return descricao;
    }
}
// essa classe cria um controle de opções (enum = enumeração), neste caso seviar para qualificar o nível do cliente.