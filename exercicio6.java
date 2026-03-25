import java.util.Scanner;
public class exercicio6 {
    public static void main(String[] args) {
         Scanner Scanner = new Scanner (System.in);

        double salario;
        double valor;
        double prestacao;

        System.out.println("Qual seu salario bruto atual:");
        salario = Scanner.nextDouble();

         System.out.println("Qual o valor da prestação:");
        valor = Scanner.nextDouble();

        prestacao = salario * 0.30;

        if(valor > prestacao){
            System.out.println("emprestimo não pode ser concedido");
        }else{
            System.out.println("emprestimo pode ser concedido");
        }
        Scanner.close();
    }
    
}
