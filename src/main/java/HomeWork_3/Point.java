package HomeWork_3;

public class Point {
    int x;
    int y;

    Point(int someX, int someY){
        this.x = someX;
        this.y = someY;
    }
    int getX(){
        return x;
    }
    int getY(){
        return y;
    }
    void setX(int newX){
        this.x = newX;
    }
    void printInfo(){
        System.out.println("Координаты: х = "+ x + ", y = " +y);
    }
}
