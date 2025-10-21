package HomeWork_6_1;

public class Elephant extends Animal{
    public Elephant(){
        super("трубит","ходит");
    }
    @Override
    public void arrive() {
        System.out.println("Слон появился в зоопарке");
    }
}
