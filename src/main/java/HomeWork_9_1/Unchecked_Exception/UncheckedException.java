package HomeWork_9_1.Unchecked_Exception;

public class UncheckedException {
    public void divide(int a, int b){
        try {
            int result = a / b;
            System.out.println("Результат деления: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: нельзя делить на ноль!");
        }
    }
}
