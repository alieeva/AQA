package HomeWork_9_1.My_Checked_Exception;

public class User {
    public void validateAge(int age) throws InvalidAgeException{
      if (age < 0 || age > 150){
          throw new InvalidAgeException("Возраст должен быть от 0 до 150 лет. Введено: " + age);
      } else {
          System.out.println("Возраст корректный: " + age);
      }
    }
}
