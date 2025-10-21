package HomeWork_6.Attraction;

public class RollerCoaster extends Attraction{
    public RollerCoaster(){
        super("острые ощущения ", "проверка безопасности");
    }
    @Override
    public void print(){
        System.out.print("Американские горки - ");
        super.print();
    }
}
