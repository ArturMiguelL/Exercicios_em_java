import java.util.Scanner;
public class exercicio5 {
     public static void main(System[]args){
        Scanner Scanner = new Scanner (System.in);

        String senha;

        System.out.println("Digite sua senha:");
        senha = Scanner.next();

        if(senha.equals("R10p5")){
            System.out.println("Acesso permitido");
        }else{
            System.out.println("Acesso negado");
        }
        Scanner.close();
    }
}
