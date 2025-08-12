package sevice;

import model.Equipamento;
import model.MotorEletrico;
import model.painelControle;
import view.InterfaceUsuario;
import model.Equipamento;
import java.util.ArrayList;
import java.util.List;

public class EstoqueService {
    InterfaceUsuario view = new InterfaceUsuario();
    Equipamento equipamento = new Equipamento();

    ArrayList<Equipamento> ListaEquipamentos = new ArrayList<>();

    public void executarMenu(int opcao){

        switch (opcao){

            case 1:
                int opcaoEscolhaCadastro = view.OpcaoCadastrarEquipamento();

                String codigo = view.cadastrarCodigo();
                String nome = view.cadastrarNome();
                int quantidade = view.cadastrarQuantidade();
                double preco = view.cadastrarPreco();


                if (opcaoEscolhaCadastro == 1){
                    double potencia = view.cadastrarPotencia();
                   equipamento = new MotorEletrico(codigo, nome, quantidade, preco, potencia);
                   ListaEquipamentos.add(equipamento);

                }else if(opcaoEscolhaCadastro == 2){
                    String tensao = view.cadastrarTensao();
                    equipamento = new painelControle(codigo, nome, quantidade, preco, tensao);
                    ListaEquipamentos.add(equipamento);
                }

                break;

            case 2:

                    for (Equipamento equip : ListaEquipamentos){
                        System.out.println(equip);
                    }

                break;

            case 3:

                int opcaoListar = view.escolhaListar();

                for (Equipamento verEquipament : ListaEquipamentos) {
                    switch (opcaoListar) {
                        case 1:

                            if (verEquipament instanceof MotorEletrico motorEletrico) {
                                System.out.println(motorEletrico);
                            }

                            break;

                        case 2:

                            if (verEquipament instanceof painelControle painelControle) {
                                System.out.println(painelControle);
                            }

                            break;

                    }
                }
                break;

            case 4:
                String codPesquisa = view.digitePesquisar();

                for (Equipamento pesquisa : ListaEquipamentos){
                    if(pesquisa.getCodigo().equals(codPesquisa)){
                        System.out.println(pesquisa);
                    }
                }

                break;

            case 5:
                for (Equipamento equip : ListaEquipamentos){
                    System.out.println(equip.getCodigo()+equip.getNome());
                }

                String escolhaRemover = view.digiteRemover();


                break;

            case 6:
                break;
        }
    }

}
