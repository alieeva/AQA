package HomeWork_5_1;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
       // pozitiveNumber();
        //login();
        //number1to10();
       // stop();
        //checkNumber();

    }

    public static void pozitiveNumber(){
        Scanner scanner = new Scanner(System.in);
        int number = 0;
        do {
            System.out.print("Введите число: ");
         number = scanner.nextInt();
            if (number > 0);
        } while (number < 0);
        System.out.print("Число положительное!");
    }

    public static void login(){
        Scanner scanner = new Scanner(System.in);
        String password;
        do {
            System.out.print("Введите пароль: ");
             password = scanner.nextLine();
        } while (!password.equals("Привет"));
        System.out.println("Пароль верный");
    }

    public static void number1to10(){
        int i = 1;
        do {
            System.out.println(i);
            i++;
        }while (i <= 10);
    }
    public static void stop(){
        Scanner scanner = new Scanner(System.in);
        String exit;
        do {
            System.out.println("Введите команду: ");
            exit = scanner.nextLine();
        } while (!exit.equals("Exit"));
    }
    public static void checkNumber(){
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int count = 0;
        do {
            number /= 10;
            count++;
        }while (number != 0);
        System.out.print(count);
    }

}
