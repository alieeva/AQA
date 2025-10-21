package Homework_7.First_Last_element;

public class Main {
    public static void main(String[] args) {
        FirstLastElement firstLastElement = new FirstLastElement();

        firstLastElement.addElements("телефон");
        firstLastElement.addElements("телевизор");
        firstLastElement.addElements("плеер");
        firstLastElement.addElements("компьютер");

        firstLastElement.printElement();
    }
}
