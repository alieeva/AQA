package HomeWork_6.Farm_2;

public class Main {
    public static void main(String[] args) {
        FarmAnimal cow = new Cow();
        FarmAnimal chicken = new Chicken();

        Farm farm = new Farm();

        farm.setAnimal(chicken);
        farm.setAnimal(cow);
    }
}
