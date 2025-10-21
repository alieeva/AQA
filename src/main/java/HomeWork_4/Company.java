package HomeWork_4;

public class Company {
    static String companyName = "WB";
    public final int employeeID;
    String employeeName;

    Company(int someEmployeeID, String someEmployeeName){
        this.employeeName = someEmployeeName;
        this.employeeID = someEmployeeID;
    }

    String getEmployeeName(){
        return employeeName;
    }

    void setEmployeeName(String newEmployeeName){
        this.employeeName = newEmployeeName;
    }
    static void printCompanyName(){
        System.out.println("Название компани: " + companyName);
    }



}
