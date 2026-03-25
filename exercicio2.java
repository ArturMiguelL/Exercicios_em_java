import java.util.Scanner;
public class exercicio2 {
    public static void main(System[]args){
        Scanner Scanner = new Scanner (System.in);

        int num1;

        System.out.println("Digite um número:");
        num1 = Scanner.nextInt();

        if(50 > num1 && num1 < 100){
            System.out.println(num1+" Pertence ao intervalo");
        }else{
            System.out.println(num1+" Não pertence ao intervalo");
        }
        Scanner.close();
    }
}
