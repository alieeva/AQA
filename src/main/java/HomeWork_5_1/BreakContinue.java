package HomeWork_5_1;

import java.util.Scanner;

public class BreakContinue {
    public static void main(String[] args) {
        //sum();
        //number1to20();
        //number();
        stop();

    }

    public static void sum(){
        Scanner scanner = new Scanner(System.in);
        int number2 = 0;
        do {
            System.out.print("Введите число: ");
            int number = scanner.nextInt();
            if (number < 0)
                break;
            number2 += number;
        }while (true);
    System.out.println("Сумма чисел: " + number2);
    }

    public static void number1to20(){
        int x = 0;
        for (int i = 1; i <= 20; i++){
          if (i % 3 == 0)
        continue;
          System.out.println(i);
        }
    }
    public static void number(){
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.print("Введите число: ");
            int x = scanner.nextInt();
            if (x < 0)
                continue;
            System.out.println("Положительное число: " +x);
        } while (true);
    }
    public static void stop(){
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("Введите команду: ");
            String command = scanner.nextLine();
            if (command.equals("stop"))
                break;
        }while (true);
    }



}
