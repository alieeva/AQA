package practike_5.solvers;

import java.util.Random;
import java.util.Scanner;

public class DoWhileTaskSolver {
    public static void main(String[] args) {
        // проверка метода по угадыванию рандомного числа
        //findNumber(5);

        //проверка метода по поиску минимально введенного числа
       // fidMin();

        // проверка метода по введению пароля и логинв
        checkCredatials();
    }

    public static void findNumber(int bound){
        Scanner scanner = new Scanner(System.in);

        int random = new Random().nextInt(bound);
        int number;

        do{
            System.out.print("Угадай число: ");
            number = scanner.nextInt();
        } while(number != random );
        System.out.println("Верно");
    }
    public static void fidMin(){
        Scanner scanner = new Scanner(System.in);

        int number;
        int min = 2147483647;

        do{
            System.out.print("Введите число: ");
            number = scanner.nextInt();
            if (number < min && number >= 0) min = number;
        } while (number >= 0);
        System.out.print("Минимальное число: " + min);
    }

    public static void checkCredatials(){
        Scanner scanner = new Scanner(System.in);

        String login;
        String password;

        do{
            System.out.print("Введите логин: ");
            login = scanner.nextLine();
            System.out.print("Введите пароль: ");
            password = scanner.nextLine();
        } while (!login.equals("admin") || !password.equals("123"));

        System.out.print("Доступен разрешен!");
    }
}
