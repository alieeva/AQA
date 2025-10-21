package HomeWork_4_1;

public class MathConstants {
   static final double PI = 3.14159;
    final double E = 2.71828;
    static double radius = 15;

    static double calculateArea(){
        return PI*(radius*radius);
    }
    static double calculateCircumference(){
        return 2*PI*radius;
    }
    void printcalculateArea(){
        System.out.println("Площадь круга = " +calculateArea() );
    }
    void printcalculateCircumference(){
        System.out.println("Длина окружности = " +calculateCircumference());
    }
}
