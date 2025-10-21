package HomeWork_6.pet;

public class Owner {
    public void have(Pet pet){
        pet.get();
    }

    public void printPetDetails(Pet pet){
        System.out.println("Питомец кушает: " + pet.getEat() + "! И с ним нужно: " +pet.getNeed());
    }
}
