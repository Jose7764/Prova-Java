
import view.InterfaceUsuario;
import sevice.EstoqueService;


public class Main {
    public static void main(String[] args) {
        InterfaceUsuario view = new InterfaceUsuario();
        EstoqueService menuFuncao = new EstoqueService();

       while(true){
           int opcao = view.menu();

           if (opcao == 0){
               break;
           }

           menuFuncao.executarMenu(opcao);



       }

    }
}