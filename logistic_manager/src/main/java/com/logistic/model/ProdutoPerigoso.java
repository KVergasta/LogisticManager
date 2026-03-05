package com.logistic.model;

import java.util.InputMismatchException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@RequiredArgsConstructor
/**
 * Produto perigoso que possui uma classe de risco. O frete é aumentado
 * proporcionalmente à classe de risco informada.
 */
public class ProdutoPerigoso extends ProdutosTransportados{
    private TipoDoProduto categoria = TipoDoProduto.PERIGOSO;
    private Integer classeDeRisco;


    @Override
    public double calcularFrete(){
        setFrete((getPeso() * 1.50) * (1 + getClasseDeRisco() * 0.20));
        return Math.round(getFrete());
    }

    /**
     * Valida a classe de risco (deve ser entre 1 e 5) e trata entradas inválidas.
     */
    public void validacaoClasseDeRisco(){
        try{
            if (getClasseDeRisco() >= 6 || getClasseDeRisco() <= 0) {
                System.out.println("Digite número de 1 a 5");
                setClasseDeRisco(null);
            } else {
                calcularFrete();
            }
        } catch(InputMismatchException e){
            System.out.println("Somente número inteiros");
        }
    }


    @Override
    public String toString(){
        return "\nId: "+ getId() + "\nCategoria: " + getCategoria() +"\nClasse de risco: " + getClasseDeRisco() +  "\nNome: " + getNome() + "\nPeso: " + getPeso() +  "\nFrete: " + getFrete();
    }
}
