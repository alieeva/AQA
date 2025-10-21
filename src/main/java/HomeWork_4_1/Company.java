package HomeWork_4_1;

public class Company {
    public static String companyName;
     final int employeeID;
    static String employeeName;

    Company(int someEmployeeID,String someEmployeeName){
        this.employeeID = someEmployeeID;
        this.employeeName = someEmployeeName;
    }
    static void printCompanyName(){
        System.out.println("Название Компании: " + companyName + ", Имя сотрудника: " + employeeName);
    }
    String getEmployeeName(){
        return employeeName;
    }
    void setEmployeeName(String newEmployeeName){
        this.employeeName = newEmployeeName;
    }
}
