package HomeWork_5_1;

import java.util.Scanner;

public class While {
    public static void main(String[] args) {
        //  factorial();
        // numberX();
        //evenNumber();
        backNumber();

    }


    public static void factorial() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");

        int number = scanner.nextInt();
        int i = 1;
        int fac = 1;
        while (i <= number) {
            fac *= i;
            i++;
            System.out.println(fac);
        }
    }

    public static void numberX() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число: ");
        int x = scanner.nextInt();
        int x2 = 0;
        int y = 1;
        while (x >= 1 || x % 2 == 0) {
            System.out.println(x);
        }
    }

    public static void evenNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int number = scanner.nextInt();
        int i = 1;
        while (number >= i){
            if (i % 2 == 0){
                System.out.println(i);
            }
            i++;
        }
    }
    public static void backNumber(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int i = scanner.nextInt();
        while (i >= 1){
            System.out.println(i);
            i --;
        }
    }




}
