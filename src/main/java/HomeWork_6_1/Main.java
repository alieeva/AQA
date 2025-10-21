package HomeWork_6_1;

public class Main {
    public static void main(String[] args) {
        Animal bird = new Bird();
        Animal elephant = new Elephant();

        Zoopark zoopark = new Zoopark();

        zoopark.work(bird);
        zoopark.printAnimalDetails(bird);
        zoopark.work(elephant);
        zoopark.printAnimalDetails(elephant);
    }

}
