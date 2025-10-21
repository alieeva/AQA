package Homework;

public class Main {
    public static void main(String[] args) {
        Car oldcar = new Car("Toyota", 2019);

        oldcar.setYear(1999);

        oldcar.print();

        Rectangle figura = new Rectangle(23,54);
        figura.setWidth(12);

        figura.print();

        Book pushkin = new Book("Евгений Онегин", "Пушкин.А.С");
        pushkin.setAuthor("Лев Толстой");

        pushkin.print();

        BankAccount user = new BankAccount("Эмина", 5000);
        user.printBalance();
        int amount = 767;
        user.deposit(amount);
        user.printBalance();
        user.withdraw(amount);
        user.printBalance();

        Point palace = new Point(56,94);
        palace.setX(2);

        palace.print();

        StudentGroup qa = new StudentGroup("QA",41);
        qa.setStudentCount(43);

        qa.print();

        Circle range = new Circle( 12);
        range.printCalculateArea();
        range.printCalculateCircumference();


    }
}
