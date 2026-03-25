import java.util.Scanner;
public class exercicio8 {
    public static void main(String[] args) {
         Scanner Scanner = new Scanner (System.in);

        double idade;

        System.out.println("Qual a sua idade?");
        idade = Scanner.nextDouble();

        if(idade >= 5 && idade <= 7){
            System.out.println("sua categoria é infantilA");
        }else 
            if(idade >= 8 && idade <= 10){
            System.out.println("sua categoria é infantilB");
        }else 
            if(idade >= 11 && idade <= 13){
            System.out.println("sua categoria é juvenilA");
        }else 
            if(idade >= 14 && idade <= 17){
            System.out.println("sua categoria é juvenilB");
       }else
            if(idade >= 18){
            System.out.println("sua categoria é sênior");
        }
        Scanner.close();
    }
}
