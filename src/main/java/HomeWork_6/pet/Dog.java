package HomeWork_6.pet;
public class Dog extends Pet{
    public Dog(){
        super("Сухой корм","Гулять");
    }

    @Override
    public void get() {
        System.out.println("В доме завели собаку");
    }
}
