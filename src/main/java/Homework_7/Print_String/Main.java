package Homework_7.Print_String;

public class Main {
    public static void main(String[] args) {
        PrintString printString = new PrintString();

        printString.addElements("кружка");
        printString.addElements("тарелка");
        printString.addElements("вилка");
        printString.addElements("ложка");
        printString.addElements("стакан");

        printString.printElement();
    }
}
