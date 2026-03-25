import java.util.Scanner;

public class switch4{
    public static void main(String [] args){
        Scanner Scanner = new Scanner(System.in);

        String opcao;
        double salario;
        double aumento;

        System.out.println("Digite seu salario:");
        salario = Scanner.nextDouble();

        System.out.println("=======Escolha uma opção de plano======");
        System.out.println("[A]");
        System.out.println("[B]");
        System.out.println("[C]");
        opcao = Scanner.next();

        switch (opcao) {
            case "a":
                aumento = salario + (salario * 0.1);
                System.out.println("Seu novo salario é: "+aumento);
                break;
            case "b":
                aumento = salario + (salario * 0.15);
                System.out.println("Seu novo salario é: "+aumento);
                break;
              case "c":
                aumento = salario + (salario * 0.2);
                System.out.println("Seu novo salario é: "+aumento);
                break;
            
            
            default:
                System.out.println("Digite uma letra valida");
                break;

                
        }
        Scanner.close();
    }
}