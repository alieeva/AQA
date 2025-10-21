package HomeWork_8_2.LinkedHashSet_1;

import java.util.LinkedHashSet;

public class LinkedHashSet_1 {
    private LinkedHashSet<String> texts = new LinkedHashSet<>();

    public void addTexts (String abc){
        texts.add(abc);
    }

    public void print(){
        System.out.println(texts);
    }
}
