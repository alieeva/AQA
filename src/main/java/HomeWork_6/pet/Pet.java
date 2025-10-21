package HomeWork_6.pet;

public abstract class Pet {
    private String eat;
    public String need;

    public Pet(String eat,String need){
        this.eat = eat;
        this.need = need;
    }

    public String getEat() {
        return eat;
    }

    public String getNeed() {
        return need;
    }
    public void printEat(){
        System.out.println(eat);
    }
    public void printNeed(){
        System.out.println(need);
    }

    public abstract void get();
}
