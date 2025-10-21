package HomeWork_9_1.My_Unchecked_Exception;

public class Email {
   public void validateEmail(String email){
       if (email == null || email.isEmpty()) {
           throw new InvalidEmailException("Email не может быть пустым!");
       } if (!email.contains("@") || !email.contains(".")) {
               throw  new InvalidEmailException("Невалидный email: " + email);
           }
       System.out.println("Email корректный: " + email);
       }
   }

