import java.util.Scanner;
public class exercicio7 {
    public static void main(String[] args) {
         Scanner Scanner = new Scanner (System.in);

        double num1;
        double num2;
        double num3;

        System.out.println("Digite um numero:");
        num1 = Scanner.nextDouble();

         System.out.println("Digite um numero:");
        num2 = Scanner.nextDouble();

        System.out.println("Digite um numero:");
        num3 = Scanner.nextDouble();

        if(num1 > num2 && num1 > num3){
            System.out.println(num1+" é o maior número");
        }else 
            if(num2 > num1 && num2 > num3){
            System.out.println(num2+" é o maior número");
        }else 
            if(num3 > num1 && num3 > num2){
                System.out.println(num3+" é o maior número");
        }else 
            if(num1 == num2 || num1 == num3 || num2 == num3){
                  System.out.println("Pelo menos dois desses números são iguais");
            }
            Scanner.close();
    }
}