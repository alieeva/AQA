package HomeWork_6;

public class Main {
    public static void main(String[] args) {
        Zoopark zoopark = new Zoopark();
        zoopark.addAnimal(new Animal.Bird());
        zoopark.ShowAnimal();
        zoopark.addAnimal(new Animal.Wolf());
        zoopark.ShowAnimal();
    }
}
