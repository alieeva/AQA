package HomeWork_6.zoo;

public class Zoo {
    public void work(Animal animal){
        animal.arrive();
    }
    public void printAnimalDetails(Animal animal){
        System.out.println("Издает звук: " + animal.getSound());
        System.out.println("Передвигается: " + animal.getMake());
    }

}
