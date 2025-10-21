package HomeWork_6_1;

public class Bird extends Animal{
    public Bird(){
        super("чирикает","летает");
    }
    @Override
    public void arrive(){
        System.out.println("Птичка появился в зоопарке");
    }


}
