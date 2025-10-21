package HomeWork_9_1.Generic.Generic_3;

public class Main {
    public static void main(String[] args) {

        Pair<String, Integer> pair1 = new Pair<>("Возраст", 26);
        System.out.println("Пара 1: " + pair1);

        // Создаём пару: число и логическое значение
        Pair<Integer, Boolean> pair2 = new Pair<>(100, true);
        System.out.println("Пара 2: " + pair2);

        // Используем геттеры и сеттеры
        pair1.setFirst("Новый возраст");
        pair1.setSecond(27);

        System.out.println("Обновлённая пара 1: " + pair1);

        // Получаем отдельные значения
        String key = pair1.getFirst();
        Integer value = pair1.getSecond();
        System.out.println("Ключ: " + key + ", Значение: " + value);
    }
}
