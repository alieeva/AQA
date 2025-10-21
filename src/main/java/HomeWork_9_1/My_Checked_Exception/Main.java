package HomeWork_9_1.My_Checked_Exception;

public class Main {
    public static void main(String[] args) {
        User user = new User();

        try {
            user.validateAge(14);
            user.validateAge(-1);
        } catch (InvalidAgeException e){
            System.out.println("Ошибка проверки возраста: " + e.getMessage());
        }
        System.out.println("Программа завершена.");
    }
}
