package HomeWork_6.Farm;

public class Main {
    public static void main(String[] args) {
        FarmAnimal chicken = new Chicken();

        FarmAnimal cow = new Cow();

        Farm farm = new Farm();

        farm.setAnimal(chicken);
        farm.setAnimal(cow);

    }
}
