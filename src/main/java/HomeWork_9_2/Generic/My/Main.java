package HomeWork_9_2.Generic.My;

public class Main {
    public static void main(String[] args) {

        Pair<String,Integer> pair1 = new Pair<>("Возраст", 27);
        System.out.println("Пара 1 : " + pair1);

        Pair<Integer,Boolean> pair2 = new Pair<>(100, true);
        System.out.println("Пара 2: " + pair2);

        pair1.setFirst("Дата рождения: ");
        pair1.setSecond(1998);

        System.out.println("обновленная пара " + pair1);



    }

}
