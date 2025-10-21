package HomeWork_8_2.PriorityQueue_1;

import java.util.PriorityQueue;

public class PriorityQueue_1 {
    private PriorityQueue<Integer> numbers = new PriorityQueue<>();

    public void addNumber(int a){
        numbers.add(a);
    }
    public void print(){
        System.out.println("Числа в порядке удаления: ");
        while (!numbers.isEmpty()){
            System.out.println(numbers.poll());
        }
    }
}
