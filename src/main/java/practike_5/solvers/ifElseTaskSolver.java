package practike_5.solvers;

public class ifElseTaskSolver {
    public static void main(String[] args) {
        //Проверка метода четности
        System.out.println(checkParity(4));
        //System.out.println(ifElseTaskSolver.checkParity(7));

        //проверка метода определения возраста
        System.out.println(checkAge(4));
        System.out.println(checkAge(21));
        System.out.println(checkAge(71));

        //Проверка метода по нахожденитю max среди 3 чисел
        System.out.println(checkMax(3,7,5));
    }



    /**
     * метод для проверки четности числа number
     * @param number
     * @return
     */
    public static String checkParity(int number){
        //if - else
        //number % 2 == 0 -> Четное
        //number % 2 == 1-> Нечетное
        //В методе должен быть один return
        String parity = "Нечетное";
        if(number % 2 == 0) {
            parity = "Четное";
        }
            return parity;
    }

    public static String checkAge(int age){
        String ageDescription = "";
        if (age < 18){
            ageDescription = "Несовершеннолетний";
        }
        if (age >= 18 && age <= 60){
            ageDescription = "Взрослый";
        }
        if (age >60){
            ageDescription = "Пожилой";
        }
        return ageDescription;
    }

    public static int checkMax(int a, int b, int c){
        int maxAB = b;
        if (a >b ){
            maxAB = a;
        }
        int max = maxAB;
        if (c > maxAB){
            max = c;
        }
        return max;
    }

}
