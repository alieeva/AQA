package HomeWork_6.Farm;

public abstract class FarmAnimal implements Farmable {
    private String feed;
    private String care;
    private String produce;

    public FarmAnimal(String feed, String care, String produce) {
        this.feed = feed;
        this.care = care;
        this.produce = produce;
    }

    @Override
    public void print() {
        System.out.println(" " + feed + ", " +care + " и " + produce);
    }


}

