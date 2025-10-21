package HomeWork_8_2.LinkedList_1;

import java.util.LinkedList;

public class LinkedList_1 {
    private LinkedList<String> texts = new LinkedList<>();

    public void addTexts(String a){
        texts.add(a);
    }
    public void print(){
        System.out.println(texts);
    }
}
