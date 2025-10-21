package HomeWork_6.zoo;
public class Bird extends Animal{
    public Bird(){
        super("чирикает", "летает");
    }

    @Override
    public void arrive() {
       System.out.println("В зоопарке появилась птичка");
    }
}
