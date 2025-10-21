package HomeWork_2;

public class Teacher {
    String name;
    String subject;

    Teacher(String someName,String someSubject){
        this.name = someName;
        this.subject = someSubject;
    }
    String getName(){
        return name;
    }
    String getSubject(){
        return subject;
    }
    void setName(String newName){
        this.name = newName;
    }

    void setSubject(String newSubject){
        this.subject = newSubject;
    }
    void print(){
        System.out.println("Учитель: " + name + ", Предмет: " + subject);
    }
}
