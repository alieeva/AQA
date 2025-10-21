package HomeWork_6.Museum;

public abstract class Exhibit {
    private String describe;
    private String preserve;

    public Exhibit(String describe, String preserve){
        this.describe = describe;
        this.preserve = preserve;
    }

    public void print(){
        System.out.println(describe + " и нуждается " + preserve);
    }
}
