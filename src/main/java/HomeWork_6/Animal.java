package HomeWork_6;

public class Animal {
    String sound;
    String does;

    public Animal(String someSound,String someDoes){
        this.does = someDoes;
        this.sound = someSound;
    }
    public void printSound(){
        System.out.println(sound);
    }
    public void printDoes(){
        System.out.println(does);
    }

   public static class Bird extends Animal{
        public Bird(){
            super("Попугай умеет говорить", "Попугай может летать");
        }
    }
    public static class Wolf extends Animal{
        public Wolf(){
            super("Волк воет на луну", "Волк ходит на 4 лапах");
        }
    }


}
