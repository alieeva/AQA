package Homework_7.First_Last_element;

import java.util.LinkedList;

public class FirstLastElement {
    private LinkedList<String> elements;

    public FirstLastElement(){
        this.elements = new LinkedList<>();
    }

    public void addElements(String element){
        elements.add(element);
    }

    public String getFirstElement(){
        return elements.getFirst();
    }

    public String getLastElement(){
        return  elements.getLast();
    }

    public void printElement(){
        System.out.println(getFirstElement());
        System.out.println(getLastElement());
    }
   // public void printElement(){
     //   System.out.println(getFirstElement, getLastElement());
    //}
}
