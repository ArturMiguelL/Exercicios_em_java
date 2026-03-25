import java.util.Scanner;
public class exercicio3 {
      public static void main(System[]args){
        Scanner Scanner = new Scanner (System.in);

        String genero;
        double altura;
        double PesoIdeal;

        System.out.println("Qual seu gênero:");
        genero = Scanner.next();

         System.out.println("Digite sua altura em centimetros:");
        altura = Scanner.nextDouble();

        if(genero == "masculino"){
            PesoIdeal = 52 + (0.75 * altura);
            System.out.println("Seu peso ideal é: "+PesoIdeal);
        }else{
            PesoIdeal = 52 + (0.67 * altura);
            System.out.println("Seu peso ideal é: "+PesoIdeal);
        }
        Scanner.close();
    }
}
