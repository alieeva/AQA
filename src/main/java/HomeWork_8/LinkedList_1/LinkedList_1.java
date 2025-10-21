package HomeWork_8.LinkedList_1;

import java.util.LinkedList;

public class LinkedList_1 {
    private LinkedList<String> texts = new LinkedList<>();

    public void addText(String text){
        texts.add(text);
    }
    public void print() {
        System.out.println(texts);
    }

}
