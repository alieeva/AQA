package HomeWork_6.Attraction;

public abstract class Attraction {
    private String info;
    private String maintain;

    public Attraction(String info, String maintain){
        this.info = info;
        this.maintain = maintain;
    }
    public void print(){
        System.out.println(info + " и требует  " + maintain );
    }
}
