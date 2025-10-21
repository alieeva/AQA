package Homework;

public class Circle {
    double radius;

    Circle(double someRadius){
        this.radius = someRadius;
    }

    double getRadius (){
        return radius;
    }
    void setRadius(double newRadius){
        this.radius = newRadius;
    }
    public double calculateArea(){
        return Math.PI*(radius*radius);
    }
    public double calculateCircumference(){
        return Math.PI*radius;
    }

    void printCalculateArea(){
        System.out.println("Площадь окружности: " + calculateArea() );
    }
    void printCalculateCircumference(){
        System.out.println("Длина окружности: " +calculateCircumference());
    }
}
