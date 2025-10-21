package HomeWork_6.pet;
public class Cat extends Pet{
    public Cat(){
        super("Влажный корм", "Играть");
    }

    @Override
    public void get() {
        System.out.println("В доме завели кошку");
    }
}
