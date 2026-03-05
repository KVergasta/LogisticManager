package com.challenge_100_days;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import com.logistic.model.WrongAnwserException;
import com.logistic.service.AnswerExceptionService;
import com.logistic.service.LogisticaService;
import com.logistic.view.ViewConsole;
import com.logistic.model.ProdutoPerecivel;
import com.logistic.model.ProdutoVolumoso;
import com.logistic.model.ProdutoPerigoso;

public class TestLogisticManager {
    
    @Test
    public void calcularFretePerigoso(){
        ProdutoPerigoso p_perigoso = new ProdutoPerigoso();

        p_perigoso.setPeso(7);
        p_perigoso.setNome("Gasolina");
        p_perigoso.setClasseDeRisco(2);
        p_perigoso.getCategoria();
        p_perigoso.calcularFrete();


        p_perigoso.validacaoClasseDeRisco();
        System.out.println(p_perigoso);
        assertEquals(14.7, p_perigoso.calcularFrete(),0.01);
    }

    @Test
    public void executarTodasAsFormulasProdutoVolumoso(){
        ProdutoVolumoso volumoso = new ProdutoVolumoso();

        volumoso.setNome("caixa");
        volumoso.setAltura(40);
        volumoso.setComprimento(25);
        volumoso.setLargura(20);
        volumoso.setPeso(35);
        volumoso.getCategoria();
        volumoso.medirVolume();
        volumoso.calcularPesoCubado();
        volumoso.definirPesoTaxavel();
        volumoso.calcularFrete();
        
        System.out.println(volumoso);
        assertEquals(0.02,volumoso.getVolume(), 0.01);
        assertEquals(3.34,volumoso.getPesoCubado(),0.01);
        assertEquals(52.5, volumoso.calcularFrete(),0.01);
    }

    @Test
    public void definirFreteProdutoPerecivel(){
        ProdutoPerecivel perecivel = new ProdutoPerecivel();

        perecivel.setNome("Feijão");
        perecivel.setPeso(82);
        perecivel.setDataDoUsuario("10/02/2027");

        perecivel.getCategoria();
        perecivel.calcularFrete();

        System.out.println(perecivel);
        assertEquals(123, perecivel.getFrete(),0.01);
    }

    @Test
    public void iniciandoSistena(){
        LogisticaService logisticaService = new LogisticaService();
        AnswerExceptionService exceptionService = new AnswerExceptionService();
        
        ViewConsole view = new ViewConsole(logisticaService,exceptionService);
        
        view.iniciar();
    }

@Test
public void geradorId(){
    LogisticaService service = new LogisticaService();

    service.geradorId();

    System.out.println(service.getId());
    }
}