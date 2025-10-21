package HomeWork_6.Attraction;

public class Main {
    public static void main(String[] args) {
        Attraction carousel = new Carousel();
        Attraction rollerCoaster = new RollerCoaster();

        AmusementPark amusementPark = new AmusementPark();

        amusementPark.setAttraction(carousel);
        amusementPark.setAttraction(rollerCoaster);
    }
}
