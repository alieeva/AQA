package HomeWork_6.Plant;

public class Orhid extends Plant{
    public Orhid(){
        super("высокая влажность и тень");
    }

    @Override
    public void print(){
        System.out.print("Орхидея - ");
        super.print();
    }
}
