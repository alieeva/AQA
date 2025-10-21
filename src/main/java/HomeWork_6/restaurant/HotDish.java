package HomeWork_6.restaurant;

public class HotDish implements Dish{
    private int temperuature;

    public HotDish(int temperuature){
        this.temperuature = temperuature;
    }

    public int getTemperuature() {
        return temperuature;
    }

    @Override
    public String getDescription() {
        return "Горячее блюдо с температурой " + temperuature + "t";
    }

}
