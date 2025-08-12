package view;

import java.util.Scanner;

public class InterfaceUsuario {

    Scanner input = new Scanner(System.in);

    public int menu(){

        System.out.println("||---------------------------------------------||");
        System.out.println("||                Menu Estoque                 ||");
        System.out.println("||---------------------------------------------||");
        System.out.println("|| 1 - Cadastrar Equipamentos                  ||");
        System.out.println("|| 2 - Listar Todos os Equipamentos            ||");
        System.out.println("|| 3 - Listar Equipamentos Filtrandos          ||");
        System.out.println("|| 4 - Pesquisa Equipamentos                   ||");
        System.out.println("|| 5 - Remove Equipamentos                     ||");
        System.out.println("|| 6 - Gerencia Quantidade                     ||");
        System.out.println("||                                             ||");
        System.out.println("||                                    0 - sair ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        int opcao = input.nextInt();

        return opcao;
    }

    public int OpcaoCadastrarEquipamento(){

        System.out.println("||---------------------------------------------||");
        System.out.println("|| Escolha qual equipamento deseja cadastrar:  ||");
        System.out.println("||---------------------------------------------||");
        System.out.println("|| 1 - Motor Eletrico                          ||");
        System.out.println("|| 2 - Painel Controle                         ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        int opcao = input.nextInt();

        return opcao;
    }


    public String cadastrarCodigo(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite o codigo do Equipamento:             ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        String codigo = input.next();

        return codigo;
    }

    public String cadastrarNome(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite o Nome do Equipamento:             ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        String Nome = input.next();

        return Nome;
    }

    public int cadastrarQuantidade(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite a quantidade de Equipamentos:        ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        int codigo = input.nextInt();

        return codigo;
    }

    public double cadastrarPreco(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite o Preco do Equipamento:             ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        double preco = input.nextDouble();

        return preco;
    }

    public double cadastrarPotencia(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite a Potencia do Equipamento:           ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        double potencia = input.nextDouble();

        return potencia;
    }

    public String cadastrarTensao(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite a tensao do Equipamento:             ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        String tensao = input.next();

        return tensao;
    }

    public int escolhaListar(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Escolha qual equipamento deseja Listar:     ||");
        System.out.println("||---------------------------------------------||");
        System.out.println("|| 1 - Motor Eletrico                          ||");
        System.out.println("|| 2 - Painel Controle                         ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        int opcao = input.nextInt();
        System.out.println("||---------------------------------------------||");
        return opcao;
    }

    public String digitePesquisar(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Digite o codigo do equipamento:             ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        String codigo = input.next();

        return codigo;
    }

    public String digiteRemover(){
        System.out.println("||---------------------------------------------||");
        System.out.println("|| Qual Equipamento deseja remover:            ||");
        System.out.println("||---------------------------------------------||");
        System.out.print("|| -");
        String codigo = input.next();

        return codigo;
    }

}
