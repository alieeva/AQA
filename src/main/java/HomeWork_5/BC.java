package HomeWork_5;

import java.util.Scanner;

public class BC {
    public static void main(String[] args) {
        number();

    }

    public static void number() {
        Scanner scanner = new Scanner(System.in);
        int a = 0;
        int b = 0;
        int sum = 0;
        do {
            System.out.print("Введите число 1: ");
            a = scanner.nextInt();

            System.out.print("Введите число 2: ");
            b = scanner.nextInt();

            if (a <= 0 || b <= 0) ;
            {
                break;
            }
        }
        while (true);
        System.out.print("Сумма чисел = ");
        sum =  a + b ;
    }


}
