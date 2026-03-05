package com.logistic.model;


import java.util.InputMismatchException;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProdutoVolumoso extends ProdutosTransportados{
    /** Produto do tipo volumoso. Calcula volume e peso cubado. */
    private TipoDoProduto categoria = TipoDoProduto.VOLUMOSO;
    private double largura;
    private double altura;
    private double comprimento;
    private double pesoCubado;
    private double volume;
    private double pesoTaxavel;

    @Override
    public double calcularFrete(){
        /** Calcula frete com base no peso taxável. */
        setFrete(getPesoTaxavel()*1.50);
        return Math.round(getFrete());
    }

    public double medirVolume(){
        /** Mede o volume em metros cúbicos (converte cm -> m). */
        setVolume((getComprimento()/100)*(getLargura()/100)*(getAltura()/100));
        return getVolume();
    }

    public double calcularPesoCubado(){
        /** Calcula o peso cubado a partir do volume. */
        setPesoCubado(getVolume()*167);
        return getPesoCubado();
    }

    public double definirPesoTaxavel(){
        /** Define o peso taxável entre o peso real e o peso cubado. */
        if (getPesoCubado() > getPeso()) {
            setPesoTaxavel(getPesoCubado());
        } else {
            setPesoTaxavel(getPeso());
        }
        return getPesoTaxavel();
    }

    public void tratarErro(double altura, double largura, double compriemnto){
        /** Ajusta as dimensões recebidas e trata entradas inválidas. */
        try{
            setAltura(altura);
            setComprimento(compriemnto);
            setLargura(largura);
        } catch(InputMismatchException e){
            System.err.println("Somente números, não se deve inserir letras");
        }
    }


   @Override
    public String toString(){
        return   "\nId: "+ getId() + "\nCategoria: " + getCategoria() + "\nNome: " + getNome() + "\nPeso: " + getPeso() + "\nVolume: " + getVolume() + "\nPeso Taxavel: " + getPesoTaxavel() + "\nFrete: " + getFrete();
    }
}
