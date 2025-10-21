package HomeWork_6.Museum;

public class Manuscript extends Exhibit {
    public Manuscript(){
        super("Древний текст", "контролируемая влажность");
    }

    @Override
    public void print(){
        System.out.print("Манускрипт - ");
        super.print();
    }
}
