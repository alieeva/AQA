package HomeWork_8.ArrayDeque_1;

import java.util.ArrayDeque;

public class ArrayDeque_1 {
    private ArrayDeque<Integer> numbers = new ArrayDeque<>();

    public void addNumber(int a){
        numbers.add(a);
    }
    public void print(){
        System.out.println(numbers);
    }
}
