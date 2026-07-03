package repeticao;
import java.util.Scanner;

public class While6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valor = 1;
        double total = 0;
        while (valor != 0) {
            System.out.println("Qual o valor do produto?");
            valor = sc.nextDouble();
            total += valor;
        } 
        System.out.println("O valor final ficou R$" +total);
    }
    
}
