package com.logistic.view;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.logistic.model.ProdutoPerecivel;
import com.logistic.model.ProdutoPerigoso;
import com.logistic.model.ProdutoVolumoso;
import com.logistic.model.WrongAnwserException;
import com.logistic.service.AnswerExceptionService;
import com.logistic.service.LogisticaService;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ViewConsole {
    private LogisticaService service; 
    private ProdutoPerecivel perecivel;
    private ProdutoVolumoso volumoso;
    private ProdutoPerigoso perigoso;
    private AnswerExceptionService exceptionService;
    private String respostaUsuario; // entrada inicial do programa
    private int menuResposta; //escolha do usuário em relações as opções
    private int classeProduPerigoso; // perigoso
    private String dataProduto; //perecivel
    private double altura;    // volumoso
    private double largura;
    private double comprimento;
    private String nomeDoProduto;     // dados gerais dos produtos
    private Double peso;
    private int idGerado;
    Scanner scan = new Scanner(System.in);
    
    public ViewConsole(LogisticaService service, AnswerExceptionService exceptionService){
        this.service = service;
        this.exceptionService = exceptionService;
    }
    
    /**
    perguntar o nome, peso e categoria do produto para cadastrar na lista
    guardar dados brutos
    **/ 

    public void iniciar(){
        try {

            System.out.println("Entrar no programa? (S/N)");
            this.respostaUsuario = scan.nextLine();
            exceptionService.validaEntrada(respostaUsuario);

            if (this.respostaUsuario.equalsIgnoreCase("s")) {
                setMenuResposta(10);
                this.programaIniciado();
            } else {
                System.out.println("Programa encerrado");
            }

        } catch (WrongAnwserException e){
            System.out.println(e.getMessage());
        }
    }

    public void programaIniciado() {
            while (getMenuResposta() != 0) {
                this.menu();
                menuResposta = scan.nextInt();

                if (getMenuResposta() == 1 || getMenuResposta() == 2 || getMenuResposta() == 3  ) {
                    this.coletarDadosBasicos();
                    /* Interface de console para interação com o usuário.
                     * Coleta entradas, valida respostas e aciona o serviço de logística.
                     */
                    this.idGerado = service.geradorId();
                }
                
                switch (getMenuResposta()) {
                    case 1:
                    this.perecivel = new ProdutoPerecivel();
                    
                    perecivel.setNome(this.nomeDoProduto);
                    perecivel.setPeso(this.peso);
                    perecivel.setId(this.idGerado);

                    scan.nextLine();
                    
                    System.out.println("Qual é a data de validade: ");
                    System.out.println("Formato a ser segurido -> dd/mm/aaaa ");
                    this.dataProduto = scan.nextLine(); 

                    perecivel.setDataDoUsuario(dataProduto);

                    perecivel.calcularFrete();
                    service.adicionarProduto(perecivel);
                    break;
                case 2:
                    this.volumoso = new ProdutoVolumoso();

                    volumoso.setNome(this.nomeDoProduto);
                    volumoso.setPeso(this.peso);
                    volumoso.setId(this.idGerado); 
                    
                    System.out.println("Qual a altura?");
                    this.altura = scan.nextDouble();
                    volumoso.setAltura(this.altura);
                    
                    System.out.println("Qual a largura?");
                    this.largura = scan.nextDouble();
                    volumoso.setLargura(this.largura);

                    System.out.println("Qual o compriemnto?");
                    setComprimento(scan.nextDouble());
                    volumoso.setComprimento(this.comprimento);
                    
                    volumoso.tratarErro(getAltura(), getLargura(), getComprimento());
                    volumoso.medirVolume();
                    volumoso.calcularPesoCubado();
                    volumoso.definirPesoTaxavel();
                    volumoso.calcularFrete();

                    service.adicionarProduto(volumoso);
                    break;
                case 3:
                    this.perigoso = new ProdutoPerigoso();

                    perigoso.setNome(this.nomeDoProduto);
                    perigoso.setPeso(this.peso);
                    perigoso.setId(this.idGerado);

                    System.out.println("Qual classe de risco?");
                    this.classeProduPerigoso = scan.nextInt();
                    
                    perigoso.setClasseDeRisco(classeProduPerigoso);
                    perigoso.validacaoClasseDeRisco();
                    perigoso.calcularFrete();
                    
                    service.adicionarProduto(perigoso);
                    break;
                case 4:
                    service.lerArquivoCSV();
                    break;
                case 5:
                    service.pecorrerLista();
                    break;
                case 6:
                    int idAserExcluido;
                    try{
                        System.out.println("Insira o id do produto");
                        idAserExcluido = scan.nextInt();
                        service.excluirProduto(idAserExcluido);
                    } catch(InputMismatchException e){
                        System.err.println("Somente números");
                    }
                    break;
                case 0:
                    service.salvarOsDados();
                    System.out.println("Dados salvos no sistema");
                    System.out.println("Programa encerrado");
                    break;
                }
            }
        }
            

    public void menu(){
        System.out.println("--------------------------------------------\n1- Adicionar Produto perecivel\n2- Adicionar Produto volumoso\n3- Adicionar Produto perigoso\n4- Visualizar Registros (CSV)\n5- Exibir Inventário Atual\n6- Remover Registro do Inventário\n0- Salvar e Sair");
    }

    public void coletarDadosBasicos(){
        try{
            scan.nextLine();
            
            System.out.println("Nome do produto: ");
            this.respostaUsuario = scan.nextLine();
            setNomeDoProduto(respostaUsuario);
            
            System.out.println("Qual é o seu peso? ");
            this.peso = scan.nextDouble();
            setPeso(peso);
    
        } catch (InputMismatchException e){
            System.err.println("Entrada inválida");
        }
    }
}
