package com.logistic.model;

import lombok.Getter;

@Getter
/**
 * Enumeração das categorias de produto suportadas pelo sistema.
 */
public enum TipoDoProduto {
    PERECIVEL(1),
    VOLUMOSO(2),
    PERIGOSO(3);

    private final int categoriaNum;

    TipoDoProduto(int categoriaNum){
        this.categoriaNum = categoriaNum;
    }
}
