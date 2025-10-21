package HomeWork_6.Plant;

public class Cactus extends Plant{
    public Cactus(){
        super("много света, редкий полив");
    }
    @Override
    public void print(){
        System.out.print("Кактус - ");
        super.print();
    }
}
