package practike_7.user_monitor;

public class Main {
    public static void main(String[] args) {
        UserMonitor userMonitor = new UserMonitor();

        userMonitor.addNewSession("126");
        userMonitor.addNewSession("126");
        userMonitor.addNewSession("33");
        userMonitor.addNewSession("33");
        userMonitor.addNewSession("33");
        userMonitor.addNewSession("33");
        userMonitor.addNewSession("126");
        userMonitor.addNewSession("126");
        userMonitor.addNewSession("126");

        userMonitor.printSessions();
    }
}
