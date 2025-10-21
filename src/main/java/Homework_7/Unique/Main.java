package Homework_7.Unique;

public class Main {
    public static void main(String[] args) {
        UniqueString uniqueString = new UniqueString();

        uniqueString.addString("Кошка");
        uniqueString.addString("Кошка");
        uniqueString.addString("Собака");
        uniqueString.addString("Попугай");
        uniqueString.addString("Собака");

        uniqueString.printString();

    }
}
