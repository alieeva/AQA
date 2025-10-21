package Homework_7.LinkedHashSet;

public class Main {
    public static void main(String[] args) {
        LinkedHashSetAnimal linkedHashSetAnimal = new LinkedHashSetAnimal();

        linkedHashSetAnimal.addAnimal("кошка");
        linkedHashSetAnimal.addAnimal("попугай");
        linkedHashSetAnimal.addAnimal("корова");
        linkedHashSetAnimal.addAnimal("слон");
        linkedHashSetAnimal.addAnimal("обезьяна");

        linkedHashSetAnimal.printAnimal();
    }
}
