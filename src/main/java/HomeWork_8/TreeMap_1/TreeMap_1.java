package HomeWork_8.TreeMap_1;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeMap_1 {
    private TreeMap<String,Integer> people = new TreeMap<>();

    public void addPeople(String name, int point){
        people.put(name,point);
    }
    public void print(){
        for (Map.Entry<String, Integer> entry : people.entrySet()){
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
