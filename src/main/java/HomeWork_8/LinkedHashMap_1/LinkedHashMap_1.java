package HomeWork_8.LinkedHashMap_1;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMap_1 {
    private LinkedHashMap<String, Integer> element = new LinkedHashMap<>();

    public void addElement(String name, Integer old){
        element.put(name, old);
    }
    public void print(){
       for (Map.Entry<String, Integer> entry : element.entrySet()) {
        System.out.println(entry.getKey() + " -> " + entry.getValue());
    }
}
}
