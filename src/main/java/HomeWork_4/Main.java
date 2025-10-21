package HomeWork_4;

public class Main {
    public static void main(String[] args) {
        Company ozon = new Company(2345678,"Эмина");
        Company.companyName = "ozon";
        //ozon.employeeID = 456456465;
        System.out.println("Имя первого сотрудника: " + ozon.employeeName + " Id сотрудника: " +ozon.employeeID +" Название компании: "+ Company.companyName);

        Company wb = new Company(345534,"Карина");
        System.out.println("Имя первого сотрудника: " + wb.employeeName + " Id сотрудника: " +wb.employeeID +" Название компании: "+ Company.companyName);

        Company ya = new Company(9527833,"Саша");
        System.out.println("Имя первого сотрудника: " + ya.employeeName + " Id сотрудника: " +ya.employeeID +" Название компании: "+ Company.companyName);

        Company.printCompanyName();

        MathConstants circle = new MathConstants();
        MathConstants.printcalculateCircumference();
        MathConstants.printcalculateArea();

        University petya = new University(234234,"Петя");
        University.universityName = "МГУ";
        University.changeUniversityName("СГУ");
        petya.printStudentInfo();

        University kolya = new University(676767,"Коля");
        kolya.printStudentInfo();

        University misha = new University(453423,"Миша");
        misha.printStudentInfo();

        GameSettings cs = new GameSettings("CS go", 12);

        GameSettings pubg = new GameSettings("Pubg", 9);

        GameSettings.maxPlayers = 20;
        cs.addPlayer();
        pubg.addPlayer();
        cs.printGameStatus();
        pubg.printGameStatus();

        Person vika = new Person("Вика","Петрова","233-43-3453");
        Person olya = new Person("Ольга","Иванова","543-78-2743");
        Person lena = new Person("Елена","Николаева","564-98-0263");
        vika.setFirstName("Виктория");
        vika.setLastName("Зотова");
        vika.printPersonInfo();
        olya.printPersonInfo();
        lena.printPersonInfo();















    }
}
