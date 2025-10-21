package HomeWork_3;

public class Book {
    String title;
    String author;

    Book(String someTitle, String someAuthor){
        this.title = someTitle;
        this.author = someAuthor;
    }
    String getTitle(){
        return title;
    }
    String getAuthor(){
        return author;
    }
    void setTitle(String newTitle){
        this.title = newTitle;
    }
    void setAuthor(String newAuthor){
        this.author = newAuthor;
    }
    void print(){
        System.out.println("Название: "+ title + ", Автор: " + author );
    }
}
