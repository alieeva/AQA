package HomeWork_8.LinkedList_2;

import java.util.LinkedList;

public class LinkedList_2 {
    private LinkedList<String> tasks= new LinkedList<>();
    public void addTask(String task){
        tasks.add(task);
    }

    public void taskQueue(){
        while (!tasks.isEmpty()){
            String tasssk = tasks.poll();
            System.out.println("Выполняется: " + tasssk);
        }

        System.out.println("Все задачи выполнены!");
    }
}
