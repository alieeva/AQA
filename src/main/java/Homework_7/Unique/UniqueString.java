package Homework_7.Unique;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UniqueString {
    private  HashSet<String> unique;

    public UniqueString(){
        this.unique = new HashSet<>();
    }

    public void addString(String world){
        unique.add(world);
    }

    public void printString(){
        System.out.println("Уникальные слова: " + unique);
    }

}




