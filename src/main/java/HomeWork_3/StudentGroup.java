package HomeWork_3;

public class StudentGroup {
    String groupName;
    int studentCount;

    StudentGroup(String someGroupName, int someStudentCount){
        this.groupName = someGroupName;
        this.studentCount = someStudentCount;
    }
    String getGroupName(){
        return groupName;
    }
    int getStudentCount(){
        return studentCount;
    }
    void setGroupName(String newGroupName){
        this.groupName = newGroupName;
    }

    void setStudentCount(int newStudentConut){
        this.studentCount = newStudentConut;
    }
    void printInfo(){
        System.out.println("Название группы: "+ groupName+", Количество участников: " + studentCount);
    }
}
