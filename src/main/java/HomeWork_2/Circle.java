package HomeWork_2;

public class Circle {
    double radius;

    Circle(double someRadius){
        this.radius = someRadius;
    }
    double getRadius(){
        return radius;
    }
    void setRadius(double newRadius){
        this.radius = newRadius;
    }
    public double calculateArea(){
        return Math.PI*(radius*radius);
    }
    public double calculateCircumference(){
        return Math.PI*radius*2;
    }
    void print(){
        System.out.println("Длина окружности = " + calculateCircumference() + ", Площадь окружности = " + calculateArea());
    }
}
