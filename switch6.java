import java.util.Scanner;

public class switch6{
    public static void main(String [] args){
        Scanner Scanner = new Scanner(System.in);

        int opcao;
        double num1;
        double resultado;

        System.out.println("Codigo  Produto           Preço");
        System.out.println("100     Cachorro quente   R$ 1,20");
        System.out.println("101     Bauru simples     R$ 1,30");
        System.out.println("102     Bauru com ovo     R$ 1,50");
        System.out.println("103     Hambúrguer        R$ 1,20");
        System.out.println("104     Cheeseburguer     R$ 1,30");
        System.out.println("105     Refrigerante      R$ 1,00");
        System.out.println("Digite o codigo do produto desejado");
        opcao = Scanner.nextInt();

        System.out.println("Qual a qauntidade do produto:");
        num1 = Scanner.nextDouble();
        
        switch(opcao){
            
            case 100:
                resultado = 1.20*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Cachorro quente");
                break;
            case 101:
                resultado = 1.30*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Bauro simples");
                break;
            case 102:
                resultado = 1.50*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Bauro com ovo");
                break;
            
            case 103:
               resultado = 1.20*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Hamburguer");
                break;
            case 104:
               resultado = 1.30*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Cheeseburguer");
                break;
            case 105:
               resultado = 1*num1;
                System.out.println("O total a pagar é: "+resultado+ " por "+num1+" Refrigerante");
                break;            
            
            default:
                System.out.println("Digite um codigo valida");
                break;
            
                
        }
        Scanner.close();
    }
}