package HomeWork_8_2.LinkedHashMap_1;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

public class LinkedHashMap_1 {
    private LinkedHashMap<String, Integer> element = new LinkedHashMap<>();

    public void addElement(String name, int years){
        element.put(name, years);
    }
    public void print(){
        for (Map.Entry<String,Integer> entry : element.entrySet()){
            System.out.println(entry.getKey()+ " -> " + entry.getValue());
        }
    }
}
