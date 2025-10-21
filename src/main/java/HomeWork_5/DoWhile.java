package HomeWork_5;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {

        //pozotiveNumber();
        //login();
        number1to10();
    }

    public static void pozotiveNumber() {
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        do {
            System.out.print("Введите число: ");
            number = scanner.nextInt();

            if (number >= 0) ;
        } while (number <= 0);
        System.out.print("Число положительное!");
    }

    public static void login(){
        Scanner scanner = new Scanner(System.in);
        String password;
        do {
            System.out.print("Введите пароль: ");
             password = scanner.nextLine();
        } while (!password.equals("Привет"));
        System.out.println("Верно!");
    }

    public static void number1to10(){
       int i = 1;
        do {
            System.out.println(i++);
        } while (i <= 10);
    }

}
