package HomeWork_8_2.TreeMAp_1;

import java.util.Map;
import java.util.TreeMap;

public class TreeMap_1 {
    private TreeMap<String, Integer> person = new TreeMap<>();

    public void addPerson(String name, int point){
        person.put(name,point);
    }
    public void print(){
        for (Map.Entry<String,Integer> entry: person.entrySet()){
            System.out.println(entry.getKey()+ " -> " + entry.getValue());
        }
    }
}
