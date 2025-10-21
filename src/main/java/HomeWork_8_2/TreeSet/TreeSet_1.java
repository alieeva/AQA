package HomeWork_8_2.TreeSet;

import java.util.TreeSet;

public class TreeSet_1 {
    private TreeSet<Integer> numbers = new TreeSet<>();

    public void addNumber(int a){
        numbers.add(a);
    }
    public void print(){
        System.out.println(numbers);
    }
}
