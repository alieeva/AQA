package HomeWork_4_1;

public class GameSettings {
    static int maxPlayers = 12;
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
        System.out.println("Название игры: " + gameName + ", Текущее количество игроков: " + currentPlayers + ", Максимальнок количество игроков " + maxPlayers);
    }

}
