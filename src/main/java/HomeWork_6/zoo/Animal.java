package HomeWork_6.zoo;

public abstract class Animal {
    private String sound;
    private String make;

    public Animal(String sound,String make){
        this.make = make;
        this.sound = sound;
    }

    public String getMake() {
        return make;
    }

    public String getSound() {
        return sound;
    }
    public void printSound(){
        System.out.println(sound);
    }
    public void printMake(){
        System.out.println(make);
    }
    public abstract void arrive();
}
