package HomeWork_6;

import HomeWork_6.zoo.Animal;

public class Elephant extends Animal {
    public Elephant(){
        super("трубит", "ходит");
    }

    @Override
    public void arrive() {
        System.out.println("В зоопарке появился слон");
    }
}
