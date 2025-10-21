package HomeWork_6.restaurant;

public class Drink implements Dish{
    private int volume;

    public Drink(int volume){
        this.volume = volume;
    }
    public int getVolume() {
        return volume;
    }

    @Override
    public String getDescription() {
        return "Напиток объема " + volume + " мл";
    }
}
