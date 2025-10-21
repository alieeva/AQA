package HomeWork_6.Plant;

public abstract class Plant {
    private String care;

    public Plant(String care){
        this.care = care;
    }
    public void print(){
        System.out.println(care);
    }
}
