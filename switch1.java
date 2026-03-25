import java.util.Scanner;

public class switch1 {

    public static void main(String [] args){
        Scanner Scanner = new Scanner(System.in);
        int num1;
        
        System.out.println("digite o dia da semana");
        num1 = Scanner.nextInt();

        switch (num1) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                 System.out.println("Segunda");
                break;
             case 3:
                 System.out.println("Terça");
                 break;
             case 4:
                 System.out.println("Quarta");
                 break;
             case 5:
                 System.out.println("Quinta");
                 break;
            case 6:
                 System.out.println("Sexta");
                 break;
            case 7:
                 System.out.println("Sábado");
                 break;                
                
            default:
                System.out.println("Digite um dia valido");
                break;

                
        }
        Scanner.close();
    }
    
}
