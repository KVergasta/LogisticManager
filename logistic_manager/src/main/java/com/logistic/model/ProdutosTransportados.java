package com.logistic.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
/**
 * Classe abstrata base para produtos que serão transportados.
 * Define campos comuns como peso, nome, categoria e id, além do método
 * abstrato `calcularFrete` que cada subclasse deve implementar.
 */
public abstract class ProdutosTransportados {
    
    private double peso;
    private String nome;
    private double Frete;
    private TipoDoProduto categoria;
    private int id;
    /** Calcula o valor do frete para este produto. */
    public abstract double calcularFrete();

}
