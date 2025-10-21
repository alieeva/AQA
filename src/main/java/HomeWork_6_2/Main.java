package HomeWork_6_2;

public class Main {
    public static void main(String[] args) {
        Pet cat = new Cat();
        Pet dog = new Dog();

        Owner owner = new Owner();

        owner.selection(cat);
        owner.printCare(cat);

        owner.selection(dog);
        owner.printCare(dog);
    }
}
