package HomeWork_4;

public class MathConstants {
    static final double PI = 3.14159;
    final double E = 2.71828;

    static double calculateArea(double radius){
        return  PI*(radius*radius);
    }

    static double calculateCircumference(double radius){
        return 2*PI*radius;
    }

    static void printcalculateArea(){
        System.out.println("Площадь круга: " + calculateArea(24));
    }
    static void printcalculateCircumference() {
        System.out.println("Длина окружности: " + calculateCircumference(15) );
    }


}
