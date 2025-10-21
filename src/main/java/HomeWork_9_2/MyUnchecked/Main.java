package HomeWork_9_2.MyUnchecked;

public class Main {
    public static void main(String[] args) throws InvalidEmailException {
        Email email = new Email();

        email.validateEmail("emina@mail.ru");

        email.validateEmail("emina@mailru");

    }
}
