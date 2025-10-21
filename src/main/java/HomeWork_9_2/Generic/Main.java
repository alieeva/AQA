package HomeWork_9_2.Generic;

public class Main {
    public static void main(String[] args) {
        Box<String>stringBox = new Box<>();
        stringBox.setValue("Привет");
        System.out.println("stringBox хранит: " + stringBox.getValue());

        Box<Integer> integerBox = new Box<>();
        integerBox.setValue(12312312);
        System.out.println("integerBox хранит: " +integerBox.getValue());
    }
}
