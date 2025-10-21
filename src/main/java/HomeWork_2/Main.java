package HomeWork_2;

public class Main {
    public static void main(String[] args) {

        Car oldcar = new Car("Toyota", 2021);
        oldcar.year = 2025;
        oldcar.print();

        Rectangle figura = new Rectangle(23,2);
        figura.width = 20;
        figura.print();

        Book pushkin = new Book("Евгений Онегин", "Пушкин А.С");
        pushkin.author = "Лев Толстой";
        pushkin.printInfo();

        BankAccount user = new BankAccount("Эмина", 234566);
        double amount = 434;
        user.deposit(amount);
        user.printBalance();
        user.withdraw(amount);
        user.printBalance();

        Point palace = new Point(256,341);
        palace.setX(1);
        palace.print();

        StudentGroup qa = new StudentGroup("QA",41);
        qa.studentCount = 43;
        qa.printInfo();

        Circle shar = new Circle(5);
        shar.radius = 7;
        shar.print();

        Teacher math = new Teacher("Елена Ивановна","Математика");
        math.subject = "Алгебра";
        math.print();

        Product watter = new Product("Вода",100);
        watter.printInfo();

        Laptop lenovo = new Laptop("Lemovo", 154689.99);
        lenovo.setPrice(150000);
        lenovo.printInfo();

    }
}
