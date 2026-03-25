import java.util.Scanner;
public class exercicio9 {
     public static void main(String[] args) {
         Scanner Scanner = new Scanner (System.in);

        double salario;
        double desconto;

        System.out.println("Qual seu salario atual:");
        salario = Scanner.nextDouble();

        if(salario <= 600){
            System.out.println("Isento do Inss ");
        }else 
            if(salario > 600 && salario <= 1200){
                desconto = salario * 0.20;
                System.out.println("Seu desconto do inss é: "+desconto);
        }else 
            if(salario > 1200 && salario <= 2000){
                desconto = salario * 0.25;
              System.out.println("Seu desconto do inss é: "+desconto);
        }else 
           if(salario > 2000){
                desconto = salario * 0.30;
              System.out.println("Seu desconto do inss é: "+desconto);
            }
            Scanner.close();
    }
}
