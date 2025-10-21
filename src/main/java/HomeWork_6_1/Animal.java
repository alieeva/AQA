package HomeWork_6_1;

public abstract class Animal {
    private String sound;
    private String does;

    Animal(String someSound,String someDoes){
        this.sound = someSound;
        this.does = someDoes;
    }

    public String getDoes() {
        return does;
    }

    public String getSound() {
        return sound;
    }

    public void printSound(){
        System.out.println(sound);
    }
    public void printDoes(){
        System.out.println(does);
    }

    public abstract void arrive();
}
