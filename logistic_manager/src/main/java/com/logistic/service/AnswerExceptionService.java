package com.logistic.service;



import com.logistic.model.WrongAnwserException;


/**
 * Serviço responsável por validar respostas simples do usuário
 * (por exemplo S/N) e lançar exceções de entrada inválida.
 */
public class AnswerExceptionService {
    private boolean validador;

    /**
     * Valida se a entrada é "S" ou "N" (case-insensitive).
     * @param letra entrada do usuário
     * @throws WrongAnwserException quando a entrada for inválida
     */
    public void validaEntrada(String letra) throws WrongAnwserException{
        // esse validador será como referência para lançar a exceção
        // enquanto a resposta for s ou n o programa roda normalmente, menos quando coloca qualquer outra letra
        this.validador = letra.equalsIgnoreCase("n")||letra.equalsIgnoreCase("s")?true:false;
        
        if (validador == false) {
            throw new WrongAnwserException("Só aceitamos como resposta 'S' ou 'N'.");
        }
    }
}
