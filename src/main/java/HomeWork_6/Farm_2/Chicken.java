package HomeWork_6.Farm_2;

public class Chicken extends FarmAnimal{
    public Chicken(){
        super("ест зерно", "нуждается в кормушке", "дает яица");
    }
    @Override
    public void print(){
        System.out.print("Курица ");
        super.print();
    }
}
