package repeticao;
import java.util.Scanner;

public class While5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 15;
        while (num > 10 || num < 0) {
            System.out.println("Digite uma nota:");
            num = sc.nextInt();
        }
    }
    
}
