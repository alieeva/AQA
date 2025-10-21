package practike_7.user_monitor;

import java.util.HashSet;

public class UserMonitor {
    //хранение уникальный сессий

    private HashSet <String> sessins;

    public UserMonitor(){
        this.sessins = new HashSet<>();
    }

    public void addNewSession(String session){
        sessins.add(session);
    }

    //Доступ к сессии
    public HashSet<String> getSessions(){
        return this.sessins;
    }

    public void printSessions(){
        System.out.println("Все уникальные сессии:");
        sessins.forEach(System.out::println);
    }
}
