package HomeWork_6.Farm_2;

public class Cow extends FarmAnimal{
    public Cow(){
        super("ест траву", "нуждается в выпасе", "дает молоко");
    }

    @Override
    public void print(){
        System.out.print("Корова ");
        super.print();
    }

}
