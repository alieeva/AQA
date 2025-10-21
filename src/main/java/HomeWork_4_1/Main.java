package HomeWork_4_1;

public class Main {
    public static void main(String[] args) {

        Company.companyName = "Яндекс";
        Company wb = new Company(234567, "Валентина");
        Company.printCompanyName();

        Company ozon = new Company(876578, "Виктор");
        Company.printCompanyName();

        MathConstants circle = new MathConstants();
        circle.printcalculateArea();
        circle.printcalculateCircumference();

        University.universityName = "СГУ";
        University.changeUniversityName("Мгу");
        University kolya = new University(345678,"Коля");
        kolya.printStudentInfo();

        University pasha = new University(246800,"Паша");
        pasha.printStudentInfo();

        University sasha = new University(9876568,"Саша");
        sasha.printStudentInfo();

        GameSettings.maxPlayers = 17;
        GameSettings cs = new GameSettings("CS go", 10);
        GameSettings pubg = new GameSettings("Pubg", 12);
        cs.addPlayer();
        pubg.addPlayer();
        cs.printGameStatus();
        pubg.printGameStatus();

        Person misha = new Person("Миша", "Самохин","123-56-8923");
        Person viktor = new Person("Виктор", "Литвинов","675-76-3453");
        misha.setFirstName("Михаил");
        misha.setLastName("Самойлов");
        misha.printPersonInfo();
        viktor.printPersonInfo();

        Library book = new Library("Евгений Онегин","Пушкин", 1997,"Классическая");
        book.year = 23;
        book.author = "Пушкин";
        book.category = "Классик";














    }
}
