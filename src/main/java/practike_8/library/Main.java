package practike_8.library;

import practike_8.library.exception.BookNotFoundExceprion;

public class Main {
    public static void main(String[] args)  {
        Library library = new Library();

        library.addBook(new Book("1994", "Оруелл"));
        library.addBook(new Book("Мартин Иден", "Лондон"));
        library.addBook(new Book("Онегин", "Пушкин"));
       // library.addBook(new Book("Онегин", "Пушкин"));

        try {
            library.findBook("332");
        } catch (BookNotFoundExceprion e) {
            System.out.println("Поймали исключение!!!");

        }
    }
}
