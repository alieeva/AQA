public class MathOperations {

    public static void main(String[]args){

        int add1 = add(5,3);
            System.out.println("Возвращает сумму двух числе " +add1);
            int subtract1 = subtract(195,37);
            System.out.println("Возвращает разность двух чисел " +subtract1);
            int multiply1 =multiply(8,3);
            System.out.println("Возвращает произведение двух чисел " +multiply1);
            double divide1 = divide(134,35);
            System.out.println("Возвращает результат деления " + divide1);
            int findMax1 = findMax(13,123);
            System.out.println("Возвращает большее число " + findMax1);
            int difference1 = difference(132,847);
            System.out.println("Возвращает разницу чисел " + difference1);
            int squareArea1 = squareArea(3);
            System.out.println("Возвращает площадь квадрата " +squareArea1);
            int squarePerimeter1 = squarePerimeter(6);
            System.out.println("Возвращает периметр квадрата " +squarePerimeter1);
            double convertSecondsToMinutes1 = convertSecondsToMinutes(198);
            System.out.println("Возвращает кол-во минут " +convertSecondsToMinutes1);
            double averageSpeed1 = averageSpeed(14530,334);
            System.out.println("Средняя скорость = " +averageSpeed1);
            double findHypotenuse1 = findHypotenuse(5,8);
            System.out.println("Возвращает гипотенузу " +findHypotenuse1);
            double circleCircumference1 = circleCircumference(5);
            System.out.println("Возвращает длину окружности " +circleCircumference1);
            double calculatePercentage1 = calculatePercentage(2334,139);
            System.out.println("Возвращает процент " +calculatePercentage1);
            double celsiusToFahrenheit1 = celsiusToFahrenheit(36.6);
            System.out.println("Возвращаеи температуру в Фаренгейтах " +celsiusToFahrenheit1);
            double fahrenheitToCelsius1 = fahrenheitToCelsius(97.88);
            System.out.println("Возвращаеи температуру в Цельсиях " +fahrenheitToCelsius1);



    }
    public static int add(int x, int y){
        return x+y;
    }
    public static int subtract(int x,int y){
        return x-y;
    }
    public static int multiply(int x,int y){
        return x*y;
    }
    public static double divide(double x,double y){
        return x/y;
    }

    public static int findMax(int a, int b){
        return Math.max(a,b);
    }

    public static int difference(int x, int y){
        return Math.abs(x-y);
    }
    public static int squareArea(int side){
        return side*side;
    }

    public static int squarePerimeter(int side){
        return 4*side;
    }
    public static double convertSecondsToMinutes(double seconds){
        return seconds/60;
    }
    public static double averageSpeed(double distance, double time){
        return distance/time;
    }
    public static double findHypotenuse(double a, double b){
        return Math.sqrt(a*a+b*b);
    }

    public static double circleCircumference(double radius){
        return Math.PI*2*radius;
    }
    public static double calculatePercentage(double total, double part){
        return (part/total)*100;
    }
    public static double celsiusToFahrenheit(double celsius){
        return celsius*9/5+32;
    }
    public static double fahrenheitToCelsius(double fahrenheit){
        return (fahrenheit-32)*5/9;
    }

}

