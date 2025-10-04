import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Introduce un número!");
        int number = scanner.nextInt();

        if (number % 2 == 0){
            System.out.println("Pares en orden descendente hasta 0:");
            for (int i = number; i >= 0; i-=2){
                System.out.println(i);
            }
        } else {
            System.out.println("Impares en orden descendente hasta 1:");
            for (int i = number; i >= 1; i-=2){
                System.out.println(i);
            }
        }
    }
}