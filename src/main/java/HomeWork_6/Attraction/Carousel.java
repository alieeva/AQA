package HomeWork_6.Attraction;

public class Carousel extends Attraction{
    public Carousel(){
        super("спокойный аттракцион", "тех. обслуживание");
    }
    @Override
    public void print(){
        System.out.print("Карусель - ");
        super.print();
    }
}
