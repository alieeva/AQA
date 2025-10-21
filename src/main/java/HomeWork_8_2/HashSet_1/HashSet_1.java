package HomeWork_8_2.HashSet_1;

import java.util.HashSet;

public class HashSet_1 {
    private HashSet<Integer> numbers = new HashSet<>();

    public void addNumber(int b){
        numbers.add(b);
    }
    public void print(){
        System.out.println(numbers);
    }
}
