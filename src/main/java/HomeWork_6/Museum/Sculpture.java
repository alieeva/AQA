package HomeWork_6.Museum;

public class Sculpture extends Exhibit {
    public Sculpture(){
        super("Скульптурный объект", "реставрация");
    }
    @Override
    public void print(){
        System.out.print("Скультура - ");
        super.print();
    }
}
