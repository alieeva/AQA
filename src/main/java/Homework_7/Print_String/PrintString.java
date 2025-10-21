package Homework_7.Print_String;

import java.util.LinkedList;

public class PrintString {
    private LinkedList<String> elements;

    public PrintString(){
        this.elements = new LinkedList<>();
    }
    public void addElements(String element){
        elements.add(element);
    }

    public void printElement(){
        System.out.println();
    }
}
