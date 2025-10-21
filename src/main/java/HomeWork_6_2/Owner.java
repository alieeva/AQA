package HomeWork_6_2;

public class Owner {
    public void selection(Pet pet){
        pet.get();
    }
    public void printCare(Pet pet){
        System.out.println("Питомец кушает: " + pet.getEat());
        System.out.println("С питомцем нужно: " + pet.getNeed());
    }
}
