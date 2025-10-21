package HomeWork_8.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.TreeSet;

public class LinkedHashSet_1 {
    private LinkedHashSet<String> texts = new LinkedHashSet<>();

    public void addText(String abc){
        texts.add(abc);
    }
    public void print(){
        System.out.println(texts);
    }

}
