package HomeWork_6.Akva;

public abstract class SeaCreature {
    private String move;

    public SeaCreature(String move){
        this.move = move;
    }

    public String getMove() {
        return move;
    }
    public void printMove(){
        System.out.println(move);
    }

    public abstract void printAdd();
}
