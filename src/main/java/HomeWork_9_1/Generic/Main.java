package HomeWork_9_1.Generic;

public class Main {
    public static void main(String[] args) {

        Box<String> stringBox = new Box<>();
        stringBox.set("Привет");
        System.out.println("stringBox хранит: " + stringBox.get());

        Box<Integer> integerBox = new Box<>();
        integerBox.set(32312);
        System.out.println("integerBox хранит: " + integerBox.get());

        Box<Double>doubleBox = new Box<>();
        doubleBox.set(232.2);
        System.out.println("doubleBox хранит: " + doubleBox.get());

    }
}
