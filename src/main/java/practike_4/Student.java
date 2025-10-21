package practike_4;

public class Student {
   final static int MAX_YEARS = 11;
    static int studentCount;

    static {
        studentCount = 0;
    }
    int age;
    String name;

    Student(int someAge, String someName){
        this.age =someAge;
        this.name = someName;
        studentCount++; //инкемент,увеличения значения на 1
    }

      static void printmaxYears(){
        System.out.println(MAX_YEARS);
    }

}
