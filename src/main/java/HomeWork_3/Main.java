package HomeWork_3;

import java.util.concurrent.Callable;

public class Main {
    public static void main(String[] args) {
        Car oldcar = new Car("Toyota", 2020);
        oldcar.setYear(2025);
        oldcar.print();

        Rectangle figure = new Rectangle(34,12);
        figure.setWidth(10);
        figure.print();

        Book pushkin = new Book("Евгений Онегин", "Пушкин Александр");
        pushkin.setAuthor("Лев Толстой");
        pushkin.print();

        BankAccount user = new BankAccount("Эмина", 12345);
       double amount = 55;
        user.deposit(amount);
        user.print();
        user.deposit(amount);
        user.print();

        Point palace = new Point(23,11);
        palace.setX(55);
        palace.printInfo();

        StudentGroup qa = new StudentGroup("QA", 41);
        qa.setStudentCount(39);
        qa.printInfo();

       Circle shar = new Circle(5);
       shar.setRadius(10);
       shar.print();

       Teacher math = new Teacher("Елена Ивановна", "Математика");
       math.setSubject("Алгебра");
       math.print();

       Product watter = new Product("Вода", 100);
       watter.setPrice(200);
       watter.printInfo();

       Laptop lenovo = new Laptop("Lenovo", 123543.63);
      // lenovo.setPrice(112453.85);
       lenovo.print();


    }
}
