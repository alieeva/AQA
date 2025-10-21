package Homework;

public class StudentGroup {
    String groupName;
    int studentCount;

    StudentGroup(String someGroupName, int someStudentCount){
        this.groupName = someGroupName;
        this.studentCount = someStudentCount;
    }
    String getGroupName(){
        return  groupName;
    }
    int getStudentCount(){
        return studentCount;
    }
    void setStudentCount(int newStudentCount){
        this.studentCount = newStudentCount;
    }

    void print(){
        System.out.println("Группа: " + groupName + ", Количество студентов: " + studentCount);
    }
}
