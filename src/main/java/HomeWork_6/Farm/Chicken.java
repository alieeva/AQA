package HomeWork_6.Farm;


public class Chicken extends FarmAnimal {
    public String animal;
 public  Chicken(){
     super("ест зерно", "нуждается в кормушке", "дает яица");
}
    @Override
    public void print() {
        System.out.print("Курица ");
        super.print();
    }

}
