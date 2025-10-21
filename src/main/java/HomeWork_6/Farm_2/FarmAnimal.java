package HomeWork_6.Farm_2;

public abstract class FarmAnimal implements Farmable {
    private String feed;
    private  String care;
    private String produce;

    public FarmAnimal(String feed, String care, String produce){
        this.care = care;
        this.feed = feed;
        this.produce = produce;
    }

    @Override
    public void print(){
        System.out.println(care + ", " + feed + " и " + produce);
    }
}
