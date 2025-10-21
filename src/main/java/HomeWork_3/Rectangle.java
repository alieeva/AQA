package HomeWork_3;

public class Rectangle {
    int width;
    int height;

    Rectangle(int someWidth, int someHeight){
        this.width = someWidth;
        this.height = someHeight;
    }

    int getWidth(){
        return width;
    }
    int getHeight(){
        return height;
    }

    void setWidth(int newWidnt){
        this.width = newWidnt;
    }

    public int calculateArea(){
        return width*height;
    }

    void print(){
        System.out.println("Площадь прямоугольника = " + calculateArea());
    }




}
