package HomeWork_6_2;

public abstract class Pet {
    private String eat;
    private  String need;

    Pet(String eat,String need){
        this.eat = eat;
        this.need = need;
    }

    public String getNeed() {
        return need;
    }

    public String getEat() {
        return eat;
    }
    public void printEat(){
        System.out.println(eat);
    }
    public void printNeed(){
        System.out.println(need);
    }
    public abstract void get();
}
