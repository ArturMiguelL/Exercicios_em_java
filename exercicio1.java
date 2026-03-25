import java.util.Scanner;
public class exercicio1 {
    public static void main(String[]args){
        Scanner Scanner = new Scanner(System.in);

        double num1;
        double num2;

        System.out.println("Digite um número:");
        num1 = Scanner.nextDouble();

        System.out.println("Digite um segundo número:");
        num2 = Scanner.nextDouble();

        if(num1 > num2){
            System.out.println(num1+" é maior que "+num2);
        }else{
            System.out.println(num2+" é maior que "+num1);
        }

        Scanner.close();
    }
}
