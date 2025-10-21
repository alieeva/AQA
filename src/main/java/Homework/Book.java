package Homework;

public class Book {
    String title;
    String author;

    Book(String someTitle,String someAuthor){
        this.title = someTitle;
        this.author = someAuthor;
    }
    String getTitle(){
        return title;
    }
    String getAuthor(){
        return author;
    }
    void setAuthor(String newAuthor){
        this.author = newAuthor;
    }
    void print(){
        System.out.println("Название: " + title + ", Автор: " +author);
    }
}
