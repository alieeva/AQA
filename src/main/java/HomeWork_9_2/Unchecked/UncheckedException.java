package HomeWork_9_2.Unchecked;

public class UncheckedException {
    public void divide(int a, int b){
        try {
            int result = a/b;
            System.out.println("Результат деления: " + result);
        } catch (ArithmeticException e){
            System.out.println("Нельзя делить на ноль! Ошибка!");
        }
    }
}
