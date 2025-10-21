package practike_8.library;

import practike_8.library.exception.BookNotFoundExceprion;
import practike_8.library.exception.InvalidBookException;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    //добавлять книгу
    //Обработка исключения: если мы добавляем существующую книгу
    //то мы получаем непроверяемое исключение InvalidBookException
    public void addBook(Book book) throws InvalidBookException{
        if(books.contains(book)) {
            throw new InvalidBookException("Такая книга уже существует в библиотеке");
        } else {
            books.add(book);
        }
    }

    // искать книгу
    //Обратотка исключения: если мы не можем найти книгу,
    //то случится проверямое исключение BookNotFoundExceptio

    public Book findBook(String name) throws BookNotFoundExceprion{
        AtomicReference<Book> foundBook = new AtomicReference<>();
        books.forEach(book ->{
            if (book.getName() == name){
                foundBook.set(book);
            }
        });

        if (foundBook.get() == null) {
            throw new BookNotFoundExceprion("Не нашли книгу по имени " + name);
        }
        return foundBook.get();
    }


}
