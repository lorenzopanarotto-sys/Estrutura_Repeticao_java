package condicionais;

import java.util.Scanner;

public class Ex2 {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        System.out.println("Digire um número:");
        int numero = sc.nextInt();
        double resto = numero % 2;
        if (resto == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é impar");
        }
    }
}
