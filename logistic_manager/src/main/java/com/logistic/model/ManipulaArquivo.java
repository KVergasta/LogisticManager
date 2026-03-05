package com.logistic.model;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import com.logistic.service.LogisticaService;
import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ManipulaArquivo {
    private LogisticaService service;
    private List<ProdutosTransportados> produtos;
    private String path = "logistic_manager/src/main/java/com/logistic/model/dadosLogisticos.csv";
    // conversão da list em array STRING[]
    // conversão da list em array STRING[]

    /**
     * Escreve linhas CSV no arquivo definido em `path`.
     * O arquivo é aberto em modo append para não sobrescrever o conteúdo.
     * @param dados lista de arrays de string representando linhas CSV
     */
    public void escreverNoarquivo(List<String[]> dados){
        try (CSVWriter writer = new CSVWriter(new FileWriter(getPath(), true))){
            writer.writeAll(dados);
        } catch (IOException e){
            e.printStackTrace();
        }
    };

    /**
     * Lê o arquivo CSV a partir do caminho `path` e imprime seu conteúdo.
     * @throws CsvException se ocorrer erro ao parsear o CSV
     */
    public void lerArquivo() throws CsvException{
        try (CSVReader reader = new CSVReader(new FileReader(getPath()))){
            List<String[]> linhasDoArquivo = reader.readAll();
            for (String[] linha : linhasDoArquivo) {
                for (String valor : linha) {
                    System.out.println(valor + " ");
                }
                System.out.println();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
