package repeticao;
import java.util.Scanner;

public class While7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean repete = false;
        while (num != 7) {
            if (repete == true) {
                System.out.println("Tente novamente.");
            }
            System.out.println("Adivinhe o número secreto.");
            num = sc.nextInt();
            repete = true;
        }
        System.out.println("Você acertou, o número secreto era 7.");
    }
    
}
