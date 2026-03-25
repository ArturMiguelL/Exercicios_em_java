import java.util.Scanner;

public class switch5{
    public static void main(String [] args){
        Scanner Scanner = new Scanner(System.in);

        String opcao;
        double num1;
        double num2;
        double resultado;

        System.out.println("Digite um numero:");
        num1 = Scanner.nextDouble();
        System.out.println("Digite outro numero:");
        num2 = Scanner.nextDouble();

        System.out.println("=======Escolha uma opção======");
        System.out.println("[M] - média entre os números digitados");
        System.out.println("[S] - diferença do maior pelo menor");
        System.out.println("[P] - produto entre os números digitados ");
        System.out.println("[D] - divisão do primeiro pelo segundo");
        opcao = Scanner.next();

        switch (opcao) {
            case "m":
                resultado = (num1 + num2)/2;
                System.out.println("O resultado é: "+resultado);
                break;
            case "s":
                 resultado = num1 - num2;
                  System.out.println("O resultado é: "+resultado);
                break;
              case "p":
                resultado = num1 * num2;
                 System.out.println("O resultado é: "+resultado);
                break;
            
              case "d":
                resultado = num1/num2;
                 System.out.println("O resultado é: "+resultado);
                break;
            
            
            default:
                System.out.println("Digite uma letra valida");
                break;

                
        }
        Scanner.close();
    }
}