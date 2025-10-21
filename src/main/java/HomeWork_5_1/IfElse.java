package HomeWork_5_1;

import java.util.Scanner;

public class IfElse {
    public static void main(String[] args) {
        //System.out.println(checkNumbers());
        //System.out.println("Наибольшее число: " + maxAB(3, 1));
        //System.out.println(grade());
        //System.out.print(checkNumber(53));
        //System.out.print(discont(69));
        System.out.print(resultTest(40));
    }


    public static String checkNumbers() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");

        int command = scanner.nextInt();
        String result = "";

        if (command > 0) {
            result = "Число положительное";
        } else if (command < 0) {
            result = "Число отрицательное";
        } else {
            result = "Число равно нулю";
        }
        return result;
    }

    public static int maxAB(int a, int b) {
        int maxAB = a;
        if (b > a) {
            maxAB = b;
        } else {
            maxAB = a;
        }
        return maxAB;
    }

    public static String grade(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите оценку: ");

        int coomand = scanner.nextInt();
        String result = "";

        if (coomand == 2 || coomand == 1){
            result = "Неудовлетворительно";
        } else if (coomand == 3 ){
            result = "Удовлетворительно";
        } else if (coomand == 4){
            result = "Хорошо";
        } else  if(coomand == 5){
            result = "Отлично";
        } else {
            result = "Такой оценки не сущесвтует";
        }
        return result;
    }
    public static String checkNumber(int number){
        String result = "Нечетное";
        if (number % 2 == 0){
            result = "Четное";
        } else {
            result = "Нечетное";
        }
        return result;

    }
    public static String discont(int year){
        String result = "";
        if (year < 18){
            result = "Скидка 25%";
        } else if (year > 65){
            result = "Скидка 30%";
        } else {
            result = "Нет скидки";
        }
        return result;
    }

    public static String resultTest(int x){
        String result = "";
        if (x > 90){
            result = "Отлично";
        } else if (x < 90 && x >= 75){
            result = "Хорошо";
        } else if (x > 60 && x <= 74){
            result = "Удовлетворительно";
        }else {
            result = "Неудовлетворительно";
        }
        return result;
    }


}
