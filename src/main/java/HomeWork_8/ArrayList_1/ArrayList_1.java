package HomeWork_8.ArrayList_1;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_1 {
    private   ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        // создаём список из 5 чисел

        // добавляем ещё одно число в конец
       public void addNumber(int N){
           numbers.add(N);
       }

        // выводим весь список
        public void print(){
            System.out.println(numbers);
        }
    }



