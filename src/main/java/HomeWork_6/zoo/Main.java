package HomeWork_6.zoo;

import HomeWork_6.Elephant;
import HomeWork_6.Zoopark;

public class Main {
    public static void main(String[] args) {
        Animal bird = new Bird();
        Animal elephant = new Elephant();

        Zoo zoo = new Zoo();

        zoo.work(bird);
        zoo.printAnimalDetails(bird);

        zoo.work(elephant);
        zoo.printAnimalDetails(elephant);
    }
}
