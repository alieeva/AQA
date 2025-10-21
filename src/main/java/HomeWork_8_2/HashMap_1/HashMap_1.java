package HomeWork_8_2.HashMap_1;

import java.util.HashMap;

public class HashMap_1 {
    private HashMap<String, Integer> people = new HashMap<>();

    public void addPeople(String name, Integer years){
        people.put(name,years);
    }

    public void print(){
        System.out.println(people);
    }
    String name1 = "Иван";
    public void search(){
        if (people.containsKey(name1)){
            System.out.println("Найден: " + name1 + ", возраст = " + people.get(name1) );
        }
        else {
            System.out.println("Не найдено: " + name1);
        }
    }
}
