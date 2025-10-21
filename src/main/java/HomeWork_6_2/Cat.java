package HomeWork_6_2;

public class Cat extends Pet{
    public Cat(){
        super("Влажный корм", "Играть");
    }

    @Override
    public void get() {
        System.out.println("В доме появилась кошка");
    }
}
