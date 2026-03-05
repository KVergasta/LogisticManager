package com.logistic.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/**
 * Produto perecível. Calcula o frete com base em dias até o vencimento
 * e armazena a data informada pelo usuário.
 */
public class ProdutoPerecivel extends ProdutosTransportados{
    TipoDoProduto categoria = TipoDoProduto.PERECIVEL;
    
    private long vencimento; // é a quantidade de dias do produto antes de vencer 
    private String dataDoUsuario;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate data = LocalDate.now();
    private LocalDate dataDeValidade;

    public ProdutoPerecivel(){}

    /**
     * Calcula o frete levando em conta o peso e os dias até o vencimento.
     * Se o produto já venceu, informa ao usuário.
     */
    @Override
    public double calcularFrete(){
        try{
            this.formatarDataDeEntrada();

            setFrete((getPeso() * 1.50) + (100/getVencimento()));

            if (getVencimento() < 0) {
                setVencimento(getVencimento() * -1);
                System.out.println("Produto já venceu há " + getVencimento() + " dias");
            } else{
                System.out.println("Produto irá vencer em " + getVencimento() + " dias");
            }
        } catch (ArithmeticException e){
            System.out.println("O produto já venceu");
        }
        
        return Math.round(getFrete());
    }

    /** Define quantidade de dias até vencer. */
    public long definirDiasAvencer(){
        setVencimento(ChronoUnit.DAYS.between(getData(), getDataDeValidade()));
    return getVencimento();
    }
    // coloca a entrada do usuário como data
    /**
     * Converte a string informada pelo usuário para `LocalDate`.
     * Em caso de formato inválido, imprime mensagem de erro.
     */
    public LocalDate formatarDataDeEntrada(){
        try{
            setDataDeValidade( LocalDate.parse(getDataDoUsuario(), getFormatter()));
            definirDiasAvencer();
        } catch(DateTimeParseException e){
            System.err.println("O formato deve ser dd/mm/aaaa");
        }

        return getDataDeValidade();
    }

    @Override
    public String toString(){
        return "\nCategoria: " + getCategoria() + "\nId: "+ getId() + "\nNome: " + getNome() +"\nData de hoje: "+ getData() +"\nValidade: " + getDataDeValidade()  +  "\nPeso: " + getPeso() +  "\nFrete: " + getFrete();
    }
}
