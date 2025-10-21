package HomeWork_6.Akva;

public class Main {
    public static void main(String[] args) {
      SeaCreature shark = new Shark();
      SeaCreature starFish = new StarFish();

      Aquarium aquarium = new Aquarium();

      shark.printAdd();
      aquarium.add(shark);

      starFish.printAdd();
      aquarium.add(starFish);

    }
}
