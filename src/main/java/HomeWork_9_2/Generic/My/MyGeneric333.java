package HomeWork_9_2.Generic.My;

public class MyGeneric333 {
        public static <T> void printArray(T[] array) {
            for (T element : array) {
                System.out.println(element);
            }
        }


        public static void main(String[] args) {
            String[] words = {"Привет", "как дела?", "как погода?"};
            System.out.println("Массив строк: ");
            printArray(words);

            Integer[] number = {1, 345, 12112, 1212, 1545};
            System.out.println("Массив чисел: ");
            printArray(number);
        }

    }

