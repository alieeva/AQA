package HomeWork_6;

public class Zoopark {
    Animal animal;

    void addAnimal(Animal animal){
        this.animal = animal;
    }
    public Animal animal(){
        return animal;
    }
    public void ShowAnimal(){
        if (animal != null){
            animal.printDoes();
            animal.printSound();
        } else {
            System.out.println("В Зоопарке нет животных");
        }
    }


}
