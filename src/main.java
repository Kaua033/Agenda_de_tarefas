import java.util.Scanner;
import java.util.Stack;

public class main {
    public static void main(String[] args) {
// inicializao do sacnner e Stack swhit
        Scanner ini_Scanner = new Scanner(System.in);
        Stack<String> banco_de_infos = new Stack<>();
char opc = ' ';
         do {
            System.out.println( "AGENDA DE TAREFAS" );
            System.out.println( "1.ADICIONAR INFORMACOES");
             System.out.println("2.REMOVBER INFORMACOES");
            System.out.println("3.LISTAR INFORMACOES");
             System.out.println("ESCOLHA VOSSA OPÇÂO");
             opc = ini_Scanner.next().charAt(0);

                 switch (opc){
            case '1':
                System.out.println("coloque tarefas");
               String add = ini_Scanner.next();
                banco_de_infos.push(add);
        break;
              case '2':
                  System.out.println("remova tarefas");
                   if (!banco_de_infos.isEmpty()){
                     String tarefas = banco_de_infos.pop();
                       System.out.println("tarefa remorida: " + tarefas);
                   }else {
                       System.out.println("moss");
                   }
          break;
              case '3':
                  System.out.println("lista de tarefas");
            if (!banco_de_infos.isEmpty()){
                System.out.println("tarefas " + banco_de_infos);
            }else {
                System.out.println("coloque infos");
            }
              default:
                  System.out.println("coloque infos");
          break;
                 }








        }while (opc != 0 );
ini_Scanner.close();
    }
}
