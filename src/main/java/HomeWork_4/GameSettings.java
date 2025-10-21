package HomeWork_4;

public class GameSettings {
    static int maxPlayers = 15;
    final String gameName;
    int currentPlayers;

    GameSettings(String someGameName, int someCurrentPlayers){
        this.gameName = someGameName;
        this.currentPlayers = someCurrentPlayers;
    }
    static int setMaxPlayers(int newMax){
        return maxPlayers = newMax;
    }
    public int addPlayer(){
        return currentPlayers++;
    }

    void printGameStatus(){
        System.out.println("Название игры: " + gameName + ", Текущее кол-во игроков: " + addPlayer() + ", Максимальное кол-во игроков: " +maxPlayers );

    }

}
