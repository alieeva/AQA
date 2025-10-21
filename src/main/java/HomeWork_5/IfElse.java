package HomeWork_5;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        //System.out.println(checkNumber());
        //System.out.println(checkMax(5,12));

        System.out.println(grade());

    }
    //программа, которая принимает с консоли число и проверяет

    public static String checkNumber() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        String result = "";

        int command = scanner.nextInt();
        if (command > 0) {
            result = "Число положительное";
        } else if (command < 0) {
            result = "Число отрицательное";
        } else {
            result = "Число равно нулю";
        }
        return result;
    }

    public static int checkMax(int a,int b){
      int maxAB = a;
      if (a > b){
          maxAB = a;
      } else {
          maxAB = b;
      }
      return maxAB;
      }

      public static String grade() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите оценку: ");
        String result = "";
        int command = scanner.nextInt();
         if (command == 1 || command == 2){
            result = "Неудовлетворительно";
        } else if (command == 3){
            result = "Удовлетворительно";
          } else if (command == 4){
            result = "Хорошо";
          } else if (command == 5) {
            result = "Отлично";
          } else {
            result = "Такой оценки нету";
          }
        return result;
      }



    }
