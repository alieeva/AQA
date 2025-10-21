package HomeWork_6.Plant;

public class Main {
    public static void main(String[] args) {
        Plant orchid = new Orhid();

        Plant cactus = new Cactus();
        BotanicalGarden botanicalGarden = new BotanicalGarden();

        botanicalGarden.setPlant(orchid);
        botanicalGarden.setPlant(cactus);
    }
}
