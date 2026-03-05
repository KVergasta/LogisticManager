package com.logistic.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import com.logistic.model.ProdutosTransportados;
import com.logistic.model.ManipulaArquivo;
import com.opencsv.exceptions.CsvException;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
/**
 * Serviço que gerencia a lógica de negócios da aplicação de logística.
 * Mantém a lista de produtos em memória, gera IDs, calcula frete e
 * faz a ponte com a persistência via `ManipulaArquivo`.
 */
public class LogisticaService{
    // irá conversar com a model e a view
    // assim que encerrar o programa deve enviar os dados para essa classe
    private int id;
    private double total;
    private ProdutosTransportados produtosTransportados;
    private ManipulaArquivo consultaDoBD;
    private List<String[]> dadosConvertidos = new ArrayList<>();
    // private ResgistraNoArquivo salvandoNoBD;
    // private String path =  "src/main/java/com/challenge_100_days/dia06/model/dadosLogisticos.csv";
    
    List<ProdutosTransportados> produtos = new ArrayList<>();

    public LogisticaService(ManipulaArquivo consultaDoBD){
        this.consultaDoBD = consultaDoBD;
    }



    public List<ProdutosTransportados> adicionarProduto(ProdutosTransportados p){
        /** Adiciona um produto à lista em memória e retorna a lista atualizada. */
        produtos.add(p);
        return produtos;
    }

    public void pecorrerLista(){
        /** Percorre e imprime todos os produtos cadastrados e o frete total. */
            produtos.forEach(System.out::println);
            System.out.println("\n---------\nFrete total: R$ " + calcularFrete()+"\n---------");
    }

    public int geradorId(){
        /** Gera um ID numérico aleatório único para um novo produto. */
        boolean existe = false;
        Random random = new Random();
        do{
            int valorGerado = random.nextInt(900) + 100;
            setId(valorGerado);
            if (produtos.stream().anyMatch(a-> a.getId()==valorGerado)) {
                existe = true;
            }
        } while (existe);
        
        return getId();
    }

    public void excluirProduto(int idEscolhido){
        /** Remove o produto com o ID informado, se existir. */
        produtos.stream()
        .filter(a->a.getId() == idEscolhido)
        .findFirst()
        .ifPresent(a->produtos.remove(a));
    }


    public double calcularFrete(){
        /** Calcula o frete total somando o frete de cada produto. */
        setTotal(0);
        if (!produtos.isEmpty()) {
            for (ProdutosTransportados valorDoFrete : produtos) {
                setTotal(this.total += valorDoFrete.calcularFrete());
            }
        }
        return getTotal();
    } 

    public void lerArquivoCSV(){
        /** Solicita ao `ManipulaArquivo` a leitura do arquivo CSV de dados. */
            try {
                if (consultaDoBD != null) {
                    consultaDoBD.lerArquivo();
                }
            } catch (CsvException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
                System.err.println("Erro ao ler os dados\n");
                e.getMessage();
            }
    }

    public void salvarOsDados(){
        /** Converte a lista em formato CSV e delega a escrita para `ManipulaArquivo`. */
        this.converter();
        consultaDoBD.escreverNoarquivo(dadosConvertidos);
    }

       private List<String[]> converter(){
        for (ProdutosTransportados p : produtos) {
            String[] converterEmArray = new String[]{
                String.valueOf(p),
            };
        dadosConvertidos.add(converterEmArray);
        };
        return dadosConvertidos;
    }
}
