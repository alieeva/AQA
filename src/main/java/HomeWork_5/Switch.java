package HomeWork_5;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
       // System.out.print(dayOfWeek());
        //
        System.out.print(calculator());

    }


    public static String dayOfWeek() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int day = scanner.nextInt();
        String week = "";
        switch (day){
            case 1:
                week = "Понедельник";
                break;
            case 2:
                week = "Вторник";
                break;
            case 3:
                week = "Среда";
                break;
            case 4:
                week = "Четверг";
                break;
            case 5:
                week = "Пятница";
                break;
            case 6:
                week = "Суббота";
                break;
            case 7:
                week = "Воскресенье";
                break;
            default:
                week = "День недели несуществуют";
        }
        return week;
    }

   // public static void space(Planet planet){
     //   Scanner scanner = new Scanner(System.in);
      //  String namePlanet = scanner.nextLine();
        //System.out.print("Введите планету: ");
        //String description = "";
    // }
    //}

    public static int calculator(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int number1 = scanner.nextInt();

        System.out.print("Введите операцию: ");
        scanner.nextLine();
        String operation = scanner.nextLine();

        System.out.print("Введите второе число: ");
        int number2 = scanner.nextInt();
        int i = 0;
        switch (operation){
            case "*":
                i = number1 * number2;
                break;
            case "/":
                i = number1 % number2;
                break;
            case "+":
                i = number1 + number2;
                break;
            case "-":
                i = number1 - number2;
                break;
        }
        return i;
    }
}
