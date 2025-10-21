package HomeWork_5;

import java.util.Scanner;

public class For {
    public static void main(String[] args) {
       // number1to100();
       // numberN();
        multiply();
    }


    public static void number1to100() {
        for (int i = 1; i <= 100; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }

    public static void numberN(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");

        int sum = 0;
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++){
             sum += i;
        System.out.println(sum);
        }
    }

    public static void multiply(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int number = scanner.nextInt();
        int table = 0;
        for (int i = 1; i <= 10; i++){
            table = number * i;
        System.out.println(table);
        }
    }
}
