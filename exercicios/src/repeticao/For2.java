package repeticao;
import java.util.Scanner;

public class For2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número:");
        int numero = sc.nextInt();
        int resultado = 0;
        System.out.println("Tabuada do " +numero+ ":");
        for (int mutiplicado = 1; mutiplicado <= 10; mutiplicado++) {
            resultado = numero * mutiplicado;
            System.out.println(resultado);
        }
        
         
    }
    
}
