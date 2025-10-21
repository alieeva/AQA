package HomeWork_5_1;

import java.util.Scanner;

public class For {
    public static void main(String[] args) {
        //number1to100();
        //sum();
        //multiply();
        //System.out.println(iziNumber(13));
        number1to10();
    }


    public static void number1to100() {
        for (int i = 1; i < 100; i++) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
        }
    }
    public static void sum(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число n: ");
        int n = scanner.nextInt();
        int sumN = 0;
        for (int i = 1; i <= n; i++){
            sumN += i;
        }
        System.out.println(sumN);
    }

    public static void multiply(){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int x = scanner.nextInt();
        int table = 0;
        for (int i = 1; i <= 10; i++){
            table = i * x;
            System.out.println(table);
        }
    }
    public static boolean iziNumber(int number){
        boolean isSimple = true;
        for (int i = 2; i <= number - 1 ; i++){
            if (number % i == 0){
                isSimple = false;
                break;
            }
        }
        return isSimple;
    }
    public static void number1to10(){
        for (int i = 1; i <=10; i++){
            System.out.println(i);
        }

    }

}
