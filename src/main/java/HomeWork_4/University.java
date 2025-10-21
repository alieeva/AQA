package HomeWork_4;

public class University {
    static String universityName;
     final  int studentID;
    static String studentName;

    University(int someStudentID, String someStudentName){
        this.studentID = someStudentID;
        this.studentName = someStudentName;
    }
    static String changeUniversityName(String newName){
        return  universityName = newName;
    }

    String getStudentName(){
        return studentName;
    }

     public void printStudentInfo(){
        System.out.println("Имя студента: " + studentName + ", ID студента: " + studentID + ", Университет: " +universityName);
    }

}
