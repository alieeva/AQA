package HomeWork_8.TreeSet__1;

import java.util.TreeSet;

public class TreeSet_1 {
    private TreeSet <Integer> numbers = new TreeSet<>();

    public void addNumber(int N){
        numbers.add(N);
    }

    public void print(){
        System.out.println(numbers);
    }
}
