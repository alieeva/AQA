package Homework_7.LinkedHashSet;

import java.util.LinkedHashSet;

public class LinkedHashSetAnimal {
    private LinkedHashSet<String> animals;

    public LinkedHashSetAnimal(){
        this.animals = new LinkedHashSet<>();
    }
    public void addAnimal(String animal){
        animals.add(animal);
    }
    public void printAnimal(){
        System.out.println(animals);
    }
}
