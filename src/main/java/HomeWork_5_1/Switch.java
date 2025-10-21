package HomeWork_5_1;

import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
       // System.out.print(weekDay());
       // System.out.print(sale(12));
        //System.out.print(grade(56));
        //System.out.print(doing(Command.STOP));
        System.out.print(calculate());

    }




    public static String weekDay(){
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
            default: week = "Дня недели не существует";
        }
        return week;
    }

    public static String sale(int day){
        String result = "Цена билета 300 рублей";
        switch (day){
            case 1:
                result = "Цена билета 300 рублей";
                break;
            case 2:
                result = "Цена билета 300 рублей";
                break;
            case 3:
                result = "Цена билета 300 рублей";
                break;
            case 4:
                result = "Цена билета 300 рублей";
                break;
            case 5:
                result = "Цена билета 300 рублей";
                break;
            case 6:
                result = "Цена билета 450 рублей";
                break;
            case 7:
                result = "Цена билета 450 рублей";
                break;
            default: result = "Дня недели не существует";
        }
        return result;
    }

    public static String grade(int number){
        String americanGrade = "";
        switch (number/10){
            case 9:
                americanGrade = "A";
                break;
            case 8:
                americanGrade = "B";
                break;
            case 7:
                americanGrade = "C";
                break;
            case 6:
                americanGrade = "D";
                break;
            default:
                americanGrade = "F";
                break;
        }
        return americanGrade;
    }

    public static String doing(Command command){
        String ab = "";
        switch (command){
            case START: ab = "Включи телевизор";
            break;
            case STOP: ab = "Выключи телезиор";
            break;
            case STATUS: ab = "Покажи программу телевидения";
            break;
            case RESTART: ab = "Включи фильм заново";
            break;
        }
        return ab;
    }
    public static int  calculate(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int number1  = scanner.nextInt();

        System.out.print("Введите операцию: ");
        scanner.nextLine();
        String operation  = scanner.nextLine();

        System.out.print("Введите второе число: ");
        int number2  = scanner.nextInt();
        int i = 0;
        switch (operation){
            case "*":
                i = number1 * number2;
                break;
            case "+":
                i = number1 + number2;
                break;
            case "/":
                i = number1 % number2;
                break;
            case "-":
                i = number1 - number2;
                break;
        }
        return i;
    }
}
