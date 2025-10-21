package HomeWork_6.restaurant;

public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();

        menu.addDish(new HotDish(70));
        menu.addDish(new Drink(300));

        menu.printMenu();
    }
}
