package HomeWork_6.pet;

public class Main {
    public static void main(String[] args) {
        Pet cat = new Cat();
        Pet dog = new Dog();

        Owner owner = new Owner();

        owner.have(cat);
        owner.printPetDetails(cat);

        owner.have(dog);
        owner.printPetDetails(dog);
    }
}
