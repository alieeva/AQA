package HomeWork_9_2.MyChecked;

public class Main {
    public static void main(String[] args) {
        User user = new User();

        try {
            user.validateAge(29);
            user.validateAge(189);
        } catch (InvalidAgeException e){
            System.out.println("Ошибка возраста: " +e.getMessage() );
        }
    System.out.println("Программа завершена");
    }
}
