package com.logistic.model;

/**
 * Exceção lançada quando a resposta do usuário não for esperada
 * (por exemplo, diferente de 'S' ou 'N').
 */
public class WrongAnwserException extends Exception{
    public WrongAnwserException(String message){
        super(message);
    }
}
