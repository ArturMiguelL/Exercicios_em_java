import java.util.Scanner;

public class switch3{
    public static void main(String [] args){
        Scanner Scanner = new Scanner(System.in);
        String opcao;

        System.out.println("=======Menu de opções======");
        System.out.println("[M] - Matutino");
        System.out.println("[V] - Vestino");
        System.out.println("[N] - Noturno");
        System.out.println("=======Escolha uma opção======");
        opcao = Scanner.next();

        switch (opcao) {
            case "m":
                System.out.println("Bom dia");
                break;
            case "v":
                System.out.println("Boa tarde");
                break;
              case "n":
                System.out.println("Boa noite");
                break;
            
            
            default:
                System.out.println("Digite uma letra valida");
                break;

                
        }
        Scanner.close();
    }
}