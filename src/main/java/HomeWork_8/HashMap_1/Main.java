package HomeWork_8.HashMap_1;

public class Main {
    public static void main(String[] args) {
        HashMap_1 hashMap_1 = new HashMap_1();
        hashMap_1.addPeople("Коля", 18);
        hashMap_1.addPeople("Петр", 29);
        hashMap_1.addPeople("Иван", 34);
        hashMap_1.addPeople("Марина", 27);
        hashMap_1.print();
        hashMap_1.search();
    }
}
