package HomeWork_9_2.MyUnchecked;

public class Email {
    public void validateEmail(String email) throws InvalidEmailException {
        if(email == null || email.isEmpty()){
            throw new InvalidEmailException("Email не может быть пустым!");
        }if (!email.contains("@")||!email.contains(".")){
            throw new InvalidEmailException("Невалидный email: " + email);
        }
        System.out.println("Email корректный: " + email);
    }
}
