package com.logistic;

import com.logistic.model.ManipulaArquivo;
import com.logistic.service.LogisticaService;
import com.logistic.service.AnswerExceptionService;
import com.logistic.view.ViewConsole;

/**
 * Classe de entrada do programa de logística (dia06).
 * Inicializa as dependências e inicia a interface de console.
 */
public class Main {
    public static void main(String[] args) {


        ManipulaArquivo BD = new ManipulaArquivo();
        LogisticaService logisticaService = new LogisticaService(BD);
        AnswerExceptionService exceptionService = new AnswerExceptionService();
        ViewConsole view = new ViewConsole(logisticaService,exceptionService);
        
        view.iniciar();
    }
}
