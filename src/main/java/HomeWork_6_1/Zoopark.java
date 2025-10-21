package HomeWork_6_1;

import practike_6.Transport;

public class Zoopark {
    public void work(Animal animal){
        animal.arrive();
    }
    public void printAnimalDetails(Animal animal) {
        System.out.println("Издает звуки: " + animal.getSound());
        System.out.println("Передвигается: " + animal.getDoes());
    }


}
