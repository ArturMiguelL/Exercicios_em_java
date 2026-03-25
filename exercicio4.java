import java.util.Scanner;
public class exercicio4 {
    public static void main(System[]args){
        Scanner Scanner = new Scanner (System.in);

        double salario;
        double tempo;
        double bonus;

        System.out.println("Qual seu salario atual:");
        salario = Scanner.nextDouble();

         System.out.println("Qual seu tempo de empresa:");
        tempo = Scanner.nextDouble();

        if(tempo >= 5){
            bonus = salario * (salario * 0.20);
            System.out.println("Seu bônus é: "+bonus);
        }else{
             bonus = salario * (salario * 0.10);
            System.out.println("Seu bônus é: "+bonus);
        }
        Scanner.close();

    }
}
