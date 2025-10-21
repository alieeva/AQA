package HomeWork_6_2;

public class Dog extends Pet{
    public Dog(){
        super("Сухой корм", "Гулять");
    }

    @Override
    public void get() {
        System.out.println("В доме появилась собака");
    }
}
