package HomeWork_4_1;

public class University {
    static String universityName;
    final int studentID;
    String studentName;

    University(int someStudentID,String someStudentName){
        this.studentID = someStudentID;
        this.studentName = someStudentName;
    }
    static String changeUniversityName(String newName){
        return universityName = newName;
    }
    String getStudentName(){
        return studentName;
    }
    void printStudentInfo(){
        System.out.println("Название университета: " + universityName + ", ID студента: " + studentID + ", Имя студента: " +studentName);
    }


}
